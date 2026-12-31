// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public enum xsd implements TLEnum {
    a(-891180321),
    b(8322574),
    c(1258941372),
    d(1384777335),
    e(-1278304028),
    f(1086091090),
    h(-1373745011),
    n(172975040),
    r(-1432995067),
    s(276907596);

    private final int constructor;

    xsd(int i) {
        this.constructor = i;
    }

    public static xsd a(InputSerializedData inputSerializedData, int i, boolean z) {
        xsd xsdVar;
        switch (i) {
            case -1432995067:
                xsdVar = r;
                break;
            case -1373745011:
                xsdVar = h;
                break;
            case -1278304028:
                xsdVar = e;
                break;
            case -891180321:
                xsdVar = a;
                break;
            case 8322574:
                xsdVar = b;
                break;
            case 172975040:
                xsdVar = n;
                break;
            case 276907596:
                xsdVar = s;
                break;
            case 1086091090:
                xsdVar = f;
                break;
            case 1258941372:
                xsdVar = c;
                break;
            case 1384777335:
                xsdVar = d;
                break;
            default:
                xsdVar = null;
                break;
        }
        if (xsdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return xsdVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
