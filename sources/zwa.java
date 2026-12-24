// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zwa extends View implements nb4 {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwa(Context context, k0c k0cVar) {
        super(context);
        this.h = k0cVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new dxb(wi6.M0(2131744517, null), 14.16f, bm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = bm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = bm.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        nu9.n(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void b(boolean z, boolean z2) {
        mn0 mn0Var = (mn0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                mn0Var.a(true, false);
            }
        } else if (drawable instanceof pe0) {
            ((pe0) drawable).c(z2, z ? 1.0f : 0.0f);
        } else {
            mn0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        ob4 ob4Var = (ob4) this.f;
        ob4Var.b();
        ob4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((dxa) this.h).O) {
                ((mn0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        dxa dxaVar = (dxa) this.h;
        setBackground(p0c.d0(dxaVar.t0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof pe0) {
            ((pe0) drawable).a(dxaVar.r0);
            ((pe0) ((Drawable) this.b)).b(dxaVar.s0);
        } else if (drawable instanceof r97) {
            ((r97) drawable).j = dxaVar.r0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(dxaVar.r0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(dxaVar.s0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(bm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - bm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                dxb dxbVar = (dxb) this.f;
                float M = dxbVar.c + bm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(p0c.u0(p0c.X6, (k0c) this.h));
                canvas.drawRect(bm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - bm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(bm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - bm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = bm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((dxb) this.f).c((getWidth() - dxbVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int c;
        int[] iArr;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f2 = ((mn0) this.e).e;
                float f3 = ((ob4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable == null || f3 >= 0.5f) {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 == null || f2 >= 1.0f) {
                        f = width;
                    } else {
                        f = width;
                        a(canvas, drawable2, f, height, Math.min(1.0f, ((f3 - 0.5f) * 2.0f) + (drawable == null ? 1.0f : 0.0f)) * (1.0f - f2), f2 * (-90.0f));
                    }
                } else {
                    f = width;
                    a(canvas, drawable, f, height, m0c.B(f3, 2.0f, 1.0f, 1.0f - f2), 0.0f);
                }
                if (f2 > 0.0f) {
                    a(canvas, (Drawable) obj, f, height, f2, (1.0f - f2) * 90.0f);
                    break;
                }
                break;
            case 1:
            default:
                super.onDraw(canvas);
                break;
            case 2:
                Paint paint = (Paint) this.c;
                RectF rectF = (RectF) obj;
                Drawable drawable3 = (Drawable) this.b;
                f5d f5dVar = (f5d) this.h;
                if (((dxb) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    y4d y4dVar = f5dVar.E;
                    u4d u4dVar = y4dVar.b;
                    float[] fArr = (float[]) y4dVar.h.b;
                    if (u4dVar != null) {
                        int[][] iArr2 = u4dVar.H;
                        int[] iArr3 = iArr2[0];
                        c = iArr3 == null ? u4d.o0[3] : (fArr == null || (iArr = iArr2[1]) == null) ? iArr3[3] : fp2.f(u4d.c(fArr[8]), iArr3[3], iArr[3]);
                    } else {
                        c = m6d.c(-16745754, fArr);
                    }
                    paint.setColor(fp2.p(fp2.f(0.28235292f, c, m6d.c(-16767562, f5dVar.c0)), xw7.t3));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = bm.M(12.0f);
                    float M2 = bm.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = bm.M(4.0f) + M + M2;
                    ((dxb) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((dxb) this.f) != null) {
                        float M4 = ((dxb) this.e).c + bm.M(4.0f) + M3;
                        dxb dxbVar = (dxb) this.f;
                        float[] fArr2 = f5dVar.c0;
                        dxbVar.c(M4, height2, 1.0f, fp2.f(0.3f, fArr2 != null ? fp2.f(fArr2[8], m6d.q(-7868417, 0, fArr2), m6d.q(-7868417, 3, fArr2)) : -7868417, -1), canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 2:
                float M = bm.M(23.0f);
                dxb dxbVar = (dxb) this.e;
                float M2 = M + (dxbVar == null ? 0.0f : dxbVar.c) + bm.M(8.0f);
                if (((dxb) this.f) != null) {
                    M2 += bm.M(4.0f) + ((dxb) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), bm.M(18.0f));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((dxa) this.h).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                ((dxa) this.h).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                return drawable == ((Drawable) this.b) || drawable == ((Drawable) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwa(f5d f5dVar, Context context) {
        super(context);
        this.h = f5dVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = o40.e(context, R.drawable.filled_gram_earnings);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwa(dxa dxaVar, Context context) {
        super(context);
        this.h = dxaVar;
        a73 a73Var = a73.h;
        this.e = new mn0(0, this, a73Var, 380L, false);
        this.f = new ob4(1, this, a73Var, 380L, 1.0f);
        this.d = context.getDrawable(R.drawable.ic_ab_close).mutate();
        d();
    }
}
