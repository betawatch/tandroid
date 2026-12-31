// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zj1 extends tb9 {
    public final /* synthetic */ dk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj1(dk1 dk1Var, Activity activity, wue wueVar, gk1 gk1Var) {
        super(activity, wueVar, gk1Var);
        this.g0 = dk1Var;
    }

    @Override // urf, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.g0.y.T0 && super.canScrollHorizontally(i);
    }
}
