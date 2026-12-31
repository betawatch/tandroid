// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti1 b;

    public /* synthetic */ yh1(ti1 ti1Var, byte b) {
        this.a = b;
        this.b = ti1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti1 ti1Var = this.b;
        switch (b) {
            case 0:
                ti1Var.getClass();
                os2.v(null, 2131752184, j41.b0(ti1Var), R.raw.done, 36);
                break;
            default:
                ti1Var.g1();
                break;
        }
    }
}
