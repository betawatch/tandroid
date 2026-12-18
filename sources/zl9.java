// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zl9 extends FrameLayout {
    public final ji6 a;
    public final mi6 b;
    public final CheckBoxSquare c;

    public zl9(Context context, f6c f6cVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, zdf.d(18, 18.0f, (on6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ji6 ji6Var = new ji6(this);
        this.a = ji6Var;
        mi6 mi6Var = new mi6(context, ji6Var, f6cVar);
        this.b = mi6Var;
        m7c.X(mi6Var, j6c.A6, f6cVar);
        m7c.G(mi6Var, j6c.D6, f6cVar);
        mi6Var.setTextSize(1, 15.0f);
        mi6Var.setMaxLines(2);
        mi6Var.setGravity((on6.a0 ? 5 : 3) | 16);
        mi6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = on6.a0;
        addView(mi6Var, zdf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
        setWillNotDraw(false);
    }

    public CheckBoxSquare getCheckBox() {
        return this.c;
    }

    public TextView getTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ji6 ji6Var = this.a;
        if (ji6Var != null) {
            canvas.save();
            mi6 mi6Var = this.b;
            canvas.translate(mi6Var.getLeft(), mi6Var.getTop());
            if (ji6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    public void setChecked(boolean z) {
        this.c.a(z, true);
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
