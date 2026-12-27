// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zib implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkb b;

    public /* synthetic */ zib(fkb fkbVar, byte b) {
        this.a = b;
        this.b = fkbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fkb fkbVar = this.b;
        switch (b) {
            case 0:
                fkbVar.q0(tLObject);
                break;
            default:
                fkbVar.r0(tLObject);
                break;
        }
    }
}
