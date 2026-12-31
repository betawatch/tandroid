// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yv3 extends xv3 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ wue j2;
    public final /* synthetic */ boolean k2;
    public final /* synthetic */ zv3 l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv3(zv3 zv3Var, Context context, wue wueVar, int i, wue wueVar2, boolean z) {
        super(context, wueVar);
        this.l2 = zv3Var;
        this.i2 = i;
        this.j2 = wueVar2;
        this.k2 = z;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        zv3 zv3Var = this.l2;
        wo woVar = zv3Var.y;
        woVar.u(zv3Var.w.a(ave.u0(zv3Var.x <= 0 ? ave.j7 : ave.J5, this.j2), false));
        woVar.setBounds(getScrollX(), getHeight() - Math.min(pm.M(52.0f), getHeight()), pm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        woVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (this.k2 && menu.findItem(R.id.menu_bold) == null) {
            menu.removeItem(android.R.id.shareText);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
            spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
            spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.M0(2131743850, null));
            qte qteVar = new qte();
            qteVar.a |= 8;
            spannableStringBuilder3.setSpan(new rte(qteVar, 0), 0, spannableStringBuilder3.length(), 33);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 8, spannableStringBuilder3);
            menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, rf6.M0(2131745868, null));
        }
    }

    @Override // xv3, org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zv3 zv3Var = this.l2;
        wo woVar = zv3Var.y;
        if (woVar == null || this.i2 <= 0) {
            return;
        }
        woVar.a();
        zv3Var.c();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.l2.y || super.verifyDrawable(drawable);
    }
}
