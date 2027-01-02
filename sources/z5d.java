// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z5d extends e2d {
    public byte[] data;
    public long phone_call_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePhoneCallSignalingData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call_id = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(643940105);
        outputSerializedData.writeInt64(this.phone_call_id);
        outputSerializedData.writeByteArray(this.data);
    }
}
