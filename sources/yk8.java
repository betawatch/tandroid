// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yk8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final v71 l;
    public boolean m;
    public final io n;
    public int o;
    public final /* synthetic */ zk8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public yk8(zk8 zk8Var) {
        this.r = zk8Var;
        this.l = new v71(zk8Var);
        this.n = new io(zk8Var, 0L, 320L, m93.h);
    }

    public final void a(Canvas canvas) {
        zk8 zk8Var = this.r;
        Paint paint = zk8Var.b;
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
            RectF rectF2 = cn.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, cn.M(2.33f), cn.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(cn.O(2.0f));
            paint.setColor(l8c.u0(l8c.X5, zk8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (cn.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (zk8Var.e) {
                if (this.k == null) {
                    Drawable drawable = zk8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) xyb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) xyb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) y50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) y50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(cn.M(2.0f));
                this.i.rewind();
                float Y1 = cn.Y1(e, cn.M(5.0f), cn.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(fq7 fq7Var) {
        zk8 zk8Var = this.r;
        h8c h8cVar = zk8Var.a;
        if (fq7Var == null) {
            return;
        }
        int[] iArr = fq7Var.g;
        int[] iArr2 = fq7Var.h;
        boolean o = h8cVar == null ? l8c.I.o() : h8cVar.a();
        byte b = zk8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(fq7Var.e(0, h8cVar));
            paint.setColor(fq7Var.o(o) ? fq7Var.e(1, h8cVar) : fq7Var.e(0, h8cVar));
            this.f = fq7Var.o(o);
            this.g = false;
            return;
        }
        if (o && fq7Var.g() != fq7Var.f() && fq7Var.i() == fq7Var.f()) {
            paint2.setColor(fq7Var.e(1, h8cVar));
            paint.setColor(fq7Var.e(0, h8cVar));
        } else {
            paint2.setColor(fq7Var.e(0, h8cVar));
            paint.setColor(fq7Var.e(1, h8cVar));
        }
        this.c.setColor(fq7Var.e(2, h8cVar));
        this.f = fq7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = fq7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
