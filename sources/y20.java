// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y20 extends hf9 {
    public boolean g3;
    public final /* synthetic */ q30 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(q30 q30Var, Activity activity) {
        super(activity, null);
        this.h3 = q30Var;
    }

    @Override // hf9
    public final boolean J0(float f) {
        q30 q30Var = this.h3;
        return f < q30Var.t1.getY() - ((float) q30Var.n1.getTop());
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q30 q30Var = this.h3;
        int i5 = q30Var.h2;
        if (i5 != -1 && !q30Var.i1.o0) {
            this.g3 = true;
            q30Var.o1.g1(i5, q30Var.i2 - q30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.g3 = false;
            q30Var.h2 = -1;
            return;
        }
        if (q30Var.g2) {
            q30Var.g2 = false;
            this.g3 = true;
            if (q30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.g3 = false;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
