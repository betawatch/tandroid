// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zc7 extends yd2 {
    public final /* synthetic */ js ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc7(js jsVar, Context context, int i, b57 b57Var, k0c k0cVar) {
        super(context, i, false, b57Var, k0cVar);
        this.ze = jsVar;
    }

    @Override // yd2
    public final void L3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.L3(fc7Var, ac7Var, z, z2, z3, z4);
        bd7 bd7Var = (bd7) this.ze.d;
        int i = bd7.e0;
        bd7Var.h(this);
    }

    @Override // yd2, android.view.View, xyb
    public final void invalidate() {
        super.invalidate();
        ((bd7) this.ze.d).f.invalidate();
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bd7 bd7Var = (bd7) this.ze.d;
        int i5 = bd7.e0;
        bd7Var.h(this);
    }

    @Override // yd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((bd7) this.ze.d).f.invalidate();
    }
}
