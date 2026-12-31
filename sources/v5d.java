// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v5d extends a2d {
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
