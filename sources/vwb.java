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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ wwb f;

    public vwb(wwb wwbVar) {
        this.f = wwbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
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
        wwb wwbVar = this.f;
        ImageReceiver imageReceiver = wwbVar.Q;
        float f8 = wwbVar.e;
        t77 t77Var = wwbVar.T;
        t77 t77Var2 = wwbVar.S;
        float f9 = wwbVar.d;
        float f10 = wwbVar.c;
        byte b2 = wwbVar.L;
        RectF rectF = wwbVar.w;
        if (wwbVar.a0 || wwbVar.E != null) {
            eg2 eg2Var = wwbVar.H;
            f2 = 255.0f;
            int v0 = wwbVar.H.a.l() ? wtb.v0(wtb.Fi, wwbVar.y) : ((h14) eg2Var.a.f.get(eg2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(v0);
            paint.setAlpha((int) (wwbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = en4.z(1.0f, wwbVar.N, pl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, wwbVar.getWidth() - z, wwbVar.getHeight() - z);
            float f11 = wwbVar.a;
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
        rectF.set(f10, f10, wwbVar.getWidth() - f10, wwbVar.getHeight() - f10);
        i14 i14Var = wwbVar.H.a;
        if (i14Var != null) {
            if (!i14Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        wwbVar.H.getClass();
                        return;
                    }
                    float M = pl.M(8.0f) + f10;
                    float M2 = pl.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * wwbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(wwbVar.getMeasuredWidth() - (wwbVar.getMeasuredWidth() * 0.65f), M, wwbVar.getMeasuredWidth() - (wwbVar.getMeasuredWidth() * 0.1f), wwbVar.getMeasuredHeight() * 0.32f);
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
                        t77Var2.setBounds((int) rectF.left, ((int) rectF.top) - pl.M(2.0f), pl.M(f3) + ((int) rectF.right), pl.M(2.0f) + ((int) rectF.bottom));
                        t77Var2.Q = (int) (rectF.height() * f4);
                        t77Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + pl.M(5.0f);
                        float M4 = f6 + pl.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(wwbVar.getMeasuredWidth() * 0.1f, wwbVar.getMeasuredHeight() * 0.35f, wwbVar.getMeasuredWidth() * 0.65f, wwbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        t77Var.setBounds(((int) rectF.left) - pl.M(f3), ((int) rectF.top) - pl.M(f7), (int) rectF.right, pl.M(f7) + ((int) rectF.bottom));
                        t77Var.Q = (int) (rectF.height() * f4);
                        t77Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (wwbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - pl.M(8.0f), centerY - pl.M(8.0f), height + pl.M(8.0f), pl.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = wwbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - pl.M(8.0f), i3 - pl.M(8.0f), pl.M(8.0f) + i2, pl.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            wwbVar.H.a.getClass();
        }
        if (wwbVar.U == null) {
            float f12 = wwbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, wwbVar.s);
            canvas.save();
            noThemeStaticLayout = wwbVar.getNoThemeStaticLayout();
            canvas.translate((wwbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, pl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        i14 i14Var;
        Path path;
        int[] iArr;
        int i;
        wwb wwbVar = this.f;
        float f2 = wwbVar.b;
        Paint paint = wwbVar.r;
        if (this.d == null) {
            eg2 eg2Var = wwbVar.H;
            if (eg2Var == null || (i14Var = eg2Var.a) == null || !i14Var.l() || wwbVar.O == null) {
                canvas.drawRoundRect(wwbVar.w, f2, f2, wwbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = wwbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > wwbVar.getWidth() / wwbVar.getHeight()) {
                int width = (int) ((wwbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - wwbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, wwbVar.getHeight());
            } else {
                int height = (int) ((wwbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (wwbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, wwbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, wwbVar.getWidth(), wwbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof nl7) && (i = (iArr = ((nl7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = wwbVar.c;
            RectF rectF = pl.P;
            rectF.set(f3, f3, wwbVar.getWidth() - f3, wwbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
