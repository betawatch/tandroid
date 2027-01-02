// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xyc extends nyc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsTransaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.refund = TLObject.hasFlag(readInt32, 8);
        this.pending = TLObject.hasFlag(this.flags, 16);
        this.failed = TLObject.hasFlag(this.flags, 64);
        this.gift = TLObject.hasFlag(this.flags, 1024);
        this.reaction = TLObject.hasFlag(this.flags, 2048);
        this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
        this.business_transfer = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.stargift_resale = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
        this.posts_search = TLObject.hasFlag(this.flags, 16777216);
        this.stargift_prepaid_upgrade = TLObject.hasFlag(this.flags, 33554432);
        this.stargift_drop_original_details = TLObject.hasFlag(this.flags, 67108864);
        this.phonegroup_message = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.stargift_auction_bid = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.offer = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.id = inputSerializedData.readString(z);
        this.amount = ayc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = oyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        byte b = 2;
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.transaction_date = inputSerializedData.readInt32(z);
            this.transaction_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.bot_payload = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.extended_media = Vector.deserialize(inputSerializedData, new tbc(b), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.subscription_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.giveaway_post_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.stargift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.floodskip_number = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.starref_commission_permille = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.starref_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.starref_amount = ayc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.paid_messages = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.premium_gift_months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
            this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            this.story_id = inputSerializedData.readInt32(z);
        }
        jdi.a(this);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1093423351);
        int flag = TLObject.setFlag(this.flags, 8, this.refund);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.pending);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.failed);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 262144, this.stargift_upgrade);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_21, this.business_transfer);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_22, this.stargift_resale);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 16777216, this.posts_search);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 33554432, this.stargift_prepaid_upgrade);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 67108864, this.stargift_drop_original_details);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_27, this.phonegroup_message);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_28, this.stargift_auction_bid);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, TLObject.FLAG_29, this.offer);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 1, this.title != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 2, this.description != null);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 4, this.photo != null);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 128, this.bot_payload != null);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, TLObject.FLAG_12, this.subscription);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, TLObject.FLAG_14, this.stargift != null);
        this.flags = flag20;
        int flag21 = TLObject.setFlag(flag20, 32768, this.floodskip);
        this.flags = flag21;
        int flag22 = TLObject.setFlag(flag21, TLObject.FLAG_19, this.paid_message);
        this.flags = flag22;
        int flag23 = TLObject.setFlag(flag22, TLObject.FLAG_20, this.premium_gift);
        this.flags = flag23;
        outputSerializedData.writeInt32(flag23);
        outputSerializedData.writeString(this.id);
        this.amount.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.transaction_date);
            outputSerializedData.writeString(this.transaction_url);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeByteArray(this.bot_payload);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            Vector.serialize(outputSerializedData, this.extended_media);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            outputSerializedData.writeInt32(this.subscription_period);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt32(this.giveaway_post_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.stargift.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.floodskip_number);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeInt32(this.starref_commission_permille);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.starref_peer.serializeToStream(outputSerializedData);
            this.starref_amount.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            outputSerializedData.writeInt32(this.paid_messages);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt32(this.premium_gift_months);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            outputSerializedData.writeInt32(this.ads_proceeds_from_date);
            outputSerializedData.writeInt32(this.ads_proceeds_to_date);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_30)) {
            outputSerializedData.writeInt32(this.story_id);
        }
    }
}
