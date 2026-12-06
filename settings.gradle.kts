plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}


enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include("glasery-api")
include("glasery-core")
include("glasery-paper")
include("glasery-paper-example")

include("glasery-paper-shade")