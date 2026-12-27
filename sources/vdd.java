// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vdd extends TLMethod {
    public ArrayList<TL_stars.StarGiftAttributeId> attributes;
    public long attributes_hash;
    public int flags;
    public boolean for_craft;
    public boolean fragment_only;
    public long gift_id;
    public int limit;
    public String offset;
    public boolean sort_by_num;
    public boolean sort_by_price;
    public boolean stars_only;
    public boolean ton_only;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.resaleStarGifts.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getResaleStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2053087798);
        int flag = TLObject.setFlag(this.flags, 2, this.sort_by_price);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.sort_by_num);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.for_craft);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.stars_only);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.ton_only);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.fragment_only);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.attributes_hash);
        }
        outputSerializedData.writeInt64(this.gift_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
