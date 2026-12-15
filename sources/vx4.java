// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx4 b;
    public final /* synthetic */ zx4 c;

    public /* synthetic */ vx4(xx4 xx4Var, zx4 zx4Var, byte b) {
        this.a = b;
        this.b = xx4Var;
        this.c = zx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.c;
        xx4 xx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = xx4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(zx4Var);
                if (T != -1) {
                    uf9 uf9Var = cvVar.U0;
                    if (uf9Var == null) {
                        vf9 vf9Var = cvVar.V0;
                        if (vf9Var != null) {
                            vf9Var.g(0.0f, 0.0f, T, zx4Var);
                            break;
                        }
                    } else {
                        uf9Var.c(T, zx4Var);
                        break;
                    }
                }
                break;
            default:
                cv cvVar2 = xx4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(zx4Var);
                if (T2 != -1) {
                    wf9 wf9Var = cvVar2.W0;
                    if (wf9Var == null) {
                        xf9 xf9Var = cvVar2.X0;
                        if (xf9Var != null) {
                            xf9Var.g(0.0f, 0.0f, T2, zx4Var);
                            break;
                        }
                    } else {
                        wf9Var.c(T2, zx4Var);
                        break;
                    }
                }
                break;
        }
    }
}
