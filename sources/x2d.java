// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3d b;
    public final /* synthetic */ z2d c;

    public /* synthetic */ x2d(a3d a3dVar, z2d z2dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
        this.c = z2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z2d z2dVar = this.c;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                if (((z2d) a3dVar.c) == z2dVar) {
                    a3dVar.d = null;
                    a3dVar.s(z2dVar);
                    break;
                }
                break;
            case 1:
                if (((z2d) a3dVar.c) == z2dVar) {
                    x2d x2dVar = (x2d) a3dVar.d;
                    if (x2dVar != null) {
                        hl.r(x2dVar);
                        a3dVar.d = null;
                    }
                    int i = z2dVar.d;
                    if (i != 0) {
                        x2d x2dVar2 = new x2d(a3dVar, z2dVar, (byte) 2);
                        a3dVar.e = x2dVar2;
                        hl.e3(x2dVar2, 20000L);
                        ce1 ce1Var = z2dVar.a;
                        ((ConnectionsManager) ce1Var.b).checkWebProxyInternal(z2dVar.b, i, new y2d(a3dVar, z2dVar));
                        break;
                    } else {
                        a3dVar.s(z2dVar);
                        break;
                    }
                }
                break;
            default:
                if (((z2d) a3dVar.c) == z2dVar) {
                    a3dVar.e = null;
                    a3dVar.s(z2dVar);
                    break;
                }
                break;
        }
    }
}
