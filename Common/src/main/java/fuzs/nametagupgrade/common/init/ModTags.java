package fuzs.nametagupgrade.common.init;

import fuzs.nametagupgrade.common.NameTagUpgrade;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> NEVER_DROPS_NAME_TAG_ENTITY_TAG = register("never_drops_name_tag");
        public static final TagKey<EntityType<?>> NEVER_SHEARS_CUSTOM_NAME_ENTITY_TAG = register(
                "never_shears_custom_name");
        public static final TagKey<EntityType<?>> OVERRIDES_CUSTOM_NAME_SHEARING_ENTITY_TAG = register(
                "overrides_custom_name_shearing");
        public static final TagKey<EntityType<?>> NEVER_RETURNS_APPLIED_NAME_TAG_ENTITY_TAG = register(
                "never_returns_applied_name_tag");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, NameTagUpgrade.id(name));
        }
    }
}
