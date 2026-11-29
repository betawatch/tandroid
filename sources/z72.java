// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z72 implements TextWatcher {
    public final /* synthetic */ y72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s30 c;

    public z72(s30 s30Var, y72 y72Var, int i) {
        this.c = s30Var;
        this.a = y72Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        d82 d82Var = (d82) this.c.e;
        y72 y72Var = this.a;
        if (y72Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? d82Var.o0 : d82Var.n0;
        xa9 L = d82Var.s.L(i2);
        if (L != null && d82Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            uw3.l(editable, y72Var.getEditField().getPaint().getFontMetricsInt(), false);
            d82Var.y.setDirection(1);
            d82Var.y.setDelegate(y72Var);
            d82Var.y.setTranslationY(L.a.getY());
            d82Var.y.e();
        }
        if (i == 11) {
            d82Var.P = editable;
        } else {
            d82Var.O = editable;
        }
        if (L != null) {
            d82Var.i0(i2, L.a);
        }
        d82Var.S();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
