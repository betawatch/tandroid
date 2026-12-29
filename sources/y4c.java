// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class y4c extends TLObject {
    public long access_hash;
    public long channel_id;

    public static y4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject d5cVar;
        switch (i) {
            case -1343524562:
                d5cVar = new d5c();
                break;
            case -292807034:
                d5cVar = new a5c();
                break;
            case -212145112:
                d5cVar = new z4c();
                break;
            case 707290417:
                d5cVar = new c5c();
                break;
            case 1536380829:
                d5cVar = new b5c();
                break;
            default:
                d5cVar = null;
                break;
        }
        return (y4c) TLObject.TLdeserialize("InputChannel", d5cVar, inputSerializedData, i, z);
    }
}
