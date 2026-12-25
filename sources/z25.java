// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a35 b;
    public final /* synthetic */ c35 c;

    public /* synthetic */ z25(a35 a35Var, c35 c35Var, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = c35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c35 c35Var = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = a35Var.c.d;
                ewVar.getClass();
                int U = RecyclerView.U(c35Var);
                if (U != -1) {
                    in9 in9Var = ewVar.X0;
                    if (in9Var == null) {
                        jn9 jn9Var = ewVar.Y0;
                        if (jn9Var != null) {
                            jn9Var.f(0.0f, 0.0f, U, c35Var);
                            break;
                        }
                    } else {
                        in9Var.d(U, c35Var);
                        break;
                    }
                }
                break;
            default:
                ew ewVar2 = a35Var.c.d;
                ewVar2.getClass();
                int U2 = RecyclerView.U(c35Var);
                if (U2 != -1) {
                    kn9 kn9Var = ewVar2.Z0;
                    if (kn9Var == null) {
                        ln9 ln9Var = ewVar2.a1;
                        if (ln9Var != null) {
                            ln9Var.f(0.0f, 0.0f, U2, c35Var);
                            break;
                        }
                    } else {
                        kn9Var.d(U2, c35Var);
                        break;
                    }
                }
                break;
        }
    }
}
