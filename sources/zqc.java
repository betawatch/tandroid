// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zqc extends TLObject {
    public byte[] challenge;
    public long event_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectChallenge";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.challenge = inputSerializedData.readByteArray(z);
        this.event_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1271436947);
        outputSerializedData.writeByteArray(this.challenge);
        outputSerializedData.writeInt64(this.event_id);
    }
}
