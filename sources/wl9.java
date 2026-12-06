// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wl9 implements TextWatcher {
    public final /* synthetic */ xl9 a;

    public wl9(xl9 xl9Var) {
        this.a = xl9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        xl9 xl9Var = this.a;
        if (xl9Var.Z1 != null) {
            xl9Var.Z1 = null;
            xl9Var.W1.i(fg6.M0(2131754044, null), true, true);
            hhc hhcVar = xl9Var.Q1;
            if (hhcVar != null) {
                hhcVar.O(true);
            }
        }
        xl9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
