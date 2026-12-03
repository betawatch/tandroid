// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class z4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c5d b;
    public final /* synthetic */ b5d c;

    public /* synthetic */ z4d(c5d c5dVar, b5d b5dVar, byte b) {
        this.a = b;
        this.b = c5dVar;
        this.c = b5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b5d b5dVar = this.c;
        c5d c5dVar = this.b;
        switch (b) {
            case 0:
                if (((b5d) c5dVar.c) == b5dVar) {
                    c5dVar.d = null;
                    c5dVar.q(b5dVar);
                    break;
                }
                break;
            case 1:
                if (((b5d) c5dVar.c) == b5dVar) {
                    z4d z4dVar = (z4d) c5dVar.d;
                    if (z4dVar != null) {
                        ol.r(z4dVar);
                        c5dVar.d = null;
                    }
                    int i = b5dVar.d;
                    if (i != 0) {
                        z4d z4dVar2 = new z4d(c5dVar, b5dVar, (byte) 2);
                        c5dVar.e = z4dVar2;
                        ol.e3(z4dVar2, 20000L);
                        dv2 dv2Var = b5dVar.a;
                        ((ConnectionsManager) dv2Var.b).checkWebProxyInternal(b5dVar.b, i, new a5d(c5dVar, b5dVar));
                        break;
                    } else {
                        c5dVar.q(b5dVar);
                        break;
                    }
                }
                break;
            default:
                if (((b5d) c5dVar.c) == b5dVar) {
                    c5dVar.e = null;
                    c5dVar.q(b5dVar);
                    break;
                }
                break;
        }
    }
}
