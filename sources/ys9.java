// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ d61 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ h8c e;

    public /* synthetic */ ys9(Runnable runnable, d61 d61Var, Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = d61Var;
        this.d = context;
        this.e = h8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.e;
        Context context = this.d;
        d61 d61Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 10), h8cVar)).j();
                break;
            case 1:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 12), h8cVar)).j();
                break;
            default:
                runnable.run();
                d61Var.c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 13), h8cVar)).j();
                break;
        }
    }
}
