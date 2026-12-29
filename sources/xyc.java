// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xyc extends rvc {
    public h2c message;
    public int qts;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateNewEncryptedMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = h2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(314359194);
        this.message.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.qts);
    }
}
