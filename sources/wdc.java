// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class wdc extends View {
    public final ia9 a;
    public final ho b;
    public final Paint c;
    public final Paint d;
    public final e61 e;
    public boolean f;
    public final gn h;

    public wdc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new e61(this);
        t63 t63Var = t63.h;
        this.h = new gn(this, 0L, 240L, t63Var);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(2.66f));
        paint.setShadowLayer(bm.O(3.0f), 0.0f, bm.M(1.66f), 805306368);
        paint2.setColor(855638016);
        ia9 ia9Var = new ia9(R.raw.group_pip_delete_icon, bm.M(48.0f), bm.M(48.0f), true, null);
        this.a = ia9Var;
        ia9Var.N(this);
        ia9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        ia9Var.h = true;
        ia9Var.L(0);
        ia9Var.F(true);
        ia9Var.start();
        ho hoVar = new ho(true, true, false);
        this.b = hoVar;
        hoVar.n(0.3f, 250L, t63Var);
        hoVar.N = bm.q.x;
        hoVar.w(bm.M(14.0f));
        hoVar.u(-1);
        hoVar.s(bm.O(1.33f), bm.M(1.0f), TLObject.FLAG_30);
        hoVar.t(kh6.M0(2131743533, null), true, true);
        hoVar.b = 17;
    }

    public final void a(boolean z, boolean z2) {
        this.e.c(z);
        this.b.t(kh6.M0((z || z2) ? 2131743532 : 2131743533, null), true, true);
        boolean z3 = z && !z2;
        this.f = z3;
        ia9 ia9Var = this.a;
        if (z3) {
            if (ia9Var.b0 > 34) {
                ia9Var.J(0, false, false);
            }
            ia9Var.L(33);
            ia9Var.start();
        } else {
            ia9Var.L(z2 ? 66 : 0);
            ia9Var.start();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = bm.M(30.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float d = (this.h.d(this.f) * bm.M(3.0f)) + M;
        canvas.drawCircle(width, height, d, this.d);
        canvas.drawCircle(width, height, d, this.c);
        float M2 = bm.M(48.0f) / 2.0f;
        ia9 ia9Var = this.a;
        ia9Var.setBounds((int) (width - M2), (int) (height - M2), (int) (width + M2), (int) (M2 + height));
        ia9Var.draw(canvas);
        int width2 = getWidth();
        int height2 = getHeight();
        ho hoVar = this.b;
        hoVar.setBounds(0, (int) (height + M + bm.M(7.0f)), width2, height2);
        hoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, bm.M(120.0f));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }
}
