// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yj2 extends LinearLayout {
    public final /* synthetic */ bk2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj2(bk2 bk2Var, Activity activity) {
        super(activity);
        this.a = bk2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
