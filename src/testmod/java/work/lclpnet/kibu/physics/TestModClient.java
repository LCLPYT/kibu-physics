package work.lclpnet.kibu.physics;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.DisplayRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TestModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, TestMod.RIGID_BODY_BLOCK, DisplayRenderer.BlockDisplayRenderer::new);
    }
}
