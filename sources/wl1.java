// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wl1 implements TextWatcher {
    public final /* synthetic */ im1 a;

    public wl1(im1 im1Var) {
        this.a = im1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        im1 im1Var = this.a;
        ol1 ol1Var = im1Var.i1;
        ad adVar = im1Var.R0;
        if (im1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        im1Var.Q0 = parseLong;
        long j = im1Var.G0.amount;
        if (parseLong > j) {
            im1Var.Q0 = j;
            im1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            im1Var.O0 = false;
        }
        im1Var.P0 = im1Var.Q0 == im1Var.G0.amount;
        an.r(ol1Var);
        ol1Var.run();
        im1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
