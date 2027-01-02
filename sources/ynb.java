// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ynb extends xnb {
    public static final int constructor = 1018991608;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "chatParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.participants = Vector.deserialize(inputSerializedData, new fce((byte) 17), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt64(this.chat_id);
        Vector.serialize(outputSerializedData, this.participants);
        outputSerializedData.writeInt32(this.version);
    }
}
