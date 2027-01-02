// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x68 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final u51 l;
    public boolean m;
    public final un n;
    public int o;
    public final /* synthetic */ y68 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public x68(y68 y68Var) {
        this.r = y68Var;
        this.l = new u51(y68Var);
        this.n = new un(y68Var, 0L, 320L, q33.h);
    }

    public final void a(Canvas canvas) {
        y68 y68Var = this.r;
        Paint paint = y68Var.b;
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
            RectF rectF2 = pm.P;
            float f = width / 2.0f;
            rectF2.set(rectF.centerX() - f, rectF.centerY() - f, rectF.centerX() + f, rectF.centerY() + f);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, pm.M(2.33f), pm.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(pm.O(2.0f));
            paint.setColor(eve.u0(eve.X5, y68Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (pm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (y68Var.e) {
                if (this.k == null) {
                    Drawable drawable = y68Var.getContext().getResources().getDrawable(R.drawable.msg_mini_lock3);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) dja.w(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) dja.w(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(pm.M(2.0f));
                this.i.rewind();
                float Y1 = pm.Y1(e, pm.M(5.0f), pm.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(hd7 hd7Var) {
        y68 y68Var = this.r;
        ave aveVar = y68Var.a;
        if (hd7Var == null) {
            return;
        }
        int[] iArr = hd7Var.g;
        int[] iArr2 = hd7Var.h;
        boolean o = aveVar == null ? eve.I.o() : aveVar.a();
        byte b = y68Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        if (b != 1) {
            paint2.setColor(hd7Var.e(0, aveVar));
            paint.setColor(hd7Var.o(o) ? hd7Var.e(1, aveVar) : hd7Var.e(0, aveVar));
            this.f = hd7Var.o(o);
            this.g = false;
            return;
        }
        if (o && hd7Var.g() != hd7Var.f() && hd7Var.i() == hd7Var.f()) {
            paint2.setColor(hd7Var.e(1, aveVar));
            paint.setColor(hd7Var.e(0, aveVar));
        } else {
            paint2.setColor(hd7Var.e(0, aveVar));
            paint.setColor(hd7Var.e(1, aveVar));
        }
        this.c.setColor(hd7Var.e(2, aveVar));
        this.f = hd7Var.h(o) != (o ? iArr2 : iArr)[0];
        int j = hd7Var.j(o);
        if (o) {
            iArr = iArr2;
        }
        this.g = j != iArr[0];
    }
}
