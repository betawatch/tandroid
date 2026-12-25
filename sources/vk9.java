// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vk9 extends lo9 {
    public boolean a;
    public boolean b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final /* synthetic */ bl9 e;

    public vk9(bl9 bl9Var) {
        this.e = bl9Var;
    }

    public static ValueAnimator c(float f, float f2, my2 my2Var, Runnable runnable) {
        ValueAnimator duration = ValueAnimator.ofFloat(f, f2).setDuration((long) (Math.abs(f2 - f) * 150.0f));
        duration.addUpdateListener(new j69(my2Var, (byte) 13));
        duration.addListener(new k49((Object) runnable, (byte) 7));
        duration.start();
        return duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bl9 bl9Var = this.e;
        bk2 bk2Var = bl9Var.d0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final byte b = 1;
        boolean z = bk2Var.K0() != 0;
        if (z != this.a) {
            ValueAnimator valueAnimator = this.c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = bl9Var.r;
            float f2 = z ? 1.0f : 0.0f;
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            my2 my2Var = new my2(this) { // from class: tk9
                public final /* synthetic */ vk9 b;

                {
                    this.b = this;
                }

                @Override // my2
                public final void accept(Object obj) {
                    byte b2 = objArr3;
                    vk9 vk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            bl9 bl9Var2 = vk9Var.e;
                            Paint paint = bl9Var2.h;
                            float floatValue = f3.floatValue();
                            bl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bl9Var2.invalidate();
                            break;
                        default:
                            bl9 bl9Var3 = vk9Var.e;
                            Paint paint2 = bl9Var3.n;
                            float floatValue2 = f3.floatValue();
                            bl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bl9Var3.invalidate();
                            break;
                    }
                }
            };
            final Object[] objArr4 = objArr == true ? 1 : 0;
            this.c = c(f, f2, my2Var, new Runnable(this) { // from class: uk9
                public final /* synthetic */ vk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr4;
                    vk9 vk9Var = this.b;
                    switch (b2) {
                        case 0:
                            vk9Var.c = null;
                            break;
                        default:
                            vk9Var.d = null;
                            break;
                    }
                }
            });
            this.a = z;
        }
        boolean z2 = bk2Var.M0() != bl9Var.e0.b() - 1;
        if (z2 != this.b) {
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.d = c(bl9Var.s, z2 ? 1.0f : 0.0f, new my2(this) { // from class: tk9
                public final /* synthetic */ vk9 b;

                {
                    this.b = this;
                }

                @Override // my2
                public final void accept(Object obj) {
                    byte b2 = b;
                    vk9 vk9Var = this.b;
                    Float f3 = (Float) obj;
                    switch (b2) {
                        case 0:
                            bl9 bl9Var2 = vk9Var.e;
                            Paint paint = bl9Var2.h;
                            float floatValue = f3.floatValue();
                            bl9Var2.r = floatValue;
                            paint.setAlpha((int) (floatValue * 255.0f));
                            bl9Var2.invalidate();
                            break;
                        default:
                            bl9 bl9Var3 = vk9Var.e;
                            Paint paint2 = bl9Var3.n;
                            float floatValue2 = f3.floatValue();
                            bl9Var3.s = floatValue2;
                            paint2.setAlpha((int) (floatValue2 * 255.0f));
                            bl9Var3.invalidate();
                            break;
                    }
                }
            }, new Runnable(this) { // from class: uk9
                public final /* synthetic */ vk9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    vk9 vk9Var = this.b;
                    switch (b2) {
                        case 0:
                            vk9Var.c = null;
                            break;
                        default:
                            vk9Var.d = null;
                            break;
                    }
                }
            });
            this.b = z2;
        }
    }
}
