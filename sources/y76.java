// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y76 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;

    public /* synthetic */ y76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                if (!c86Var.O) {
                    if (editable.toString().equals("0")) {
                        c86Var.G.setText("");
                        break;
                    } else {
                        try {
                            int parseInt = Integer.parseInt(editable.toString());
                            if (parseInt <= 100000) {
                                c86Var.a0(parseInt);
                                break;
                            } else {
                                c86Var.b0();
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            c86Var.b0();
                            return;
                        }
                    }
                }
                break;
            default:
                bw3.l(editable, c86Var.L.getPaint().getFontMetricsInt(), false);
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
