package academy;


import academy.cli.CliParser;

import academy.cli.CliFunctionSpecsParser;
import academy.cli.CliFunctionsFactory;
import academy.core.Flame.FlameJsonMapper;
import academy.core.VariationFactory;
import academy.dto.AppConfig;
import academy.dto.CliConfig;
import academy.dto.CliFunctionSpec;
import academy.dto.FlameFunction;
import academy.dto.RendererConfig;
import academy.dto.input.FlameJsonConfig;
import academy.utils.JsonConfigLoader;
import academy.utils.RendererConfigOverrides;

import java.nio.file.Path;
import java.util.List;

/**
 * Собирает итоговую конфигурацию приложения
 * с учётом дефолтов, JSON и CLI-параметров.
 */
public class AppConfigFactory {

    private final VariationFactory variationFactory = new VariationFactory();
    private final FlameJsonMapper jsonMapper = new FlameJsonMapper();

    public AppConfig create(String[] args) throws Exception {
        CliConfig cli = CliParser.parse(args);
        RendererConfig renderer = DefaultPresets.defaultRendererConfig();
        List<FlameFunction> functions = DefaultPresets.defaultFunctions(variationFactory);
        String outputPath = "result.png";
        ConfigSource source = ConfigSource.DEFAULTS;

        if (cli.configPath() != null) {
            Path cfgPath = Path.of(cli.configPath());
            FlameJsonConfig jsonCfg = JsonConfigLoader.load(cfgPath);

            renderer = jsonMapper.toRendererConfig(jsonCfg);
            functions = jsonMapper.toFlameFunctions(jsonCfg);
            outputPath = jsonCfg.output_path();
            source = ConfigSource.JSON;
        }

        renderer = RendererConfigOverrides.apply(renderer, cli);
        if (cli.outputPath() != null) {
            outputPath = cli.outputPath();
        }

        if (cli.functionsSpec() != null) {
            List<CliFunctionSpec> specs =
                CliFunctionSpecsParser.parse(cli.functionsSpec(), cli.affineSpec());
            List<FlameFunction> cliFuncs =
                CliFunctionsFactory.fromSpecs(specs, variationFactory);

            if (!cliFuncs.isEmpty()) {
                functions = cliFuncs;
            }
        }

        boolean hasNonConfigOverrides =
            cli.width() != null ||
                cli.height() != null ||
                cli.iterations() != null ||
                cli.seed() != null ||
                cli.threads() != null ||
                cli.outputPath() != null ||
                cli.functionsSpec() != null ||
                cli.affineSpec() != null ||
                cli.gamma() != null;

        if (hasNonConfigOverrides) {
            source = ConfigSource.CLI;
        }

        return new AppConfig(renderer, functions, outputPath, source);
    }
}
