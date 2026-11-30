// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zt3 extends vu3 {
    public final /* synthetic */ trb W;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ cu3 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt3(cu3 cu3Var, Context context, rqa rqaVar, trb trbVar, boolean z) {
        super(context, rqaVar, null, 4, true, null);
        this.b0 = cu3Var;
        this.W = trbVar;
        this.a0 = z;
    }

    @Override // vu3
    public final boolean a() {
        return this.b0.r && super.a();
    }

    @Override // vu3
    public final boolean b() {
        return this.b0.s;
    }

    @Override // vu3
    public final int h() {
        return this.b0.a();
    }

    @Override // vu3
    public final void i(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, xd6.M0(2131744911, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new xbc(hl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xd6.M0(2131744082, null));
        pqb pqbVar = new pqb();
        pqbVar.a |= 8;
        spannableStringBuilder3.setSpan(new qqb(pqbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, xd6.M0(2131746056, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        cu3 cu3Var = this.b0;
        hn hnVar = cu3Var.y;
        ll llVar = cu3Var.w;
        if (llVar != null) {
            hnVar.u(llVar.a(xrb.v0(cu3Var.x <= 0 ? xrb.p7 : xrb.P5, this.W), false));
        }
        int min = Math.min(hl.M(48.0f), getHeight());
        boolean z = this.a0;
        float f = z ? 0.0f : -hl.M(1.0f);
        hnVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - hl.M((z ? 0 : 44) + 12), f + getHeight());
        hnVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b0.y || super.verifyDrawable(drawable);
    }
}
