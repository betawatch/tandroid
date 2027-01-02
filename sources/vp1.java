// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vp1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public vp1(vb5 vb5Var, kc2 kc2Var, boolean z) {
        this.d = vb5Var;
        this.c = kc2Var;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                yq1 yq1Var = ku1Var.t1;
                if (yq1Var != null) {
                    yq1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return ku1Var.Y6();
            default:
                vb5 vb5Var = (vb5) obj2;
                mx mxVar = vb5Var.I1;
                mxVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vb5Var.h4 = null;
                kc2 kc2Var = (kc2) obj;
                vb5Var.S3.h(kc2Var);
                if (vb5Var.k2) {
                    vb5Var.k2 = false;
                    vb5Var.z0(true);
                    if (this.b && kc2Var != null) {
                        mxVar.B0(0);
                    }
                    vb5Var.k2 = true;
                } else {
                    vb5Var.z0(true);
                }
                vb5Var.b.requestLayout();
                return false;
        }
    }

    public vp1(ku1 ku1Var, ViewTreeObserver viewTreeObserver) {
        this.d = ku1Var;
        this.c = viewTreeObserver;
    }
}
