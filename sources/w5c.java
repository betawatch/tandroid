// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public enum w5c implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    private final int constructor;

    w5c(int i) {
        this.constructor = i;
    }

    public static w5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        w5c w5cVar;
        switch (i) {
            case -1624780178:
                w5cVar = f;
                break;
            case -1564412267:
                w5cVar = b;
                break;
            case -1422681088:
                w5cVar = a;
                break;
            case -1181952362:
                w5cVar = h;
                break;
            case -748329831:
                w5cVar = d;
                break;
            case -461960914:
                w5cVar = n;
                break;
            case 1296815210:
                w5cVar = c;
                break;
            case 1925597525:
                w5cVar = e;
                break;
            default:
                w5cVar = null;
                break;
        }
        if (w5cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return w5cVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
