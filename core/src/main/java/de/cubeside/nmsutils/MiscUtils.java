package de.cubeside.nmsutils;

import com.destroystokyo.paper.profile.ProfileProperty;
import java.util.Collection;
import java.util.UUID;
import net.kyori.adventure.text.format.NamedTextColor;
import net.md_5.bungee.api.chat.BaseComponent;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team.OptionStatus;

public interface MiscUtils {

    NMSUtils getNMSUtils();

    /**
     * Sets the color on maps for this block to be transparent
     *
     * @param m
     *            the block
     */
    void setBlockMapColorTransparent(Material m);

    @Deprecated
    default Object createTeamParametersPacketObject(BaseComponent displayName, BaseComponent prefix, BaseComponent suffix, OptionStatus nameTagDisplay, OptionStatus collisionRule, ChatColor color, boolean seeFriendlyInvisibles, boolean allowFriendlyFire) {
        throw new IllegalStateException("not implemented in this version");
    }

    default Object createTeamParametersPacketObject(BaseComponent displayName, BaseComponent prefix, BaseComponent suffix, OptionStatus nameTagDisplay, OptionStatus collisionRule, NamedTextColor color, boolean seeFriendlyInvisibles, boolean allowFriendlyFire) {
        throw new IllegalStateException("not implemented in this version");
    }

    default Class<? extends Object> getNumberFormatClass() {
        throw new IllegalStateException("not implemented in this version");
    }

    default Object getBlankNumberFormatInstance() {
        throw new IllegalStateException("not implemented in this version");
    }

    /**
     * Get the player relevant for the current context if known
     * 
     * @return a player or null
     */
    default Player getCurrentContextPlayer() {
        return null;
    }

    default public Object createNMSProfile(UUID uniqueId, String name, Collection<ProfileProperty> properties) {
        return null;
    }
}
