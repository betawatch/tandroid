// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class y9c extends TLObject {
    public static y9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        y9c y9cVar;
        switch (i) {
            case -1715350371:
                y9cVar = new dac();
                break;
            case -1222740358:
                y9cVar = new eac();
                break;
            case -952869270:
                y9cVar = new aac();
                break;
            case -146520221:
                z9c z9cVar = new z9c();
                z9cVar.value = new ArrayList<>();
                y9cVar = z9cVar;
                break;
            case 736157604:
                y9cVar = new cac();
                break;
            case 1064139624:
                y9cVar = new bac();
                break;
            default:
                y9cVar = null;
                break;
        }
        return (y9c) TLObject.TLdeserialize("JSONValue", y9cVar, inputSerializedData, i, z);
    }
}
