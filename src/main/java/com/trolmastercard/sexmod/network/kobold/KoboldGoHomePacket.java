package com.trolmastercard.sexmod.network.kobold;

import com.trolmastercard.sexmod.common.entity.base.BaseGirlEntity;
import com.trolmastercard.sexmod.common.entity.kobold.KoboldEntity;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

/**
 * CLIENT -> SERVER "send this kobold to the tribe home". Unlike
 * {@code SendCompanionHomePacket} this needs no ender-pearl keyframe: the
 * kobold has none, so the pearl machine would stall in THROW_PEARL.
 * <p>
 * Handler runs on the server thread and hard-sets the position to the tribe
 * home (creating one with {@code checkTribeHome} when the tribe has none).
 */
public class KoboldGoHomePacket implements IMessage {
   boolean isValid = false;
   UUID girlUUID;

   public KoboldGoHomePacket() {
   }

   public KoboldGoHomePacket(UUID girlUUID) {
      this.girlUUID = girlUUID;
      this.isValid = true;
   }

   public void fromBytes(ByteBuf buf) {
      this.girlUUID = UUID.fromString(ByteBufUtils.readUTF8String(buf));
      this.isValid = true;
   }

   public void toBytes(ByteBuf buf) {
      ByteBufUtils.writeUTF8String(buf, this.girlUUID.toString());
   }

   public static class Handler implements IMessageHandler<KoboldGoHomePacket, IMessage> {
      public IMessage onMessage(KoboldGoHomePacket packet, MessageContext ctx) {
         if (packet.isValid && !ctx.side.isClient()) {
            FMLCommonHandler.instance().getMinecraftServerInstance().addScheduledTask(() -> {
               BaseGirlEntity girl = BaseGirlEntity.getServerGirlEntity(packet.girlUUID);
               if (girl instanceof KoboldEntity) {
                  ((KoboldEntity)girl).goToTribeHome();
               }
            });
         }

         return null;
      }
   }
}