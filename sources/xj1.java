// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xj1 implements TextWatcher {
    public final /* synthetic */ jk1 a;

    public xj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jk1 jk1Var = this.a;
        oj1 oj1Var = jk1Var.f1;
        wc wcVar = jk1Var.O0;
        if (jk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        jk1Var.N0 = parseLong;
        long j = jk1Var.D0.amount;
        if (parseLong > j) {
            jk1Var.N0 = j;
            jk1Var.L0 = true;
            wcVar.setText(Long.toString(j));
            wcVar.setSelection(wcVar.getText().length());
            jk1Var.L0 = false;
        }
        jk1Var.M0 = jk1Var.N0 == jk1Var.D0.amount;
        hm.r(oj1Var);
        oj1Var.run();
        jk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
