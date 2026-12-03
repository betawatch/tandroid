// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wuc implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cvc b;

    public /* synthetic */ wuc(cvc cvcVar, byte b) {
        this.a = b;
        this.b = cvcVar;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        cvc cvcVar = this.b;
        switch (b) {
            case 0:
                cvcVar.C = f;
                cvcVar.a.invalidate();
                break;
            case 1:
                cvcVar.c0 = f;
                em1 em1Var = cvcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                cvcVar.a0 = f;
                em1 em1Var2 = cvcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
