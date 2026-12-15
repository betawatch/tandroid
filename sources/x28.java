// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x28 extends y28 {
    public final n7 M;

    public x28(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.M = n7Var;
        n7Var.setTextSize(1, 18.0f);
        gzb.X(n7Var, eyb.A6, null);
        gzb.D(n7Var, eyb.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        gzb.l(n7Var, 30, eyb.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, j3f.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.M;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // y28, xxb
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
