// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x04 implements View.OnFocusChangeListener {
    public final /* synthetic */ w34 a;

    public x04(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            w34 w34Var = this.a;
            w34Var.X0 = G0;
            nv6.d0(w34Var.d1).O(w34Var.X0, false);
        }
    }
}
