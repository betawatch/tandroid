// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vf4 implements TextWatcher {
    public boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tf4 c;
    public final /* synthetic */ TextView[] d;
    public final /* synthetic */ v1c e;

    public vf4(int i, tf4 tf4Var, TextView[] textViewArr, v1c v1cVar) {
        this.b = i;
        this.c = tf4Var;
        this.d = textViewArr;
        this.e = v1cVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (this.a) {
            return;
        }
        int length = editable.length();
        boolean z = true;
        int i = this.b;
        if (length > i) {
            this.a = true;
            editable.delete(i, editable.length());
            tf4 tf4Var = this.c;
            an.E3(tf4Var);
            try {
                tf4Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            this.a = false;
        }
        TextView[] textViewArr = this.d;
        if (textViewArr[0] != null) {
            if (editable.length() <= 0 && this.e != null) {
                z = false;
            }
            textViewArr[0].setText(oo6.M0(z ? 2131751277 : 2131745885, null));
            textViewArr[0].setTextColor(fqd.v0(null, z ? fqd.B5 : fqd.k7, false));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
