// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xu1 extends pr5 {
    public final /* synthetic */ zw1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu1(zw1 zw1Var, Activity activity) {
        super(activity, 3);
        this.o1 = zw1Var;
    }

    @Override // pr5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cm.M(120.0f)) + this.o1.U1);
    }
}
