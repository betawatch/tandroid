// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wea implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yga b;
    public final /* synthetic */ ave c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ int e;

    public /* synthetic */ wea(yga ygaVar, ave aveVar, int i, n57 n57Var) {
        this.b = ygaVar;
        this.c = aveVar;
        this.e = i;
        this.d = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bf[] bfVarArr = {new bf(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = u6a.B(i).v0(this.d, null, new pj0(bfVarArr, (byte) 10));
                if (v0 != 0) {
                    pm.i3(new afa(bfVarArr, i, v0, (byte) 0), 500L);
                    break;
                }
                break;
            default:
                yga ygaVar = this.b;
                Context context = ygaVar.getContext();
                ave aveVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                bf bfVar = alertDialog$Builder.a;
                bfVar.Q0 = false;
                n57 n57Var = this.d;
                if (n57Var.p4()) {
                    bfVar.V = md6.M0(2131744207, null);
                    bfVar.X = md6.M0(2131744208, null);
                } else {
                    bfVar.V = md6.M0(2131744212, null);
                    bfVar.X = md6.M0(2131744213, null);
                }
                alertDialog$Builder.j(md6.M0(2131744224, null), new po(ygaVar, aveVar, n57Var, this.e, (byte) 10));
                qm8.z(null, 2131752532, alertDialog$Builder, null);
                break;
        }
    }

    public /* synthetic */ wea(yga ygaVar, ave aveVar, n57 n57Var, int i) {
        this.b = ygaVar;
        this.c = aveVar;
        this.d = n57Var;
        this.e = i;
    }
}
