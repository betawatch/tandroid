// default package

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class va8 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb8 b;

    public /* synthetic */ va8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                if (!jb8Var.a1 && jb8Var.U0 != 0 && jb8Var.Z[0].length() == jb8Var.U0) {
                    jb8Var.M.callOnClick();
                    break;
                }
                break;
            default:
                ArrayList arrayList = jb8Var.V0;
                HashMap hashMap = jb8Var.X0;
                if (!jb8Var.a1) {
                    jb8Var.a1 = true;
                    String i = mh8.i(jb8Var.Z[1].getText().toString(), false);
                    jb8Var.Z[1].setText(i);
                    dn5 dn5Var = (dn5) jb8Var.Z[2];
                    if (i.length() == 0) {
                        dn5Var.setHintText((String) null);
                        dn5Var.setHint(wi6.M0(2131746965, null));
                        jb8Var.Z[0].setText(wi6.M0(2131752090, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        String str2 = i.substring(i2) + jb8Var.Z[2].getText().toString();
                                        jb8Var.Z[1].setText(substring);
                                        str = str2;
                                        i = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i.substring(1) + jb8Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = jb8Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 == null || (indexOf = arrayList.indexOf(str3)) == -1) {
                            dn5Var.setHintText((String) null);
                            dn5Var.setHint(wi6.M0(2131746965, null));
                            jb8Var.Z[0].setText(wi6.M0(2131742233, null));
                        } else {
                            jb8Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str4 = (String) jb8Var.Y0.get(i);
                            if (str4 != null) {
                                dn5Var.setHintText(str4.replace('X', (char) 8211));
                                dn5Var.setHint((CharSequence) null);
                            }
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = jb8Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            dn5Var.requestFocus();
                            dn5Var.setText(str);
                            dn5Var.setSelection(dn5Var.length());
                        }
                    }
                    jb8Var.a1 = false;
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
