// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class za5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ za5(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                vb5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                vb5Var.S3.h(null);
                pm.a4(vb5Var.d4);
                vb5Var.b.requestLayout();
                break;
            default:
                vb5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                vb5Var.S3.h(null);
                pm.a4(vb5Var.d4);
                vb5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
