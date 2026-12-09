// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yna implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kra b;
    public final /* synthetic */ iwb c;
    public final /* synthetic */ pa7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ yna(kra kraVar, iwb iwbVar, int i, pa7 pa7Var) {
        this.b = kraVar;
        this.c = iwbVar;
        this.e = i;
        this.d = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = qfa.B(i).v0(this.d, null, new fj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new doa(deVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                kra kraVar = this.b;
                Context context = kraVar.getContext();
                iwb iwbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                pa7 pa7Var = this.d;
                if (pa7Var.c4()) {
                    deVar.S = kh6.M0(2131744414, null);
                    deVar.U = kh6.M0(2131744415, null);
                } else {
                    deVar.S = kh6.M0(2131744419, null);
                    deVar.U = kh6.M0(2131744420, null);
                }
                alertDialog$Builder.j(kh6.M0(2131744431, null), new zn(kraVar, iwbVar, pa7Var, this.e, (byte) 10));
                js8.y(null, 2131752563, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ yna(kra kraVar, iwb iwbVar, pa7 pa7Var, int i) {
        this.b = kraVar;
        this.c = iwbVar;
        this.d = pa7Var;
        this.e = i;
    }
}
