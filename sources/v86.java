// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v86 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ v86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                if (!z86Var.O) {
                    if (editable.toString().equals("0")) {
                        z86Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                z86Var.a0(parseInt);
                                break;
                            } else {
                                z86Var.b0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            z86Var.b0();
                            return;
                        }
                    }
                }
                break;
            default:
                zw3.l(editable, z86Var.L.getPaint().getFontMetricsInt(), false);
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
