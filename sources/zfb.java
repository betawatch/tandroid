// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zfb extends yfb {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "boost";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.gift = TLObject.hasFlag(readInt32, 2);
        this.giveaway = TLObject.hasFlag(this.flags, 4);
        this.unclaimed = TLObject.hasFlag(this.flags, 8);
        this.id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.giveaway_msg_id = inputSerializedData.readInt32(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.expires = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.used_gift_slug = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.multiplier = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.stars = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1262359766);
        int flag = TLObject.setFlag(this.flags, 2, this.gift);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.giveaway);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.unclaimed);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.used_gift_slug != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.user_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.giveaway_msg_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.expires);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.used_gift_slug);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.multiplier);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt64(this.stars);
        }
    }
}
