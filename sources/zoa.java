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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zoa extends View implements d94 {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zoa(Context context, trb trbVar) {
        super(context);
        this.h = trbVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new mob(xd6.M0(2131744685, null), 14.16f, hl.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = hl.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float S1 = hl.S1(0.6f, 1.0f, f3);
        canvas.scale(S1, S1, f, f2);
        jl9.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        invalidate();
    }

    @Override // d94
    public final void X(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public final void b(boolean z, boolean z2) {
        fm0 fm0Var = (fm0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                fm0Var.a(true, false);
            }
        } else if (drawable instanceof gd0) {
            ((gd0) drawable).c(z2, z ? 1.0f : 0.0f);
        } else {
            fm0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        e94 e94Var = (e94) this.f;
        e94Var.b();
        e94Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((cpa) this.h).M) {
                ((fm0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        cpa cpaVar = (cpa) this.h;
        setBackground(xrb.f0(cpaVar.o0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof gd0) {
            ((gd0) drawable).a(cpaVar.m0);
            ((gd0) ((Drawable) this.b)).b(cpaVar.n0);
        } else if (drawable instanceof n47) {
            ((n47) drawable).j = cpaVar.m0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(cpaVar.m0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(cpaVar.n0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(hl.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - hl.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                Object obj = this.f;
                mob mobVar = (mob) obj;
                float M = mobVar.c + hl.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(xrb.v0(xrb.d7, (trb) this.h));
                canvas.drawRect(hl.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - hl.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(hl.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - hl.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = hl.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((mob) obj).c((getWidth() - mobVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f = ((fm0) this.e).e;
                float f2 = ((e94) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable == null || f2 >= 0.5f) {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 == null || f >= 1.0f) {
                        canvas2 = canvas;
                    } else {
                        float f3 = (f2 - 0.5f) * 2.0f;
                        canvas2 = canvas;
                        a(canvas2, drawable2, width, height, Math.min(1.0f, f3 + (drawable == null ? 1.0f : 0.0f)) * (1.0f - f), (-90.0f) * f);
                    }
                } else {
                    float B = irb.B(f2, 2.0f, 1.0f, 1.0f - f);
                    canvas2 = canvas;
                    a(canvas2, drawable, width, height, B, 0.0f);
                }
                if (f > 0.0f) {
                    a(canvas2, (Drawable) this.d, width, height, f, (1.0f - f) * 90.0f);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((cpa) this.h).invalidate();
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
                ((cpa) this.h).invalidate();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zoa(cpa cpaVar, Context context) {
        super(context);
        this.h = cpaVar;
        v43 v43Var = v43.h;
        this.e = new fm0(0, this, v43Var, 380L, false);
        this.f = new e94(1, this, v43Var, 380L, 1.0f);
        this.d = context.getDrawable(R.drawable.ic_ab_close).mutate();
        d();
    }
}
