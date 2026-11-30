// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vt3 extends su3 {
    public final /* synthetic */ kqb W;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ yt3 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt3(yt3 yt3Var, Context context, jpa jpaVar, kqb kqbVar, boolean z) {
        super(context, jpaVar, null, 4, true, null);
        this.b0 = yt3Var;
        this.W = kqbVar;
        this.a0 = z;
    }

    @Override // su3
    public final boolean a() {
        return this.b0.r && super.a();
    }

    @Override // su3
    public final boolean b() {
        return this.b0.s;
    }

    @Override // su3
    public final int h() {
        return this.b0.a();
    }

    @Override // su3
    public final void i(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, sc6.M0(2131744911, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new qac(gl.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(sc6.M0(2131744082, null));
        hpb hpbVar = new hpb();
        hpbVar.a |= 8;
        spannableStringBuilder3.setSpan(new ipb(hpbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, sc6.M0(2131746056, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        yt3 yt3Var = this.b0;
        gn gnVar = yt3Var.y;
        kl klVar = yt3Var.w;
        if (klVar != null) {
            gnVar.u(klVar.a(pqb.v0(yt3Var.x <= 0 ? pqb.p7 : pqb.P5, this.W), false));
        }
        int min = Math.min(gl.M(48.0f), getHeight());
        boolean z = this.a0;
        float f = z ? 0.0f : -gl.M(1.0f);
        gnVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - gl.M((z ? 0 : 44) + 12), f + getHeight());
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b0.y || super.verifyDrawable(drawable);
    }
}
