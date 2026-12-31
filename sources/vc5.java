// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vc5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ vc5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.S3.h(null);
                pm.a4(rd5Var.d4);
                rd5Var.b.requestLayout();
                break;
            default:
                rd5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.S3.h(null);
                pm.a4(rd5Var.d4);
                rd5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
