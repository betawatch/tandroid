// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;

    public /* synthetic */ ww3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                cx3Var.b();
                break;
            case 1:
                cx3Var.e = false;
                zw3 zw3Var = cx3Var.s;
                if (zw3Var != null) {
                    zw3Var.a(true);
                    cx3Var.s = null;
                }
                bx3 bx3Var = cx3Var.n;
                if (bx3Var != null) {
                    bx3Var.a();
                }
                cx3Var.c = false;
                cx3Var.d();
                break;
            default:
                if (cx3Var.c && cx3Var.r != null) {
                    cx3Var.n.b(R.raw.error, 3500, xo6.N0("VideoConvertFail"));
                    cx3Var.c = false;
                    cx3Var.d();
                    break;
                }
                break;
        }
    }
}
