// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ws9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ fi7 e;

    public /* synthetic */ ws9(yx1 yx1Var, Activity activity, h8c h8cVar, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = activity;
        this.d = h8cVar;
        this.e = fi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.e;
        h8c h8cVar = this.d;
        Activity activity = this.c;
        yx1 yx1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 3), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                break;
            case 1:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, b2), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                break;
            default:
                d61.b0(yx1Var).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new p9(activity, (byte) 4), h8cVar)).j();
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                break;
        }
    }
}
