// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xie extends TLMethod {
    public ArrayList<gwc> attributes;
    private int flags;
    public ArrayList<Long> gift_ids;
    public int gift_num;
    public int limit;
    public boolean offerable;
    public String offset;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        esd esdVar;
        if (-16212822 != i) {
            esdVar = null;
        } else {
            esdVar = new esd();
            esdVar.gifts = new ArrayList<>();
            esdVar.chats = new ArrayList<>();
            esdVar.users = new ArrayList<>();
        }
        return (esd) TLObject.TLdeserialize("payments.unlistedStarGifts", esdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getUnlistedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-73466747);
        int flag = TLObject.setFlag(this.flags, 1, this.offerable);
        this.flags = flag;
        ArrayList<gwc> arrayList = this.attributes;
        int flag2 = TLObject.setFlag(flag, 2, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.gift_num != 0);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serializeLong(outputSerializedData, this.gift_ids);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
