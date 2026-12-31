// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ j41 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ wue e;

    public /* synthetic */ vf9(Runnable runnable, j41 j41Var, Context context, wue wueVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = j41Var;
        this.d = context;
        this.e = wueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wue wueVar = this.e;
        Context context = this.d;
        j41 j41Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 10), wueVar)).j();
                break;
            case 1:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 12), wueVar)).j();
                break;
            default:
                runnable.run();
                j41Var.c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 13), wueVar)).j();
                break;
        }
    }
}
