// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ys3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et3 b;

    public /* synthetic */ ys3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                et3Var.b();
                break;
            case 1:
                et3Var.e = false;
                bt3 bt3Var = et3Var.s;
                if (bt3Var != null) {
                    bt3Var.a(true);
                    et3Var.s = null;
                }
                dt3 dt3Var = et3Var.n;
                if (dt3Var != null) {
                    dt3Var.a();
                }
                et3Var.c = false;
                et3Var.d();
                break;
            default:
                if (et3Var.c && et3Var.r != null) {
                    et3Var.n.b(R.raw.error, 3500, hi6.N0("VideoConvertFail"));
                    et3Var.c = false;
                    et3Var.d();
                    break;
                }
                break;
        }
    }
}
