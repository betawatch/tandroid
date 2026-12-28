// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xic extends TLObject {
    public String slug;

    public static xic a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bjcVar;
        switch (i) {
            case -2048646399:
                bjcVar = new bjc();
                break;
            case -1615072777:
                bjcVar = new ajc();
                break;
            case -527056480:
                bjcVar = new zic((byte) 0);
                break;
            case -84416311:
                bjcVar = new yic();
                break;
            case 1471006352:
                bjcVar = new zic((byte) 1);
                break;
            default:
                bjcVar = null;
                break;
        }
        return (xic) TLObject.TLdeserialize("PhoneCallDiscardReason", bjcVar, inputSerializedData, i, z);
    }
}
