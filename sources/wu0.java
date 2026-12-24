// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n48 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ wu0(n48 n48Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = n48Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        n48 n48Var = this.b;
        switch (b) {
            case 0:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                n48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
