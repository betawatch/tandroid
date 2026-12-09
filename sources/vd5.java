// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vd5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ vd5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.P3.h(null);
                bm.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                break;
            default:
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.P3.h(null);
                bm.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
