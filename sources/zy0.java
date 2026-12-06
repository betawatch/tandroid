// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zy0 {
    private final Path A;
    public final bz0 a;
    public final View b;
    public int c;
    public int d;
    public final zm e;
    public final zm f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final kg0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final hsb u;
    public hsb v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public zy0(View view, bz0 bz0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        kg0 f0 = svb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = bz0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        n63 n63Var = n63.h;
        this.e = new zm(320L, view, n63Var);
        this.f = new zm(320L, view, n63Var);
        this.r = bz0Var.F;
        String b = bz0Var.b();
        textPaint = cz0.getTextPaint();
        this.u = new hsb(yx3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, ul.o());
        int i = bz0Var.q;
        this.n = i;
        this.p = ul.B(i) < 0.721f;
        o oVar = bz0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = f10.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                }
            }
        }
        this.q = bz0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(ul.M(12.0f), ul.M(12.0f));
        path.moveTo(ul.M(12.0f), 0.0f);
        path.lineTo(0.0f, ul.M(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, ul.M(6.33f) / 2.0f);
        path2.lineTo(ul.M(12.66f) / 2.0f, (-ul.M(6.33f)) / 2.0f);
        path2.lineTo(ul.M(12.66f), ul.M(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        int f5 = qo2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f5);
        float f6 = f2 * 255.0f;
        paint.setAlpha((int) f6);
        paint.setShadowLayer(ul.M(2.33f), 0.0f, ul.M(1.0f), svb.r1(f2, TLObject.FLAG_28));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i2 = 0;
        fArr[0] = f;
        float T1 = ul.T1(f, 0.0f, this.w);
        fArr[7] = T1;
        fArr[6] = T1;
        fArr[5] = T1;
        fArr[4] = T1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f7 = this.q;
        if (f7 <= 0.0f || this.w <= 0.0f || f2 <= 0.0f) {
            i = -16777216;
        } else {
            canvas.save();
            canvas.clipPath(this.y);
            int r1 = svb.r1(0.07f * f2 * this.w, ul.B(f5) > 0.721f ? -16777216 : -1);
            Paint paint2 = this.h;
            paint2.setColor(r1);
            float f8 = rectF.left;
            float f9 = rectF.top;
            float width = (rectF.width() * f7) + f8;
            i = -16777216;
            canvas.drawRect(f8, f9, width, rectF.bottom, paint2);
            canvas.restore();
        }
        float T12 = ul.T1(this.o ? 1.0f : 0.0f, this.p ? 1.0f : 0.0f, this.w);
        int f10 = qo2.f(T12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f10);
        paint3.setStrokeWidth(ul.M(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f11 = qo2.f(T12, 553648127, 553648127);
        int M = ul.M(25.0f) + (-ul.M(25.0f));
        int i3 = -ul.M(25.0f);
        int M2 = ul.M(25.0f) + ul.M(25.0f);
        int M3 = ul.M(25.0f);
        kg0 kg0Var = this.l;
        kg0Var.setBounds(M, i3, M2, M3);
        if (this.k != f11) {
            this.k = f11;
            svb.H1(kg0Var, f11, false);
        }
        kg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + ul.M(18.0f), rectF.centerY() - ul.M(6.0f));
        float f12 = f6 * f3;
        int i4 = (int) f12;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - ul.M(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f12));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int M4 = ul.M(24.0f);
            canvas.save();
            Rect rect = ul.Q;
            float f13 = M4;
            float f14 = f13 / 2.0f;
            rect.set((int) (rectF.left + ul.M(56.0f)), (int) (rectF.centerY() - f14), (int) (rectF.left + ul.M(56.0f) + f13), (int) (rectF.centerY() + f14));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i2 = ul.M(4.0f) + M4;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float M5 = ul.M(24.0f);
                int intrinsicHeight = (int) ((M5 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = ul.Q;
                float f15 = (M5 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + ul.M(56.0f)), (int) (rectF.centerY() - f15), (int) ((intrinsicHeight * 0.7f) + rectF.left + ul.M(56.0f)), (int) (rectF.centerY() + f15));
                if (f10 != this.t) {
                    this.t = f10;
                    drawable.setColorFilter(new PorterDuffColorFilter(f10, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i2 = intrinsicHeight - ul.M(2.0f);
            }
        }
        hsb hsbVar = this.v;
        if (hsbVar != null) {
            hsbVar.p = (int) ((rectF.width() - ul.M(100.0f)) - r6);
            f4 = 1.0f;
            hsbVar.c(rectF.left + ul.M(60.0f) + i2, rectF.centerY(), xg4.z(1.0f, this.w, f2, f3), f10, canvas);
        } else {
            f4 = 1.0f;
        }
        float width2 = rectF.width() - ul.M(100.0f);
        hsb hsbVar2 = this.u;
        hsbVar2.p = (int) (width2 - r6);
        float M6 = rectF.left + ul.M(60.0f) + i2;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f4 = this.w;
        }
        hsbVar2.c(M6, centerY, f3 * f4 * f2, f10, canvas);
    }

    public final float b() {
        float c = c();
        return this.f.d(this.d >= 0) * (c < 0.0f ? c + 1.0f : (c < 0.0f || c >= 1.0f) ? (1.0f - Math.min(1.0f, c - 1.0f)) * 0.87f : ul.T1(1.0f, 0.87f, c));
    }

    public final float c() {
        if (this.d < 0) {
            return this.c;
        }
        return this.e.e(false, this.c);
    }
}
