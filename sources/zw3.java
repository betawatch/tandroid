// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zw3 extends yw3 {
    public final /* synthetic */ int f2;
    public final /* synthetic */ cyb g2;
    public final /* synthetic */ boolean h2;
    public final /* synthetic */ ax3 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw3(ax3 ax3Var, Context context, cyb cybVar, int i, cyb cybVar2, boolean z) {
        super(context, cybVar);
        this.i2 = ax3Var;
        this.f2 = i;
        this.g2 = cybVar2;
        this.h2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ax3 ax3Var = this.i2;
        io ioVar = ax3Var.y;
        ioVar.u(ax3Var.w.a(gyb.u0(ax3Var.x <= 0 ? gyb.j7 : gyb.J5, this.g2), false));
        ioVar.setBounds(getScrollX(), getHeight() - Math.min(bm.M(52.0f), getHeight()), bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.h2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753658, null));
            spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748808, null));
            spannableStringBuilder2.setSpan(new hic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131743993, null));
            zwb zwbVar = new zwb();
            zwbVar.a |= 8;
            spannableStringBuilder3.setSpan(new axb(zwbVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, ki6.M0(2131745979, null));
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
