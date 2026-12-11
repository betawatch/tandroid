// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wd9 extends FrameLayout {
    public final ec6 a;
    public final hc6 b;
    public final CheckBoxSquare c;

    public wd9(Context context, ewb ewbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, b1f.d(18, 18.0f, (jh6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ec6 ec6Var = new ec6(this);
        this.a = ec6Var;
        hc6 hc6Var = new hc6(context, ec6Var, ewbVar);
        this.b = hc6Var;
        hxb.X(hc6Var, jwb.G6, ewbVar);
        hxb.G(hc6Var, jwb.J6, ewbVar);
        hc6Var.setTextSize(1, 15.0f);
        hc6Var.setMaxLines(2);
        hc6Var.setGravity((jh6.a0 ? 5 : 3) | 16);
        hc6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = jh6.a0;
        addView(hc6Var, b1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        ec6 ec6Var = this.a;
        if (ec6Var != null) {
            canvas.save();
            hc6 hc6Var = this.b;
            canvas.translate(hc6Var.getLeft(), hc6Var.getTop());
            if (ec6Var.g(canvas)) {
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
