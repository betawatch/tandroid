// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vl9 extends lp9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ bm9 e;

    public vl9(bm9 bm9Var) {
        this.e = bm9Var;
    }

    public static ValueAnimator c(float f, float f2, oy2 oy2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new f99(oy2Var, (byte) 12));
        duration.addListener(new j59((Object) runnable, (byte) 7));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bm9 bm9Var = this.e;
        dk2 dk2Var = bm9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = dk2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = bm9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            oy2 oy2Var = new oy2(this) { // from class: tl9
                public final /* synthetic */ vl9 b;

                {
                    this.b = this;
                }

                @Override // oy2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    vl9 vl9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            bm9 bm9Var2 = vl9Var.e;
                            Paint paint = bm9Var2.h;
                            float floatValue = f3.floatValue();
                            bm9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bm9Var2.invalidate();
                            break;
                        default:
                            bm9 bm9Var3 = vl9Var.e;
                            Paint paint2 = bm9Var3.n;
                            float floatValue2 = f3.floatValue();
                            bm9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bm9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, oy2Var, new Runnable(this) { // from class: ul9
                public final /* synthetic */ vl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    vl9 vl9Var = this.b;
                    switch (b2) {
                        case 0:
                            vl9Var.c = null;
                            break;
                        default:
                            vl9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = dk2Var.M0() != bm9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(bm9Var.s, z2 ? 1.0f : 0.0f, new oy2(this) { // from class: tl9
                public final /* synthetic */ vl9 b;

                {
                    this.b = this;
                }

                @Override // oy2
                public final void accept(Object obj) {
                    byte b2 = b;
                    vl9 vl9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            bm9 bm9Var2 = vl9Var.e;
                            Paint paint = bm9Var2.h;
                            float floatValue = f3.floatValue();
                            bm9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bm9Var2.invalidate();
                            break;
                        default:
                            bm9 bm9Var3 = vl9Var.e;
                            Paint paint2 = bm9Var3.n;
                            float floatValue2 = f3.floatValue();
                            bm9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bm9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: ul9
                public final /* synthetic */ vl9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    vl9 vl9Var = this.b;
                    switch (b2) {
                        case 0:
                            vl9Var.c = null;
                            break;
                        default:
                            vl9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
