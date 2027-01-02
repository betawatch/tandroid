// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xu0 implements TextWatcher {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public boolean c;
    public final /* synthetic */ EditTextBoldCursor d;
    public final /* synthetic */ FrameLayout e;

    public xu0(eu3 eu3Var, int i, ou3 ou3Var, boolean z) {
        this.e = eu3Var;
        this.b = i;
        this.d = ou3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        FrameLayout frameLayout = this.e;
        int i = this.b;
        EditTextBoldCursor editTextBoldCursor = this.d;
        switch (b) {
            case 0:
                CharSequence text = editTextBoldCursor.getText();
                if (!this.c && text.length() > i) {
                    this.c = true;
                    text = text.subSequence(0, i);
                    editTextBoldCursor.setText(text);
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    this.c = false;
                }
                ((wx7) frameLayout).c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(text));
                break;
            default:
                ou3 ou3Var = (ou3) editTextBoldCursor;
                eu3 eu3Var = (eu3) frameLayout;
                if (!eu3Var.a) {
                    if (i > 0 && editable != null && editable.length() > i) {
                        eu3Var.a = true;
                        ou3Var.setText(editable.subSequence(0, i));
                        ou3Var.setSelection(ou3Var.length());
                        eu3Var.a = false;
                    }
                    eu3Var.b(editable);
                }
                if (this.c) {
                    while (true) {
                        int indexOf = editable.toString().indexOf("\n");
                        if (indexOf >= 0) {
                            editable.delete(indexOf, indexOf + 1);
                        }
                    }
                }
                wo woVar = eu3Var.y;
                if (woVar != null && i > 0) {
                    woVar.a();
                    eu3Var.c();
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

    public xu0(EditTextBoldCursor editTextBoldCursor, int i, wx7 wx7Var) {
        this.d = editTextBoldCursor;
        this.b = i;
        this.e = wx7Var;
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
