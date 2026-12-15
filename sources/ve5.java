// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ve5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ ve5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.P3.h(null);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                break;
            default:
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.P3.h(null);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
