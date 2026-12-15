// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vc8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final e61 l;
    public boolean m;
    public final gn n;
    public int o;
    public final /* synthetic */ wc8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public vc8(wc8 wc8Var) {
        this.r = wc8Var;
        this.l = new e61(wc8Var);
        this.n = new gn(wc8Var, 0L, 320L, f73.h);
    }

    public final void a(Canvas canvas) {
        wc8 wc8Var = this.r;
        Paint paint = wc8Var.b;
        canvas.save();
        float a = this.l.a(0.05f);
        RectF rectF = this.p;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        this.d.rewind();
        this.d.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.d);
        canvas.drawPaint(this.a);
        if (this.f) {
            this.e.rewind();
            this.e.moveTo(rectF.right, rectF.top);
            this.e.lineTo(rectF.right, rectF.bottom);
            this.e.lineTo(rectF.left, rectF.bottom);
            this.e.close();
            canvas.drawPath(this.e, this.b);
        }
        canvas.restore();
        if (this.g) {
            canvas.save();
            float width = rectF.width() * 0.315f;
            RectF rectF2 = bm.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.33f), bm.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(bm.O(2.0f));
            paint.setColor(gyb.u0(gyb.X5, wc8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (bm.U1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (wc8Var.e) {
                if (this.k == null) {
                    Drawable drawable = wc8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ss9.w(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ss9.w(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) o40.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) o40.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
                this.k.draw(canvas);
            } else {
                if (this.i == null) {
                    this.i = new Path();
                }
                if (this.j == null) {
                    Paint paint2 = new Paint(1);
                    this.j = paint2;
                    paint2.setColor(-1);
                    this.j.setStyle(Paint.Style.STROKE);
                    this.j.setStrokeCap(Paint.Cap.ROUND);
                }
                this.j.setStrokeWidth(bm.M(2.0f));
                this.i.rewind();
                float X1 = bm.X1(d, bm.M(5.0f), bm.M(4.0f));
                this.i.moveTo(rectF.centerX() - X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() + X1, rectF.centerY() + X1);
                this.i.moveTo(rectF.centerX() + X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() - X1, rectF.centerY() + X1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(dj7 dj7Var) {
        wc8 wc8Var = this.r;
        cyb cybVar = wc8Var.a;
        if (dj7Var == null) {
            return;
        }
        int[] iArr = dj7Var.g;
        int[] iArr2 = dj7Var.h;
        boolean o = cybVar == null ? gyb.I.o() : cybVar.a();
        byte b = wc8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(dj7Var.e(0, cybVar));
            paint.setColor(dj7Var.o(o) ? dj7Var.e(1, cybVar) : dj7Var.e(0, cybVar));
            this.f = dj7Var.o(o);
            this.g = false;
            return;
        }
        if (o && dj7Var.g() != dj7Var.f() && dj7Var.i() == dj7Var.f()) {
            paint2.setColor(dj7Var.e(1, cybVar));
            paint.setColor(dj7Var.e(0, cybVar));
        } else {
            paint2.setColor(dj7Var.e(0, cybVar));
            paint.setColor(dj7Var.e(1, cybVar));
        }
        this.c.setColor(dj7Var.e(2, cybVar));
        this.f = dj7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = dj7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
