// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x20 extends bi9 {
    public boolean f3;
    public final /* synthetic */ p30 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(p30 p30Var, Activity activity) {
        super(activity, null);
        this.g3 = p30Var;
    }

    @Override // bi9
    public final boolean L0(float f) {
        p30 p30Var = this.g3;
        return f < p30Var.t1.getY() - ((float) p30Var.n1.getTop());
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p30 p30Var = this.g3;
        int i5 = p30Var.h2;
        if (i5 != -1 && !p30Var.i1.o0) {
            this.f3 = true;
            p30Var.o1.g1(i5, p30Var.i2 - p30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            p30Var.h2 = -1;
            return;
        }
        if (p30Var.g2) {
            p30Var.g2 = false;
            this.f3 = true;
            if (p30Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
