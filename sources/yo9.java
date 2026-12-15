// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class yo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp9 b;

    public /* synthetic */ yo9(bp9 bp9Var, byte b) {
        this.a = b;
        this.b = bp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                if (bp9Var.A2 >= 0) {
                    long uptimeMillis = (bp9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && bp9Var.isFocused()) {
                        bp9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = bp9Var.A2;
                        bp9Var.A2 = -1;
                        bp9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!gyb.f1()) {
                    bp9Var.K();
                    break;
                } else {
                    bp9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
