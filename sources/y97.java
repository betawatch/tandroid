// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y97 extends ld2 {
    public final /* synthetic */ wr Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y97(wr wrVar, Context context, int i, z17 z17Var, hvb hvbVar) {
        super(context, i, false, z17Var, hvbVar);
        this.Pd = wrVar;
    }

    @Override // ld2, hg0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((aa7) this.Pd.d).f.invalidate();
    }

    @Override // ld2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        aa7 aa7Var = (aa7) this.Pd.d;
        int i5 = aa7.e0;
        aa7Var.h(this);
    }

    @Override // ld2
    public final void z3(e97 e97Var, z87 z87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(e97Var, z87Var, z, z2, z3, z4);
        aa7 aa7Var = (aa7) this.Pd.d;
        int i = aa7.e0;
        aa7Var.h(this);
    }

    @Override // ld2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((aa7) this.Pd.d).f.invalidate();
    }
}
