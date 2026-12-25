// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ z6c e;

    public /* synthetic */ yr9(Runnable runnable, b61 b61Var, Context context, z6c z6cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = b61Var;
        this.d = context;
        this.e = z6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z6c z6cVar = this.e;
        Context context = this.d;
        b61 b61Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 10), z6cVar)).j();
                break;
            case 1:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 12), z6cVar)).j();
                break;
            default:
                runnable.run();
                b61Var.c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 13), z6cVar)).j();
                break;
        }
    }
}
