// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vx7 extends wx7 {
    public final n7 P;

    public vx7(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        fwe.X(n7Var, eve.A6, null);
        fwe.D(n7Var, eve.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        fwe.l(n7Var, 30, eve.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, f2i.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // wx7, xue
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
