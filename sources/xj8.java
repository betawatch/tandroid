// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xj8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final t71 l;
    public boolean m;
    public final io n;
    public int o;
    public final /* synthetic */ yj8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public xj8(yj8 yj8Var) {
        this.r = yj8Var;
        this.l = new t71(yj8Var);
        this.n = new io(yj8Var, 0L, 320L, k93.h);
    }

    public final void a(Canvas canvas) {
        yj8 yj8Var = this.r;
        Paint paint = yj8Var.b;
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
            paint.setColor(d7c.u0(d7c.X5, yj8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (cn.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (yj8Var.e) {
                if (this.k == null) {
                    Drawable drawable = yj8Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) bxb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) bxb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) y50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) y50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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

    public final void b(sp7 sp7Var) {
        yj8 yj8Var = this.r;
        z6c z6cVar = yj8Var.a;
        if (sp7Var == null) {
            return;
        }
        int[] iArr = sp7Var.g;
        int[] iArr2 = sp7Var.h;
        boolean o = z6cVar == null ? d7c.I.o() : z6cVar.a();
        byte b = yj8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(sp7Var.e(0, z6cVar));
            paint.setColor(sp7Var.o(o) ? sp7Var.e(1, z6cVar) : sp7Var.e(0, z6cVar));
            this.f = sp7Var.o(o);
            this.g = false;
            return;
        }
        if (o && sp7Var.g() != sp7Var.f() && sp7Var.i() == sp7Var.f()) {
            paint2.setColor(sp7Var.e(1, z6cVar));
            paint.setColor(sp7Var.e(0, z6cVar));
        } else {
            paint2.setColor(sp7Var.e(0, z6cVar));
            paint.setColor(sp7Var.e(1, z6cVar));
        }
        this.c.setColor(sp7Var.e(2, z6cVar));
        this.f = sp7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = sp7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
