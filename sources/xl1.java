// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xl1 implements TextWatcher {
    public final /* synthetic */ jm1 a;

    public xl1(jm1 jm1Var) {
        this.a = jm1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jm1 jm1Var = this.a;
        pl1 pl1Var = jm1Var.i1;
        ad adVar = jm1Var.R0;
        if (jm1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        jm1Var.Q0 = parseLong;
        long j = jm1Var.G0.amount;
        if (parseLong > j) {
            jm1Var.Q0 = j;
            jm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            jm1Var.O0 = false;
        }
        jm1Var.P0 = jm1Var.Q0 == jm1Var.G0.amount;
        an.r(pl1Var);
        pl1Var.run();
        jm1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
