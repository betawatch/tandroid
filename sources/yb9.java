// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yb9 extends pf9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ ec9 e;

    public yb9(ec9 ec9Var) {
        this.e = ec9Var;
    }

    public static ValueAnimator c(float f, float f2, tv2 tv2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new e39(tv2Var, (byte) 9));
        duration.addListener(new w29((Object) runnable, (byte) 4));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ec9 ec9Var = this.e;
        mh2 mh2Var = ec9Var.a0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = mh2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = ec9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            tv2 tv2Var = new tv2(this) { // from class: wb9
                public final /* synthetic */ yb9 b;

                {
                    this.b = this;
                }

                @Override // tv2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    yb9 yb9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ec9 ec9Var2 = yb9Var.e;
                            Paint paint = ec9Var2.h;
                            float floatValue = f3.floatValue();
                            ec9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ec9Var2.invalidate();
                            break;
                        default:
                            ec9 ec9Var3 = yb9Var.e;
                            Paint paint2 = ec9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ec9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ec9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, tv2Var, new Runnable(this) { // from class: xb9
                public final /* synthetic */ yb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    yb9 yb9Var = this.b;
                    switch (b2) {
                        case 0:
                            yb9Var.c = null;
                            break;
                        default:
                            yb9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = mh2Var.M0() != ec9Var.b0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(ec9Var.s, z2 ? 1.0f : 0.0f, new tv2(this) { // from class: wb9
                public final /* synthetic */ yb9 b;

                {
                    this.b = this;
                }

                @Override // tv2
                public final void accept(Object obj) {
                    byte b2 = b;
                    yb9 yb9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            ec9 ec9Var2 = yb9Var.e;
                            Paint paint = ec9Var2.h;
                            float floatValue = f3.floatValue();
                            ec9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            ec9Var2.invalidate();
                            break;
                        default:
                            ec9 ec9Var3 = yb9Var.e;
                            Paint paint2 = ec9Var3.n;
                            float floatValue2 = f3.floatValue();
                            ec9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            ec9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: xb9
                public final /* synthetic */ yb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    yb9 yb9Var = this.b;
                    switch (b2) {
                        case 0:
                            yb9Var.c = null;
                            break;
                        default:
                            yb9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
