// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yj1 implements TextWatcher {
    public final /* synthetic */ kk1 a;

    public yj1(kk1 kk1Var) {
        this.a = kk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        kk1 kk1Var = this.a;
        qj1 qj1Var = kk1Var.f1;
        wt0 wt0Var = kk1Var.O0;
        if (kk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        kk1Var.N0 = parseLong;
        long j = kk1Var.D0.amount;
        if (parseLong > j) {
            kk1Var.N0 = j;
            kk1Var.L0 = true;
            wt0Var.setText(Long.toString(j));
            wt0Var.setSelection(wt0Var.getText().length());
            kk1Var.L0 = false;
        }
        kk1Var.M0 = kk1Var.N0 == kk1Var.D0.amount;
        pl.r(qj1Var);
        qj1Var.run();
        kk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
