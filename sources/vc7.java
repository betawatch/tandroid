// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vc7 extends pd2 {
    public final /* synthetic */ vs Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc7(vs vsVar, Context context, int i, d57 d57Var, ule uleVar) {
        super(context, i, false, d57Var, uleVar);
        this.Ye = vsVar;
    }

    @Override // pd2
    public final void P3(dc7 dc7Var, xb7 xb7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.P3(dc7Var, xb7Var, z, z2, z3, z4);
        wc7 wc7Var = (wc7) this.Ye.d;
        int i = wc7.h0;
        wc7Var.h(this);
    }

    @Override // pd2, android.view.View, fke
    public final void invalidate() {
        super.invalidate();
        ((wc7) this.Ye.d).f.invalidate();
    }

    @Override // pd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wc7 wc7Var = (wc7) this.Ye.d;
        int i5 = wc7.h0;
        wc7Var.h(this);
    }

    @Override // pd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((wc7) this.Ye.d).f.invalidate();
    }
}
