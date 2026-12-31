// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class w7c extends TLObject {
    public long access_hash;
    public long user_id;

    public static w7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject y7cVar;
        switch (i) {
            case -1182234929:
                y7cVar = new y7c();
                break;
            case -668391402:
                y7cVar = new c8c();
                break;
            case -233744186:
                y7cVar = new x7c();
                break;
            case -138301121:
                y7cVar = new b8c();
                break;
            case 497305826:
                y7cVar = new z7c();
                break;
            case 756118935:
                y7cVar = new a8c();
                break;
            default:
                y7cVar = null;
                break;
        }
        return (w7c) TLObject.TLdeserialize("InputUser", y7cVar, inputSerializedData, i, z);
    }
}
