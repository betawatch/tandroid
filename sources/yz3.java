// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yz3 implements View.OnFocusChangeListener {
    public final /* synthetic */ x24 a;

    public yz3(x24 x24Var) {
        this.a = x24Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            x24 x24Var = this.a;
            x24Var.X0 = G0;
            ot6.d0(x24Var.d1).O(x24Var.X0, false);
        }
    }
}
