// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class xo9 implements TextWatcher {
    public final /* synthetic */ bp9 a;

    public xo9(bp9 bp9Var) {
        this.a = bp9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        bp9 bp9Var = this.a;
        if (bp9Var.j2 || bp9Var.f2 == null) {
            return;
        }
        if (!bp9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            lv9.o(editable2, 0, editable.length(), 1, true, bp9Var.y2);
        }
        if (bp9Var.o2 || bp9Var.k2 || bp9Var.l2) {
            bp9Var.f2.l1(editable2);
            return;
        }
        bp9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        bp9Var.j2 = false;
        ap9 ap9Var = bp9Var.f2;
        if (z) {
            ap9Var.F1(bp9Var);
        } else {
            ap9Var.l1(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ap9 ap9Var;
        bp9 bp9Var = this.a;
        if (bp9Var.j2 || (ap9Var = bp9Var.f2) == null) {
            return;
        }
        ap9Var.z(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        bp9 bp9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            bp9Var.z2 = SystemClock.uptimeMillis();
        }
        bp9Var.w2 = true;
        bp9Var.O();
        bp9Var.setLongClickable(bp9Var.length() == 0);
    }
}
