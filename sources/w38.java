// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class w38 extends View {
    public long H;
    public float I;
    public final int[] J;
    public final float K;
    public final v38 a;
    public final RectF b;
    private final Path c;
    public final d8b d;
    public final sn e;
    public final sn f;
    public final uo h;
    public final Paint n;
    public final Paint r;
    public final Drawable s;
    public final xlb w;
    public int x;
    public boolean y;

    public w38(Context context, v38 v38Var, bn0 bn0Var) {
        super(context);
        this.b = new RectF();
        this.c = new Path();
        h63 h63Var = h63.h;
        this.e = new sn(320L, this, h63Var);
        this.f = new sn(320L, this, h63Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.J = new int[2];
        this.K = 1.0f;
        this.a = v38Var;
        cxh.a(this);
        this.s = context.getResources().getDrawable(R.drawable.star).mutate();
        xlb xlbVar = new xlb();
        this.w = xlbVar;
        xlbVar.a = bn0Var;
        xlbVar.a();
        uo uoVar = new uo(false, true, true);
        this.h = uoVar;
        uoVar.u(-9866632);
        uoVar.w(nm.M(9.0f));
        uoVar.setCallback(this);
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        so2 so2Var = new so2(R.drawable.star, 0);
        so2Var.L = 1.8f;
        so2Var.M = 1.8f;
        setCount(0);
        this.d = new d8b(1, 50);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float M = nm.M(38.0f);
        float e = this.e.e(this.y);
        float e2 = this.f.e(this.x > 0);
        float width = (getWidth() - M) / 2.0f;
        float height = (getHeight() - M) / 2.0f;
        float width2 = (getWidth() + M) / 2.0f;
        float height2 = (getHeight() + M) / 2.0f;
        RectF rectF = this.b;
        rectF.set(width, height, width2, height2);
        int f = ro2.f(e, -14670806, -548067);
        Paint paint = this.n;
        paint.setColor(f);
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        xlb xlbVar = this.w;
        xlbVar.setBounds(i, i2, i3, i4);
        xlbVar.g.setColor(f);
        xlbVar.invalidateSelf();
        xlbVar.draw(canvas);
        int M2 = nm.M(20.0f);
        int width3 = (getWidth() - M2) / 2;
        int height3 = (getHeight() - M2) / 2;
        int width4 = (getWidth() + M2) / 2;
        int height4 = (getHeight() + M2) / 2;
        Drawable drawable = this.s;
        drawable.setBounds(width3, height3, width4, height4);
        drawable.draw(canvas);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.c);
        float V1 = nm.V1(5.0f, 15.0f, e);
        d8b d8bVar = this.d;
        d8bVar.h = V1;
        d8bVar.g(rectF);
        d8bVar.d();
        d8bVar.b(canvas, -1, nm.V1(0.5f, 1.0f, e));
        invalidate();
        canvas.restore();
        if (e2 > 0.0f) {
            float M3 = nm.M(12.0f);
            float M4 = nm.M(6.0f);
            uo uoVar = this.h;
            float max = Math.max(M3, uoVar.c() + M4);
            float i5 = uoVar.i() * this.K * e2;
            canvas.save();
            RectF rectF2 = nm.P;
            rectF2.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
            canvas.scale(i5, i5, rectF2.centerX(), rectF2.centerY());
            rectF2.inset(-nm.M(2.0f), -nm.M(2.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.r);
            rectF2.set(getWidth() - max, 0.0f, getWidth(), nm.M(13.0f));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.translate(((max - uoVar.c()) / 2.0f) + rectF2.left, nm.M(6.33f));
            uoVar.u(ro2.f(e, -9866632, -1));
            uoVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.c(this);
    }

    public void setCount(int i) {
        this.x = i;
        uo uoVar = this.h;
        if (i > 50000) {
            uoVar.t(nm.p0(i, 0), true, true);
        } else {
            uoVar.t(ki6.E(i, ','), true, true);
        }
        invalidate();
        requestLayout();
    }

    public void setFilled(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || super.verifyDrawable(drawable);
    }
}
