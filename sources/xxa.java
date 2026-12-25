// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xxa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a1b b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ xxa(a1b a1bVar, z6c z6cVar, int i, qh7 qh7Var) {
        this.b = a1bVar;
        this.c = z6cVar;
        this.e = i;
        this.d = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ef[] efVarArr = {new ef(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = epa.B(i).v0(this.d, null, new sk0(efVarArr, (byte) 10));
                if (v0 != 0) {
                    cn.h3(new bya(efVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                a1b a1bVar = this.b;
                Context context = a1bVar.getContext();
                z6c z6cVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                ef efVar = alertDialog$Builder.a;
                efVar.Q0 = false;
                qh7 qh7Var = this.d;
                if (qh7Var.n4()) {
                    efVar.V = uo6.M0(2131744277, null);
                    efVar.X = uo6.M0(2131744278, null);
                } else {
                    efVar.V = uo6.M0(2131744282, null);
                    efVar.X = uo6.M0(2131744283, null);
                }
                alertDialog$Builder.j(uo6.M0(2131744294, null), new cp(a1bVar, z6cVar, qh7Var, this.e, (byte) 10));
                k09.z(null, 2131752532, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ xxa(a1b a1bVar, z6c z6cVar, qh7 qh7Var, int i) {
        this.b = a1bVar;
        this.c = z6cVar;
        this.d = qh7Var;
        this.e = i;
    }
}
