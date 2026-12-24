// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yt1 extends in5 {
    public final /* synthetic */ zv1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(zv1 zv1Var, Activity activity) {
        super(activity, 3);
        this.l1 = zv1Var;
    }

    @Override // in5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.S1);
    }
}
