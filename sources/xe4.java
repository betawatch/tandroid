// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xe4 extends lz3 {
    public final gm i2;
    public int j2;
    public final jo k2;
    public final /* synthetic */ int l2;
    public final /* synthetic */ f6c m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe4(Activity activity, f6c f6cVar, int i, f6c f6cVar2) {
        super(activity, f6cVar);
        this.l2 = i;
        this.m2 = f6cVar2;
        this.i2 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.k2 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.i2.a(j6c.u0(this.j2 < 0 ? j6c.j7 : j6c.J5, this.m2), false);
        jo joVar = this.k2;
        joVar.u(a);
        joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        joVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
        spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, on6.M0(2131751703, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, on6.M0(2131745943, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jo joVar = this.k2;
        if (joVar != null) {
            this.j2 = this.l2 - charSequence.length();
            joVar.a();
            joVar.t(this.j2 > 4 ? "" : String.valueOf(this.j2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.k2 || super.verifyDrawable(drawable);
    }
}
