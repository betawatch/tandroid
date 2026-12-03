// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvc b;

    public /* synthetic */ yuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                em1 em1Var = cvcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                cvcVar.p();
                break;
        }
    }
}
