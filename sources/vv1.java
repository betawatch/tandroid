// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vv1 extends ws5 {
    public final /* synthetic */ yx1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(yx1 yx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = yx1Var;
    }

    @Override // ws5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cn.M(120.0f)) + this.o1.V1);
    }
}
