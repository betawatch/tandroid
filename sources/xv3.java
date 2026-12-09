// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xv3 extends xw3 {
    public final /* synthetic */ iwb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ aw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv3(aw3 aw3Var, Context context, hva hvaVar, iwb iwbVar, boolean z) {
        super(context, hvaVar, null, 4, true, null);
        this.f0 = aw3Var;
        this.d0 = iwbVar;
        this.e0 = z;
    }

    @Override // xw3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // xw3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // xw3
    public final int i() {
        return this.f0.a();
    }

    @Override // xw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, kh6.M0(2131744852, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
        spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(kh6.M0(2131744023, null));
        fvb fvbVar = new fvb();
        fvbVar.a |= 8;
        spannableStringBuilder3.setSpan(new gvb(fvbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, kh6.M0(2131746003, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        aw3 aw3Var = this.f0;
        ho hoVar = aw3Var.y;
        fm fmVar = aw3Var.w;
        if (fmVar != null) {
            hoVar.u(fmVar.a(nwb.w0(aw3Var.x <= 0 ? nwb.p7 : nwb.P5, this.d0), false));
        }
        int min = Math.min(bm.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -bm.M(1.0f);
        hoVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - bm.M((z ? 0 : 44) + 12), f + getHeight());
        hoVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
