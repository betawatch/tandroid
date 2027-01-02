// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yqc extends xqc {
    @Override // xqc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-57);
        this.flags = readInt32;
        this.resize = TLObject.hasFlag(readInt32, 1);
        this.single_use = TLObject.hasFlag(this.flags, 2);
        this.selective = TLObject.hasFlag(this.flags, 4);
        this.rows = Vector.deserialize(inputSerializedData, new tbc((byte) 16), z);
    }
}
