// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        hl.r(qi1Var);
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
