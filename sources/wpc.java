// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wpc extends TLObject {
    public mpc secure_algo;
    public byte[] secure_secret;
    public long secure_secret_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureSecretSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.secure_algo = mpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.secure_secret = inputSerializedData.readByteArray(z);
        this.secure_secret_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(354925740);
        this.secure_algo.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.secure_secret);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }
}
