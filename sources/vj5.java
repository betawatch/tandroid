// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vj5 implements TextWatcher {
    public final /* synthetic */ wj5 a;

    public vj5(wj5 wj5Var) {
        this.a = wj5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        wj5 wj5Var = this.a;
        zj5 zj5Var = wj5Var.h;
        if (wj5Var.c != 0) {
            zj5Var.getConnectionsManager().cancelRequest(wj5Var.c, true);
            wj5Var.c = 0;
        }
        uj5 uj5Var = wj5Var.d;
        if (uj5Var != null) {
            bm.r(uj5Var);
        }
        wj5Var.e = null;
        if (trim.isEmpty()) {
            zj5Var.j0(null);
            return;
        }
        uj5 uj5Var2 = new uj5(this, trim, (byte) 1);
        wj5Var.d = uj5Var2;
        bm.g3(uj5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
