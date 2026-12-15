// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft3 b;

    public /* synthetic */ zs3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                ft3Var.b();
                break;
            case 1:
                ft3Var.e = false;
                ct3 ct3Var = ft3Var.s;
                if (ct3Var != null) {
                    ct3Var.a(true);
                    ft3Var.s = null;
                }
                et3 et3Var = ft3Var.n;
                if (et3Var != null) {
                    et3Var.a();
                }
                ft3Var.c = false;
                ft3Var.d();
                break;
            default:
                if (ft3Var.c && ft3Var.r != null) {
                    ft3Var.n.b(R.raw.error, 3500, ki6.N0("VideoConvertFail"));
                    ft3Var.c = false;
                    ft3Var.d();
                    break;
                }
                break;
        }
    }
}
