package com.github.franckyi.ibeeditor.client;

import com.github.franckyi.databindings.base.DataBindingsImpl;
import com.github.franckyi.guapi.api.Guapi;
import com.github.franckyi.guapi.base.NodeFactoryImpl;
import com.github.franckyi.guapi.base.ScreenHandlerImpl;
import com.github.franckyi.guapi.base.theme.vanilla.VanillaTheme;
import com.github.franckyi.ibeeditor.IBEEditor;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(
        modid = IBEEditor.MOD_ID,
        value = Dist.CLIENT,
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public class IBEEditorClient {
    public static final KeyMapping OPEN_ITEM_EDITOR = new KeyMapping(
            "key.ibeeditor.open_item_editor",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_I,
            "key.categories.ibeeditor"
    );

    public static final KeyMapping OPEN_GUAPI_TEST = new KeyMapping(
            "key.ibeeditor.open_guapi_test",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.ibeeditor"
    );

    private static boolean guapiInitialized = false;

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(IBEEditorClient::initGuapi);
    }

    private static void initGuapi() {
        if (guapiInitialized) {
            return;
        }

        DataBindingsImpl.init();

        Guapi.registerTheme("vanilla", VanillaTheme.INSTANCE);
        Guapi.setNodeFactory(NodeFactoryImpl.INSTANCE);
        Guapi.setScreenHandler(ScreenHandlerImpl.INSTANCE);
        Guapi.setDefaultLogger(LogManager.getLogger("IBE Editor"));
        Guapi.setTheme("vanilla");

        guapiInitialized = true;
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_ITEM_EDITOR);
        event.register(OPEN_GUAPI_TEST);
    }
}