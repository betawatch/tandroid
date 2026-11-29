// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo1 b;
    public final /* synthetic */ d41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ e73 e;

    public /* synthetic */ zd9(vo1 vo1Var, d41 d41Var, Context context, e73 e73Var, byte b) {
        this.a = b;
        this.b = vo1Var;
        this.c = d41Var;
        this.d = context;
        this.e = e73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e73 e73Var = this.e;
        Context context = this.d;
        d41 d41Var = this.c;
        vo1 vo1Var = this.b;
        switch (b) {
            case 0:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 10), e73Var)).j();
                break;
            case 1:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 12), e73Var)).j();
                break;
            default:
                vo1Var.run();
                d41Var.c(hm.N2(nd6.M0(2131754480, null), -1, 2, new xg1(context, (byte) 13), e73Var)).j();
                break;
        }
    }
}
