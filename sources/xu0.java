// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m08 b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ xu0(m08 m08Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = m08Var;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        m08 m08Var = this.b;
        switch (b) {
            case 0:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 1:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            default:
                m08Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
        }
    }
}
