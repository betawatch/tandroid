// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x72 implements TextWatcher {
    public final /* synthetic */ w72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c30 c;

    public x72(c30 c30Var, w72 w72Var, int i) {
        this.c = c30Var;
        this.a = w72Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        b82 b82Var = (b82) this.c.e;
        w72 w72Var = this.a;
        if (w72Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? b82Var.z0 : b82Var.y0;
        yc9 L = b82Var.L.L(i2);
        if (L != null && b82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            zw3.l(editable, w72Var.getEditField().getPaint().getFontMetricsInt(), false);
            b82Var.O.setDirection(1);
            b82Var.O.setDelegate(w72Var);
            b82Var.O.setTranslationY(L.a.getY());
            b82Var.O.e();
        }
        if (i == 11) {
            b82Var.d0 = editable;
        } else {
            b82Var.c0 = editable;
        }
        if (L != null) {
            b82Var.w0(i2, L.a);
        }
        b82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
