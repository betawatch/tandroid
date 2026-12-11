// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x20 extends ye9 {
    public boolean g3;
    public final /* synthetic */ p30 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(p30 p30Var, Activity activity) {
        super(activity, null);
        this.h3 = p30Var;
    }

    @Override // ye9
    public final boolean J0(float f) {
        p30 p30Var = this.h3;
        return f < p30Var.t1.getY() - ((float) p30Var.n1.getTop());
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p30 p30Var = this.h3;
        int i5 = p30Var.h2;
        if (i5 != -1 && !p30Var.i1.o0) {
            this.g3 = true;
            p30Var.o1.g1(i5, p30Var.i2 - p30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.g3 = false;
            p30Var.h2 = -1;
            return;
        }
        if (p30Var.g2) {
            p30Var.g2 = false;
            this.g3 = true;
            if (p30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.g3 = false;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
