package fuzs.nametagupgrade.common.data.tags;

import fuzs.nametagupgrade.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        this.tag(ModTags.EntityTypes.NEVER_DROPS_NAME_TAG_ENTITY_TAG);
        this.tag(ModTags.EntityTypes.NEVER_SHEARS_CUSTOM_NAME_ENTITY_TAG);
        this.tag(ModTags.EntityTypes.OVERRIDES_CUSTOM_NAME_SHEARING_ENTITY_TAG)
                .add(EntityTypeIds.SHEEP, EntityTypeIds.SULFUR_CUBE);
        this.tag(ModTags.EntityTypes.NEVER_RETURNS_APPLIED_NAME_TAG_ENTITY_TAG);
    }
}
