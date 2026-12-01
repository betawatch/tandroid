// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y04 implements View.OnFocusChangeListener {
    public final /* synthetic */ x34 a;

    public y04(x34 x34Var) {
        this.a = x34Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            x34 x34Var = this.a;
            x34Var.X0 = G0;
            ov6.d0(x34Var.d1).O(x34Var.X0, false);
        }
    }
}
