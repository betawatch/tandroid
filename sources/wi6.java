// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj6 b;

    public /* synthetic */ wi6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                if (!aj6Var.R) {
                    if (editable.toString().equals("0")) {
                        aj6Var.J.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                aj6Var.i0(parseInt);
                                break;
                            } else {
                                aj6Var.j0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            aj6Var.j0();
                            return;
                        }
                    }
                }
                break;
            default:
                s24.l(editable, aj6Var.O.getPaint().getFontMetricsInt(), false);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
