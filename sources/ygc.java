// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ygc extends aec {
    public static final int constructor = 2115768711;
    public boolean assigned;
    public int can_craft_at;
    public int can_export_at;
    public int can_resell_at;
    public int can_transfer_at;
    public boolean craft;
    public long drop_original_details_stars;
    public ukc from_id;
    public boolean from_offer;
    public TL_stars.StarGift gift;
    public TLRPC.TL_textWithEntities message;
    public boolean name_hidden;
    public ukc peer;
    public boolean prepaid_upgrade;
    public boolean refunded;
    public TL_stars.StarsAmount resale_amount;
    public boolean saved;
    public long saved_id;
    public long transfer_stars;
    public boolean transferred;
    public boolean upgrade;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageActionStarGiftUnique";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.upgrade = TLObject.hasFlag(readInt32, 1);
        this.transferred = TLObject.hasFlag(this.flags, 2);
        this.saved = TLObject.hasFlag(this.flags, 4);
        this.refunded = TLObject.hasFlag(this.flags, 32);
        this.prepaid_upgrade = TLObject.hasFlag(this.flags, 2048);
        this.assigned = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.from_offer = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.craft = TLObject.hasFlag(this.flags, 65536);
        this.name_hidden = TLObject.hasFlag(this.flags, 131072);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.can_export_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.transfer_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.resale_amount = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.can_transfer_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.can_resell_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.drop_original_details_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.can_craft_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.upgrade);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.transferred);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.saved);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.refunded);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 2048, this.prepaid_upgrade);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_13, this.assigned);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_14, this.from_offer);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 65536, this.craft);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 131072, this.name_hidden);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 64, this.from_id != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 128, this.peer != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 256, this.resale_amount != null);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 262144, this.message != null);
        this.flags = flag13;
        outputSerializedData.writeInt32(flag13);
        this.gift.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.can_export_at);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.transfer_stars);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.saved_id);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.resale_amount.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.can_transfer_at);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.can_resell_at);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            outputSerializedData.writeInt64(this.drop_original_details_stars);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            outputSerializedData.writeInt32(this.can_craft_at);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
