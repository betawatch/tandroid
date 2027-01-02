// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xqd extends wqd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.resaleStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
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
        if (TLObject.hasFlag(this.flags, 8)) {
            this.unlisted_count = inputSerializedData.readInt32(z);
        }
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1330206437);
        int flag = TLObject.setFlag(this.flags, 1, this.next_offset != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.gifts);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt64(this.attributes_hash);
        }
        Vector.serialize(outputSerializedData, this.chats);
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.counters);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.unlisted_count);
        }
        Vector.serialize(outputSerializedData, this.users);
    }
}
