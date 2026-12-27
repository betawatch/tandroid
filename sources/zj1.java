// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk1 b;

    public /* synthetic */ zj1(uk1 uk1Var, byte b) {
        this.a = b;
        this.b = uk1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uk1 uk1Var = this.b;
        switch (b) {
            case 0:
                uk1Var.getClass();
                sw2.v(null, 2131752184, x51.b0(uk1Var), R.raw.done, 36);
                break;
            default:
                uk1Var.g1();
                break;
        }
    }
}
