// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                fu fuVar = wu4Var.c.d;
                fuVar.getClass();
                int S = RecyclerView.S(yu4Var);
                if (S != -1) {
                    fa9 fa9Var = fuVar.U0;
                    if (fa9Var == null) {
                        ga9 ga9Var = fuVar.V0;
                        if (ga9Var != null) {
                            ga9Var.h(0.0f, 0.0f, S, yu4Var);
                            break;
                        }
                    } else {
                        fa9Var.d(S, yu4Var);
                        break;
                    }
                }
                break;
            default:
                fu fuVar2 = wu4Var.c.d;
                fuVar2.getClass();
                int S2 = RecyclerView.S(yu4Var);
                if (S2 != -1) {
                    ha9 ha9Var = fuVar2.W0;
                    if (ha9Var == null) {
                        ia9 ia9Var = fuVar2.X0;
                        if (ia9Var != null) {
                            ia9Var.h(0.0f, 0.0f, S2, yu4Var);
                            break;
                        }
                    } else {
                        ha9Var.d(S2, yu4Var);
                        break;
                    }
                }
                break;
        }
    }
}
