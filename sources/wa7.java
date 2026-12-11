// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wa7 extends td2 {
    public final /* synthetic */ is Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa7(is isVar, Context context, int i, x27 x27Var, ewb ewbVar) {
        super(context, i, false, x27Var, ewbVar);
        this.Yd = isVar;
    }

    @Override // td2
    public final void A3(ca7 ca7Var, x97 x97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.A3(ca7Var, x97Var, z, z2, z3, z4);
        ya7 ya7Var = (ya7) this.Yd.d;
        int i = ya7.e0;
        ya7Var.h(this);
    }

    @Override // td2, android.view.View, sub
    public final void invalidate() {
        super.invalidate();
        ((ya7) this.Yd.d).f.invalidate();
    }

    @Override // td2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ya7 ya7Var = (ya7) this.Yd.d;
        int i5 = ya7.e0;
        ya7Var.h(this);
    }

    @Override // td2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ya7) this.Yd.d).f.invalidate();
    }
}
