// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wqc extends TLObject {
    public String domain;
    public int expires;
    public String payload;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.proofChallenge";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.payload = inputSerializedData.readString(z);
        this.expires = inputSerializedData.readInt32(z);
        this.domain = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1713105145);
        outputSerializedData.writeString(this.payload);
        outputSerializedData.writeInt32(this.expires);
        outputSerializedData.writeString(this.domain);
    }
}
