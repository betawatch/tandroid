// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu4 b;
    public final /* synthetic */ yu4 c;

    public /* synthetic */ vu4(wu4 wu4Var, yu4 yu4Var, byte b) {
        this.a = b;
        this.b = wu4Var;
        this.c = yu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu4 yu4Var = this.c;
        wu4 wu4Var = this.b;
        switch (b) {
            case 0:
                fv fvVar = wu4Var.c.d;
                fvVar.getClass();
                int S = RecyclerView.S(yu4Var);
                if (S != -1) {
                    i99 i99Var = fvVar.U0;
                    if (i99Var == null) {
                        j99 j99Var = fvVar.V0;
                        if (j99Var != null) {
                            j99Var.h(0.0f, 0.0f, S, yu4Var);
                            break;
                        }
                    } else {
                        i99Var.d(S, yu4Var);
                        break;
                    }
                }
                break;
            default:
                fv fvVar2 = wu4Var.c.d;
                fvVar2.getClass();
                int S2 = RecyclerView.S(yu4Var);
                if (S2 != -1) {
                    k99 k99Var = fvVar2.W0;
                    if (k99Var == null) {
                        l99 l99Var = fvVar2.X0;
                        if (l99Var != null) {
                            l99Var.h(0.0f, 0.0f, S2, yu4Var);
                            break;
                        }
                    } else {
                        k99Var.d(S2, yu4Var);
                        break;
                    }
                }
                break;
        }
    }
}
