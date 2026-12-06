// default package

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ ut7 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vt(ut7 ut7Var, Object obj, float f, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.d = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                o oVar = (o) ut7Var;
                sy5 sy5Var = (sy5) obj;
                oVar.i0.N.c(true, 0.0f);
                sy5Var.p = new au(oVar, f, (byte) 0);
                sy5Var.c0();
                break;
            default:
                MediaController mediaController = (MediaController) ut7Var;
                k97 k97Var = (k97) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (mediaController.j0 != null && mediaController.v0 != null && !mediaController.h0) {
                    if (mediaController.K(k97Var)) {
                        mediaController.k0(mediaController.v0, f);
                    }
                    mediaController.j0.g0();
                    break;
                }
                break;
        }
    }
}
