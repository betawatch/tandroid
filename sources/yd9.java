// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ op9 e;

    public /* synthetic */ yd9(e eVar, Context context, wqb wqbVar, op9 op9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = wqbVar;
        this.e = op9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        op9 op9Var = this.e;
        wqb wqbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 11), wqbVar)).j();
                hm.c3(op9Var);
                break;
            case 1:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 9), wqbVar)).j();
                hm.c3(op9Var);
                break;
            default:
                d41.b0(eVar).c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 14), wqbVar)).j();
                hm.c3(op9Var);
                break;
        }
    }
}
