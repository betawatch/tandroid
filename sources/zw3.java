// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zw3 extends yw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ ayb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ ax3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw3(ax3 ax3Var, Context context, ayb aybVar, int i, ayb aybVar2, boolean z) {
        super(context, aybVar);
        this.i2 = ax3Var;
        this.f2 = i;
        this.g2 = aybVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ax3 ax3Var = this.i2;
        io ioVar = ax3Var.y;
        ioVar.u(ax3Var.w.a(eyb.u0(ax3Var.x <= 0 ? eyb.j7 : eyb.J5, this.g2), false));
        ioVar.setBounds(getScrollX(), getHeight() - Math.min(bm.M(52.0f), getHeight()), bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131748808, null));
            spannableStringBuilder2.setSpan(new fic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ii6.M0(2131743993, null));
            xwb xwbVar = new xwb();
            xwbVar.a |= 8;
            spannableStringBuilder3.setSpan(new ywb(xwbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ii6.M0(2131745979, null));
        }
    }

    @Override // yw3, org.telegram.ui.Components.EditTextBoldCursor, cx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, cx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ax3 ax3Var = this.i2;
        io ioVar = ax3Var.y;
        if (ioVar == null || this.f2 <= 0) {
            return;
        }
        ioVar.a();
        ax3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i2.y || super.verifyDrawable(drawable);
    }
}
