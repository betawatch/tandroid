// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ypa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nsa b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ int e;

    public /* synthetic */ ypa(nsa nsaVar, ule uleVar, int i, dc7 dc7Var) {
        this.b = nsaVar;
        this.c = uleVar;
        this.e = i;
        this.d = dc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ze[] zeVarArr = {new ze(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = oha.B(i).v0(this.d, null, new wj0(zeVarArr, (byte) 10));
                if (v0 != 0) {
                    nm.i3(new cqa(zeVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                nsa nsaVar = this.b;
                Context context = nsaVar.getContext();
                ule uleVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                ze zeVar = alertDialog$Builder.a;
                zeVar.Q0 = false;
                dc7 dc7Var = this.d;
                if (dc7Var.p4()) {
                    zeVar.V = fj6.M0(2131744244, null);
                    zeVar.X = fj6.M0(2131744245, null);
                } else {
                    zeVar.V = fj6.M0(2131744249, null);
                    zeVar.X = fj6.M0(2131744250, null);
                }
                alertDialog$Builder.j(fj6.M0(2131744261, null), new no(nsaVar, uleVar, dc7Var, this.e, (byte) 10));
                nu8.z(null, 2131752532, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ ypa(nsa nsaVar, ule uleVar, dc7 dc7Var, int i) {
        this.b = nsaVar;
        this.c = uleVar;
        this.d = dc7Var;
        this.e = i;
    }
}
