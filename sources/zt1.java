// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zt1 extends fk5 {
    public final /* synthetic */ bw1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(bw1 bw1Var, Activity activity) {
        super(activity, 3);
        this.X0 = bw1Var;
    }

    @Override // fk5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - ol.M(120.0f)) + this.X0.R1);
    }
}
