// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yqd extends xqd {
    @Override // xqd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-9);
        this.count = inputSerializedData.readInt32(z);
        this.gifts = Vector.deserialize(inputSerializedData, new kmd((byte) 18), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.attributes = Vector.deserialize(inputSerializedData, new tbc((byte) 23), z);
            this.attributes_hash = inputSerializedData.readInt64(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.counters = Vector.deserialize(inputSerializedData, new kmd((byte) 19), z);
        }
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }
}
