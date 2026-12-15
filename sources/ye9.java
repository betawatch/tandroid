// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ye9 extends FrameLayout {
    public final ad6 a;
    public final dd6 b;
    public final CheckBoxSquare c;

    public ye9(Context context, rxb rxbVar) {
        super(context);
        CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
        this.c = checkBoxSquare;
        checkBoxSquare.setDuplicateParentStateEnabled(false);
        checkBoxSquare.setFocusable(false);
        checkBoxSquare.setFocusableInTouchMode(false);
        checkBoxSquare.setClickable(false);
        addView(checkBoxSquare, x2f.d(18, 18.0f, (fi6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        ad6 ad6Var = new ad6(this);
        this.a = ad6Var;
        dd6 dd6Var = new dd6(context, ad6Var, rxbVar);
        this.b = dd6Var;
        xyb.X(dd6Var, vxb.A6, rxbVar);
        xyb.G(dd6Var, vxb.D6, rxbVar);
        dd6Var.setTextSize(1, 15.0f);
        dd6Var.setMaxLines(2);
        dd6Var.setGravity((fi6.a0 ? 5 : 3) | 16);
        dd6Var.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = fi6.a0;
        addView(dd6Var, x2f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 16.0f : 58.0f, 21.0f, z ? 58.0f : 16.0f, 21.0f));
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
        ad6 ad6Var = this.a;
        if (ad6Var != null) {
            canvas.save();
            dd6 dd6Var = this.b;
            canvas.translate(dd6Var.getLeft(), dd6Var.getTop());
            if (ad6Var.g(canvas)) {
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
