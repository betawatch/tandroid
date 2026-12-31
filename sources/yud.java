// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yud extends TLObject {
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
