// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w89 extends hc9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ c99 e;

    public w89(c99 c99Var) {
        this.e = c99Var;
    }

    public static ValueAnimator c(float f, float f2, au2 au2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new gv8(au2Var, (byte) 13));
        duration.addListener(new bt8((Object) runnable, (byte) 8));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        c99 c99Var = this.e;
        wf2 wf2Var = c99Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = wf2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = c99Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            au2 au2Var = new au2(this) { // from class: u89
                public final /* synthetic */ w89 b;

                {
                    this.b = this;
                }

                @Override // au2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    w89 w89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            c99 c99Var2 = w89Var.e;
                            Paint paint = c99Var2.h;
                            float floatValue = f3.floatValue();
                            c99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            c99Var2.invalidate();
                            break;
                        default:
                            c99 c99Var3 = w89Var.e;
                            Paint paint2 = c99Var3.n;
                            float floatValue2 = f3.floatValue();
                            c99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            c99Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, au2Var, new Runnable(this) { // from class: v89
                public final /* synthetic */ w89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    w89 w89Var = this.b;
                    switch (b2) {
                        case 0:
                            w89Var.c = null;
                            break;
                        default:
                            w89Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = wf2Var.M0() != c99Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(c99Var.s, z2 ? 1.0f : 0.0f, new au2(this) { // from class: u89
                public final /* synthetic */ w89 b;

                {
                    this.b = this;
                }

                @Override // au2
                public final void accept(Object obj) {
                    byte b2 = b;
                    w89 w89Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            c99 c99Var2 = w89Var.e;
                            Paint paint = c99Var2.h;
                            float floatValue = f3.floatValue();
                            c99Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            c99Var2.invalidate();
                            break;
                        default:
                            c99 c99Var3 = w89Var.e;
                            Paint paint2 = c99Var3.n;
                            float floatValue2 = f3.floatValue();
                            c99Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            c99Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: v89
                public final /* synthetic */ w89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    w89 w89Var = this.b;
                    switch (b2) {
                        case 0:
                            w89Var.c = null;
                            break;
                        default:
                            w89Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
