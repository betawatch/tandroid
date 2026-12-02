// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
