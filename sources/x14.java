// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x14 implements View.OnFocusChangeListener {
    public final /* synthetic */ w44 a;

    public x14(w44 w44Var) {
        this.a = w44Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = ul.G0();
            w44 w44Var = this.a;
            w44Var.X0 = G0;
            yw6.d0(w44Var.d1).O(w44Var.X0, false);
        }
    }
}
