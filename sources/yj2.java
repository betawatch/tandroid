// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
