// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xj1 implements TextWatcher {
    public final /* synthetic */ jk1 a;

    public xj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jk1 jk1Var = this.a;
        pj1 pj1Var = jk1Var.f1;
        vt0 vt0Var = jk1Var.O0;
        if (jk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        jk1Var.N0 = parseLong;
        long j = jk1Var.D0.amount;
        if (parseLong > j) {
            jk1Var.N0 = j;
            jk1Var.L0 = true;
            vt0Var.setText(Long.toString(j));
            vt0Var.setSelection(vt0Var.getText().length());
            jk1Var.L0 = false;
        }
        jk1Var.M0 = jk1Var.N0 == jk1Var.D0.amount;
        ol.r(pj1Var);
        pj1Var.run();
        jk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
