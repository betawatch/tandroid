// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yv3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ jw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ aw3 d;

    public yv3(aw3 aw3Var, int i, jw3 jw3Var, boolean z) {
        this.d = aw3Var;
        this.a = i;
        this.b = jw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        aw3 aw3Var = this.d;
        boolean z = aw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                aw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                jw3 jw3Var = this.b;
                jw3Var.setText(subSequence);
                jw3Var.setSelection(jw3Var.length());
                aw3Var.a = false;
            }
            aw3Var.b(editable);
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
        ho hoVar = aw3Var.y;
        if (hoVar == null || i <= 0) {
            return;
        }
        hoVar.a();
        aw3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
