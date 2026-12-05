// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ c41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ hvb e;

    public /* synthetic */ vh9(Runnable runnable, c41 c41Var, Context context, hvb hvbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = c41Var;
        this.d = context;
        this.e = hvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hvb hvbVar = this.e;
        Context context = this.d;
        c41 c41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 10), hvbVar)).j();
                break;
            case 1:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 12), hvbVar)).j();
                break;
            default:
                runnable.run();
                c41Var.c(pl.P2(ag6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 13), hvbVar)).j();
                break;
        }
    }
}
