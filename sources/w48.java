// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class w48 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l58 b;

    public /* synthetic */ w48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                if (!l58Var.a1 && l58Var.U0 != 0 && l58Var.Z[0].length() == l58Var.U0) {
                    l58Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = l58Var.V0;
                HashMap hashMap = l58Var.X0;
                if (!l58Var.a1) {
                    l58Var.a1 = true;
                    String h = pb8.h(l58Var.Z[1].getText().toString(), false);
                    l58Var.Z[1].setText(h);
                    fj5 fj5Var = (fj5) l58Var.Z[2];
                    if (h.length() == 0) {
                        fj5Var.setHintText((String) null);
                        fj5Var.setHint(ue6.M0(2131747089, null));
                        l58Var.Z[0].setText(ue6.M0(2131752091, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = h.substring(i) + l58Var.Z[2].getText().toString();
                                        l58Var.Z[1].setText(substring);
                                        str = str2;
                                        h = substring;
                                        z = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = h.substring(1) + l58Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = l58Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(h);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            fj5Var.setHintText((String) null);
                            fj5Var.setHint(ue6.M0(2131747089, null));
                            l58Var.Z[0].setText(ue6.M0(2131742407, null));
                        } else {
                            l58Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) l58Var.Y0.get(h);
                            if (str4 != null) {
                                fj5Var.setHintText(str4.replace('X', (char) 8211));
                                fj5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = l58Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            fj5Var.requestFocus();
                            fj5Var.setText(str);
                            fj5Var.setSelection(fj5Var.length());
                        }
                    }
                    l58Var.a1 = false;
                    break;
                }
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
