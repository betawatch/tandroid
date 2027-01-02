// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wud extends vud {
    @Override // vud, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-13);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new isd((byte) 18), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item = bvd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
    }
}
