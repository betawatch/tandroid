// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vv3 extends vw3 {
    public final /* synthetic */ ewb d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ yv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv3(yv3 yv3Var, Context context, bva bvaVar, ewb ewbVar, boolean z) {
        super(context, bvaVar, null, 4, true, null);
        this.f0 = yv3Var;
        this.d0 = ewbVar;
        this.e0 = z;
    }

    @Override // vw3
    public final boolean a() {
        return this.f0.r && super.a();
    }

    @Override // vw3
    public final boolean b() {
        return this.f0.s;
    }

    @Override // vw3
    public final int i() {
        return this.f0.a();
    }

    @Override // vw3
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, jh6.M0(2131744838, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131748817, null));
        spannableStringBuilder2.setSpan(new dgc(am.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(jh6.M0(2131744009, null));
        bvb bvbVar = new bvb();
        bvbVar.a |= 8;
        spannableStringBuilder3.setSpan(new cvb(bvbVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, jh6.M0(2131745995, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        yv3 yv3Var = this.f0;
        ho hoVar = yv3Var.y;
        em emVar = yv3Var.w;
        if (emVar != null) {
            hoVar.u(emVar.a(jwb.w0(yv3Var.x <= 0 ? jwb.p7 : jwb.P5, this.d0), false));
        }
        int min = Math.min(am.M(48.0f), getHeight());
        boolean z = this.e0;
        float f = z ? 0.0f : -am.M(1.0f);
        hoVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - am.M((z ? 0 : 44) + 12), f + getHeight());
        hoVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f0.y || super.verifyDrawable(drawable);
    }
}
