// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yi1 implements TextWatcher {
    public final /* synthetic */ kj1 a;

    public yi1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        kj1 kj1Var = this.a;
        qi1 qi1Var = kj1Var.f1;
        xs0 xs0Var = kj1Var.O0;
        if (kj1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        kj1Var.N0 = parseLong;
        long j = kj1Var.D0.amount;
        if (parseLong > j) {
            kj1Var.N0 = j;
            kj1Var.L0 = true;
            xs0Var.setText(Long.toString(j));
            xs0Var.setSelection(xs0Var.getText().length());
            kj1Var.L0 = false;
        }
        kj1Var.M0 = kj1Var.N0 == kj1Var.D0.amount;
        gl.r(qi1Var);
        qi1Var.run();
        kj1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
