// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z5c extends y5c {
    public final /* synthetic */ byte a;

    public /* synthetic */ z5c(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputDocument";
            default:
                return "inputDocumentEmpty";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.file_reference = inputSerializedData.readByteArray(z);
                break;
            default:
                super.readParams(inputSerializedData, z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(448771445);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                outputSerializedData.writeByteArray(this.file_reference);
                break;
            default:
                outputSerializedData.writeInt32(1928391342);
                break;
        }
    }
}
