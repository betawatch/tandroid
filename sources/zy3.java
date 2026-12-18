// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zy3 extends yz3 {
    public final /* synthetic */ f6c g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ cz3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy3(cz3 cz3Var, Context context, l4b l4bVar, f6c f6cVar, boolean z) {
        super(context, l4bVar, null, 4, true, null);
        this.i0 = cz3Var;
        this.g0 = f6cVar;
        this.h0 = z;
    }

    @Override // yz3
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // yz3
    public final boolean b() {
        return this.i0.s;
    }

    @Override // yz3
    public final int i() {
        return this.i0.a();
    }

    @Override // yz3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, on6.M0(2131744786, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
        spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(on6.M0(2131743957, null));
        a5c a5cVar = new a5c();
        a5cVar.a |= 8;
        spannableStringBuilder3.setSpan(new b5c(a5cVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, on6.M0(2131745943, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        cz3 cz3Var = this.i0;
        jo joVar = cz3Var.y;
        gm gmVar = cz3Var.w;
        if (gmVar != null) {
            joVar.u(gmVar.a(j6c.u0(cz3Var.x <= 0 ? j6c.j7 : j6c.J5, this.g0), false));
        }
        int min = Math.min(cm.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -cm.M(1.0f);
        joVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - cm.M((z ? 0 : 44) + 12), f + getHeight());
        joVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
