// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xb7 extends yd2 {
    public final /* synthetic */ js je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb7(js jsVar, Context context, int i, y37 y37Var, cyb cybVar) {
        super(context, i, false, y37Var, cybVar);
        this.je = jsVar;
    }

    @Override // yd2
    public final void B3(db7 db7Var, ya7 ya7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(db7Var, ya7Var, z, z2, z3, z4);
        zb7 zb7Var = (zb7) this.je.d;
        int i = zb7.e0;
        zb7Var.h(this);
    }

    @Override // yd2, android.view.View, qwb
    public final void invalidate() {
        super.invalidate();
        ((zb7) this.je.d).f.invalidate();
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        zb7 zb7Var = (zb7) this.je.d;
        int i5 = zb7.e0;
        zb7Var.h(this);
    }

    @Override // yd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((zb7) this.je.d).f.invalidate();
    }
}
