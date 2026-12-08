package dev.apexstudios.registree.api.holder;

import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class DeferredAttachmentType<TValue> extends ApexDeferredHolder<AttachmentType<?>, AttachmentType<TValue>> {
    public DeferredAttachmentType(ResourceKey<AttachmentType<?>> registryKey) {
        super(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, registryKey);
    }
}
