package com.github.franckyi.ibeeditor.client.guapitest;

import com.github.franckyi.guapi.api.Guapi;
import com.github.franckyi.guapi.api.node.Node;
import com.github.franckyi.guapi.api.node.Scene;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import static com.github.franckyi.guapi.api.GuapiHelper.*;

public class GuapiTestScreen {
    public static void open() {
        Node root = vBox(rootBox -> {
            rootBox.spacing(10);
            rootBox.align(CENTER);
            rootBox.prefSize(600, 300);
            rootBox.backgroundColor(rgba(0, 0, 0, 180));
            rootBox.padding(20);

            rootBox.add(label(Component.literal("IBE Editor GUAPI test"), true));

            rootBox.add(label(Component.literal("GUAPI экран открыт напрямую по клавише G"), true));

            rootBox.add(
                    button(Component.literal("Закрыть"))
                            .action(() -> Guapi.getScreenHandler().hideScene())
                            .prefSize(120, 20)
            );
        });

        Scene scene = scene(root, true, false);

        Guapi.getScreenHandler().showScene(scene);
    }

    public static void openClientSafe() {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            return;
        }

        minecraft.setScreen(null);
        open();
    }
}