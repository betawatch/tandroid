// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cab b;

    public /* synthetic */ v8b(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                cabVar.j0(tLObject);
                break;
            default:
                cabVar.k0(tLObject);
                break;
        }
    }
}
