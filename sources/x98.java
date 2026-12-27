// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x98 extends y98 {
    public final n7 P;

    public x98(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        hrd.X(n7Var, fqd.A6, null);
        hrd.D(n7Var, fqd.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        hrd.l(n7Var, 30, fqd.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, hyg.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // y98, ypd
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
