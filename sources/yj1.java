// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk1 b;

    public /* synthetic */ yj1(tk1 tk1Var, byte b) {
        this.a = b;
        this.b = tk1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk1 tk1Var = this.b;
        switch (b) {
            case 0:
                tk1Var.getClass();
                rw2.v(null, 2131752184, w51.b0(tk1Var), R.raw.done, 36);
                break;
            default:
                tk1Var.g1();
                break;
        }
    }
}
