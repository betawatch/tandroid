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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vy0 {
    private final Path A;
    public final xy0 a;
    public final View b;
    public int c;
    public int d;
    public final mn e;
    public final mn f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final hg0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final qnb u;
    public qnb v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public vy0(View view, xy0 xy0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        hg0 f0 = brb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = xy0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        r53 r53Var = r53.h;
        this.e = new mn(320L, view, r53Var);
        this.f = new mn(320L, view, r53Var);
        this.r = xy0Var.F;
        String b = xy0Var.b();
        textPaint = yy0.getTextPaint();
        this.u = new qnb(uw3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, hm.o());
        int i = xy0Var.q;
        this.n = i;
        this.p = hm.B(i) < 0.721f;
        o oVar = xy0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = b10.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                }
            }
        }
        this.q = xy0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(hm.L(12.0f), hm.L(12.0f));
        path.moveTo(hm.L(12.0f), 0.0f);
        path.lineTo(0.0f, hm.L(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, hm.L(6.33f) / 2.0f);
        path2.lineTo(hm.L(12.66f) / 2.0f, (-hm.L(6.33f)) / 2.0f);
        path2.lineTo(hm.L(12.66f), hm.L(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        int f5 = co2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f5);
        float f6 = f2 * 255.0f;
        paint.setAlpha((int) f6);
        paint.setShadowLayer(hm.L(2.33f), 0.0f, hm.L(1.0f), brb.p1(f2, TLObject.FLAG_28));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i2 = 0;
        fArr[0] = f;
        float R1 = hm.R1(f, 0.0f, this.w);
        fArr[7] = R1;
        fArr[6] = R1;
        fArr[5] = R1;
        fArr[4] = R1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f7 = this.q;
        if (f7 <= 0.0f || this.w <= 0.0f || f2 <= 0.0f) {
            i = -16777216;
        } else {
            canvas.save();
            canvas.clipPath(this.y);
            int p1 = brb.p1(0.07f * f2 * this.w, hm.B(f5) > 0.721f ? -16777216 : -1);
            Paint paint2 = this.h;
            paint2.setColor(p1);
            float f8 = rectF.left;
            float f9 = rectF.top;
            float width = (rectF.width() * f7) + f8;
            i = -16777216;
            canvas.drawRect(f8, f9, width, rectF.bottom, paint2);
            canvas.restore();
        }
        float R12 = hm.R1(this.o ? 1.0f : 0.0f, this.p ? 1.0f : 0.0f, this.w);
        int f10 = co2.f(R12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f10);
        paint3.setStrokeWidth(hm.L(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f11 = co2.f(R12, 553648127, 553648127);
        int L = hm.L(25.0f) + (-hm.L(25.0f));
        int i3 = -hm.L(25.0f);
        int L2 = hm.L(25.0f) + hm.L(25.0f);
        int L3 = hm.L(25.0f);
        hg0 hg0Var = this.l;
        hg0Var.setBounds(L, i3, L2, L3);
        if (this.k != f11) {
            this.k = f11;
            brb.F1(hg0Var, f11, false);
        }
        hg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + hm.L(18.0f), rectF.centerY() - hm.L(6.0f));
        float f12 = f6 * f3;
        int i4 = (int) f12;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - hm.L(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f12));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int L4 = hm.L(24.0f);
            canvas.save();
            Rect rect = hm.Q;
            float f13 = L4;
            float f14 = f13 / 2.0f;
            rect.set((int) (rectF.left + hm.L(56.0f)), (int) (rectF.centerY() - f14), (int) (rectF.left + hm.L(56.0f) + f13), (int) (rectF.centerY() + f14));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i2 = hm.L(4.0f) + L4;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float L5 = hm.L(24.0f);
                int intrinsicHeight = (int) ((L5 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = hm.Q;
                float f15 = (L5 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + hm.L(56.0f)), (int) (rectF.centerY() - f15), (int) ((intrinsicHeight * 0.7f) + rectF.left + hm.L(56.0f)), (int) (rectF.centerY() + f15));
                if (f10 != this.t) {
                    this.t = f10;
                    drawable.setColorFilter(new PorterDuffColorFilter(f10, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i2 = intrinsicHeight - hm.L(2.0f);
            }
        }
        qnb qnbVar = this.v;
        if (qnbVar != null) {
            qnbVar.p = (int) ((rectF.width() - hm.L(100.0f)) - r6);
            f4 = 1.0f;
            qnbVar.c(rectF.left + hm.L(60.0f) + i2, rectF.centerY(), te4.z(1.0f, this.w, f2, f3), f10, canvas);
        } else {
            f4 = 1.0f;
        }
        float width2 = rectF.width() - hm.L(100.0f);
        qnb qnbVar2 = this.u;
        qnbVar2.p = (int) (width2 - r6);
        float L6 = rectF.left + hm.L(60.0f) + i2;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f4 = this.w;
        }
        qnbVar2.c(L6, centerY, f3 * f4 * f2, f10, canvas);
    }

    public final float b() {
        float c = c();
        return this.f.d(this.d >= 0) * (c < 0.0f ? c + 1.0f : (c < 0.0f || c >= 1.0f) ? (1.0f - Math.min(1.0f, c - 1.0f)) * 0.87f : hm.R1(1.0f, 0.87f, c));
    }

    public final float c() {
        if (this.d < 0) {
            return this.c;
        }
        return this.e.e(false, this.c);
    }
}
