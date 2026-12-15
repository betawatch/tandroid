// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yw3 extends xw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ yxb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ zw3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw3(zw3 zw3Var, Context context, yxb yxbVar, int i, yxb yxbVar2, boolean z) {
        super(context, yxbVar);
        this.i2 = zw3Var;
        this.f2 = i;
        this.g2 = yxbVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        zw3 zw3Var = this.i2;
        io ioVar = zw3Var.y;
        ioVar.u(zw3Var.w.a(cyb.u0(zw3Var.x <= 0 ? cyb.j7 : cyb.J5, this.g2), false));
        ioVar.setBounds(getScrollX(), getHeight() - Math.min(bm.M(52.0f), getHeight()), bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hi6.M0(2131748808, null));
            spannableStringBuilder2.setSpan(new dic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(hi6.M0(2131743993, null));
            vwb vwbVar = new vwb();
            vwbVar.a |= 8;
            spannableStringBuilder3.setSpan(new wwb(vwbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, hi6.M0(2131745979, null));
        }
    }

    @Override // xw3, org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zw3 zw3Var = this.i2;
        io ioVar = zw3Var.y;
        if (ioVar == null || this.f2 <= 0) {
            return;
        }
        ioVar.a();
        zw3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
