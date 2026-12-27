// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vge implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OutputSerializedData b;

    public /* synthetic */ vge(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        OutputSerializedData outputSerializedData = this.b;
        switch (b) {
            case 0:
                outputSerializedData.writeString((String) obj);
                break;
            case 1:
                outputSerializedData.writeInt64(((Long) obj).longValue());
                break;
            case 2:
                outputSerializedData.writeInt32(((Integer) obj).intValue());
                break;
            case 3:
                ((TLEnum) obj).serializeToStream(outputSerializedData);
                break;
            default:
                outputSerializedData.writeByteArray((byte[]) obj);
                break;
        }
    }
}
