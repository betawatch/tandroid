// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vu3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ gv3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xu3 d;

    public vu3(xu3 xu3Var, int i, gv3 gv3Var, boolean z) {
        this.d = xu3Var;
        this.a = i;
        this.b = gv3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        xu3 xu3Var = this.d;
        boolean z = xu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                xu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                gv3 gv3Var = this.b;
                gv3Var.setText(subSequence);
                gv3Var.setSelection(gv3Var.length());
                xu3Var.a = false;
            }
            xu3Var.b(editable);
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
        gn gnVar = xu3Var.y;
        if (gnVar == null || i <= 0) {
            return;
        }
        gnVar.a();
        xu3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
