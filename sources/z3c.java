// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z3c extends TLObject {
    public String id;
    public String raw_id;
    public a4c response;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyCredentialPublicKey";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.raw_id = inputSerializedData.readString(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.response = (a4c) TLObject.TLdeserialize("InputPasskeyResponse", readInt32 != -1021329078 ? readInt32 != 1046713180 ? null : new c4c() : new b4c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009235855);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.raw_id);
        this.response.serializeToStream(outputSerializedData);
    }
}
