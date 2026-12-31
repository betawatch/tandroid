// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yod extends xod {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.sentEncryptedFile";
            default:
                return "messages.sentEncryptedMessage";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.date = inputSerializedData.readInt32(z);
                this.file = ywb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            default:
                this.date = inputSerializedData.readInt32(z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1802240206);
                outputSerializedData.writeInt32(this.date);
                this.file.serializeToStream(outputSerializedData);
                break;
            default:
                outputSerializedData.writeInt32(1443858741);
                outputSerializedData.writeInt32(this.date);
                break;
        }
    }
}
