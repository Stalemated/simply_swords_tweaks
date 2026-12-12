import dev.kikugie.stonecutter.build.StonecutterBuildExtension

val sc = extensions.getByType<StonecutterBuildExtension>()
val loader = sc.current.project.substringAfter('-')

data class CompileConfigurations(val simplySwords: String, val reBalance: String)

val loaderConfigurations = mapOf(
    "fabric" to CompileConfigurations(simplySwords = "modCompileOnly", reBalance = "modCompileOnly"),
    "forge" to CompileConfigurations(simplySwords = "modCompileOnly", reBalance = "compileOnly"),
)

val loaderConfiguration = requireNotNull(loaderConfigurations[loader]) {
    "loader must be one of ${loaderConfigurations.keys.toList()}, got '$loader'"
}

dependencies {
    add(loaderConfiguration.simplySwords, sc.properties.get<String>("deps.simplyswords")) { isTransitive = false }
    add(loaderConfiguration.reBalance, sc.properties.get<String>("deps.rebalance")) { isTransitive = false }
}
