// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yi7 extends eg2 {
    public final /* synthetic */ lt Ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi7(lt ltVar, Context context, int i, bb7 bb7Var, h8c h8cVar) {
        super(context, i, false, bb7Var, h8cVar);
        this.Ke = ltVar;
    }

    @Override // eg2
    public final void M3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.M3(fi7Var, ai7Var, z, z2, z3, z4);
        aj7 aj7Var = (aj7) this.Ke.d;
        int i = aj7.h0;
        aj7Var.h(this);
    }

    @Override // eg2, android.view.View, t6c
    public final void invalidate() {
        super.invalidate();
        ((aj7) this.Ke.d).f.invalidate();
    }

    @Override // eg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        aj7 aj7Var = (aj7) this.Ke.d;
        int i5 = aj7.h0;
        aj7Var.h(this);
    }

    @Override // eg2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((aj7) this.Ke.d).f.invalidate();
    }
}
