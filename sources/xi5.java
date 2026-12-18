// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xi5 implements TextWatcher {
    public final /* synthetic */ rk5 a;

    public xi5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        rk5 rk5Var = this.a;
        ko koVar = rk5Var.E1;
        rk5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = rk5Var.V1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        koVar.a();
        koVar.setText(valueOf);
        koVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            uy0.H.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
