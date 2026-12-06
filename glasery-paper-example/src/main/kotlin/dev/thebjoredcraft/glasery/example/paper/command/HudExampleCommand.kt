package dev.thebjoredcraft.glasery.example.paper.command

//fun hudExampleCommand() = commandTree("hudexample") {
//    withPermission("surf.hud.example.command")
//
//    literalArgument("default") {
//        playerExecutor { player, _ -> ExampleHud.apply(player) }
//    }
//
//    literalArgument("single") {
//        playerExecutor { player, _ -> ExampleHud.single(player) }
//    }
//
//    literalArgument("banner") {
//        playerExecutor { player, _ -> ExampleHud.banner(player) }
//    }
//
//    literalArgument("actionbar") {
//        playerExecutor { player, _ -> ExampleHud.actionBar(player) }
//    }
//
//    literalArgument("watermark") {
//        playerExecutor { player, _ -> ExampleHud.watermark(player) }
//    }
//
//    literalArgument("hotbartext") {
//        playerExecutor { player, _ -> ExampleHud.hotbarText(player) }
//    }
//
//    literalArgument("rows") {
//        playerExecutor { player, _ -> ExampleHud.rows(player) }
//    }
//
//    literalArgument("toggle") {
//        playerExecutor { player, _ ->
//            val hud = player.hud
//            hud.visible = !hud.visible
//        }
//    }
//
//    literalArgument("clear") {
//        playerExecutor { player, _ -> ExampleHud.clear(player) }
//    }
//}
