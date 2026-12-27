// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vj5 implements TextWatcher {
    public final /* synthetic */ pl5 a;

    public vj5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pl5 pl5Var = this.a;
        ip ipVar = pl5Var.E1;
        pl5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = pl5Var.V1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        ipVar.a();
        ipVar.setText(valueOf);
        ipVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            oz0.H.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
