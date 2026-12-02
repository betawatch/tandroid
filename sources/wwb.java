// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ xwb f;

    public wwb(xwb xwbVar) {
        this.f = xwbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
    }

    public final void a(Canvas canvas, float f) {
        float f2;
        float f3;
        float f4;
        StaticLayout noThemeStaticLayout;
        float f5;
        float f6;
        float f7;
        byte b;
        xwb xwbVar = this.f;
        ImageReceiver imageReceiver = xwbVar.Q;
        float f8 = xwbVar.e;
        s77 s77Var = xwbVar.T;
        s77 s77Var2 = xwbVar.S;
        float f9 = xwbVar.d;
        float f10 = xwbVar.c;
        byte b2 = xwbVar.L;
        RectF rectF = xwbVar.w;
        if (xwbVar.a0 || xwbVar.E != null) {
            dg2 dg2Var = xwbVar.H;
            f2 = 255.0f;
            int v0 = xwbVar.H.a.l() ? xtb.v0(xtb.Fi, xwbVar.y) : ((g14) dg2Var.a.f.get(dg2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(v0);
            paint.setAlpha((int) (xwbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = jg4.A(1.0f, xwbVar.N, ol.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, xwbVar.getWidth() - A, xwbVar.getHeight() - A);
            float f11 = xwbVar.a;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        } else {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        }
        int i = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i);
        Paint paint3 = this.c;
        paint3.setAlpha(i);
        rectF.set(f10, f10, xwbVar.getWidth() - f10, xwbVar.getHeight() - f10);
        h14 h14Var = xwbVar.H.a;
        if (h14Var != null) {
            if (!h14Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        xwbVar.H.getClass();
                        return;
                    }
                    float M = ol.M(8.0f) + f10;
                    float M2 = ol.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * xwbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(xwbVar.getMeasuredWidth() - (xwbVar.getMeasuredWidth() * 0.65f), M, xwbVar.getMeasuredWidth() - (xwbVar.getMeasuredWidth() * 0.1f), xwbVar.getMeasuredHeight() * 0.32f);
                    }
                    if (b2 == 3) {
                        paint2 = paint3;
                    }
                    if (b2 == 0 || b2 == 3) {
                        f6 = f9;
                        f7 = 2.0f;
                        canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                    } else {
                        f7 = 2.0f;
                        f6 = f9;
                        s77Var2.setBounds((int) rectF.left, ((int) rectF.top) - ol.M(2.0f), ol.M(f3) + ((int) rectF.right), ol.M(2.0f) + ((int) rectF.bottom));
                        s77Var2.Q = (int) (rectF.height() * f4);
                        s77Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + ol.M(5.0f);
                        float M4 = f6 + ol.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(xwbVar.getMeasuredWidth() * 0.1f, xwbVar.getMeasuredHeight() * 0.35f, xwbVar.getMeasuredWidth() * 0.65f, xwbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        s77Var.setBounds(((int) rectF.left) - ol.M(f3), ((int) rectF.top) - ol.M(f7), (int) rectF.right, ol.M(f7) + ((int) rectF.bottom));
                        s77Var.Q = (int) (rectF.height() * f4);
                        s77Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (xwbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - ol.M(8.0f), centerY - ol.M(8.0f), height + ol.M(8.0f), ol.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = xwbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - ol.M(8.0f), i3 - ol.M(8.0f), ol.M(8.0f) + i2, ol.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            xwbVar.H.a.getClass();
        }
        if (xwbVar.U == null) {
            float f12 = xwbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, xwbVar.s);
            canvas.save();
            noThemeStaticLayout = xwbVar.getNoThemeStaticLayout();
            canvas.translate((xwbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, ol.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        h14 h14Var;
        Path path;
        int[] iArr;
        int i;
        xwb xwbVar = this.f;
        float f2 = xwbVar.b;
        Paint paint = xwbVar.r;
        if (this.d == null) {
            dg2 dg2Var = xwbVar.H;
            if (dg2Var == null || (h14Var = dg2Var.a) == null || !h14Var.l() || xwbVar.O == null) {
                canvas.drawRoundRect(xwbVar.w, f2, f2, xwbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = xwbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > xwbVar.getWidth() / xwbVar.getHeight()) {
                int width = (int) ((xwbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - xwbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, xwbVar.getHeight());
            } else {
                int height = (int) ((xwbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (xwbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, xwbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, xwbVar.getWidth(), xwbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof nl7) && (i = (iArr = ((nl7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = xwbVar.c;
            RectF rectF = ol.P;
            rectF.set(f3, f3, xwbVar.getWidth() - f3, xwbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
