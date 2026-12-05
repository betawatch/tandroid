// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww4 b;
    public final /* synthetic */ yw4 c;

    public /* synthetic */ vw4(ww4 ww4Var, yw4 yw4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
        this.c = yw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yw4 yw4Var = this.c;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                su suVar = ww4Var.c.d;
                suVar.getClass();
                int S = RecyclerView.S(yw4Var);
                if (S != -1) {
                    hd9 hd9Var = suVar.U0;
                    if (hd9Var == null) {
                        id9 id9Var = suVar.V0;
                        if (id9Var != null) {
                            id9Var.f(0.0f, 0.0f, S, yw4Var);
                            break;
                        }
                    } else {
                        hd9Var.c(S, yw4Var);
                        break;
                    }
                }
                break;
            default:
                su suVar2 = ww4Var.c.d;
                suVar2.getClass();
                int S2 = RecyclerView.S(yw4Var);
                if (S2 != -1) {
                    jd9 jd9Var = suVar2.W0;
                    if (jd9Var == null) {
                        kd9 kd9Var = suVar2.X0;
                        if (kd9Var != null) {
                            kd9Var.f(0.0f, 0.0f, S2, yw4Var);
                            break;
                        }
                    } else {
                        jd9Var.c(S2, yw4Var);
                        break;
                    }
                }
                break;
        }
    }
}
