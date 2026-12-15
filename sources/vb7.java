// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vb7 extends yd2 {
    public final /* synthetic */ js je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb7(js jsVar, Context context, int i, w37 w37Var, ayb aybVar) {
        super(context, i, false, w37Var, aybVar);
        this.je = jsVar;
    }

    @Override // yd2
    public final void B3(bb7 bb7Var, wa7 wa7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(bb7Var, wa7Var, z, z2, z3, z4);
        xb7 xb7Var = (xb7) this.je.d;
        int i = xb7.e0;
        xb7Var.h(this);
    }

    @Override // yd2, android.view.View, owb
    public final void invalidate() {
        super.invalidate();
        ((xb7) this.je.d).f.invalidate();
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xb7 xb7Var = (xb7) this.je.d;
        int i5 = xb7.e0;
        xb7Var.h(this);
    }

    @Override // yd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((xb7) this.je.d).f.invalidate();
    }
}
