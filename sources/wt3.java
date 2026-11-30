// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wt3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ hu3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yt3 d;

    public wt3(yt3 yt3Var, int i, hu3 hu3Var, boolean z) {
        this.d = yt3Var;
        this.a = i;
        this.b = hu3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        yt3 yt3Var = this.d;
        boolean z = yt3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                yt3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                hu3 hu3Var = this.b;
                hu3Var.setText(subSequence);
                hu3Var.setSelection(hu3Var.length());
                yt3Var.a = false;
            }
            yt3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                } else {
                    editable.delete(indexOf, indexOf + 1);
                }
            }
        }
        gn gnVar = yt3Var.y;
        if (gnVar == null || i <= 0) {
            return;
        }
        gnVar.a();
        yt3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
