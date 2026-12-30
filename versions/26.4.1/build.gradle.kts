java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.add("-parameters")
}

tasks.register<JavaExec>("runServer") {
    group = "runs"
    description = "Runs the Minecraft server"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass = "net.minecraft.server.Main"
    args("--nogui")
    standardInput = System.`in`

    val directory = layout.projectDirectory.dir("runServer").asFile
    workingDir = directory
    doFirst { directory.mkdirs() }
}
