// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wk5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ wk5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.S3.h(null);
                cn.Z3(yl5Var.d4);
                yl5Var.b.requestLayout();
                break;
            default:
                yl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.S3.h(null);
                cn.Z3(yl5Var.d4);
                yl5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
