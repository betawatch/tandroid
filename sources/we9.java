// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ trb e;

    public /* synthetic */ we9(Runnable runnable, e31 e31Var, Context context, trb trbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = e31Var;
        this.d = context;
        this.e = trbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        trb trbVar = this.e;
        Context context = this.d;
        e31 e31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 10), trbVar)).j();
                break;
            case 1:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 12), trbVar)).j();
                break;
            default:
                runnable.run();
                e31Var.c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 13), trbVar)).j();
                break;
        }
    }
}
