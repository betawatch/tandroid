// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z12 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(o22 o22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = o22Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = o22Var;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
    
        if (r7.v2 == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    @Override // so
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, float f) {
        int i;
        g22 g22Var;
        d82 d82Var;
        float f2;
        byte b = this.b;
        o22 o22Var = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                o22Var.X1 = f;
                g22 g22Var2 = o22Var.w2;
                if (g22Var2 != null) {
                    if ((g22Var2 instanceof f72) || (o22Var.v2 instanceof f72)) {
                        int max = Math.max(g22Var2.getWidth(), o22Var.v2.getWidth());
                        boolean z = o22Var.w2 instanceof f72;
                        g22 g22Var3 = o22Var.v2;
                        if (z) {
                            g22Var3.setTranslationX((-max) * f);
                            o22Var.w2.setTranslationX((1.0f - f) * max);
                        } else {
                            g22Var3.setTranslationX(max * f);
                            o22Var.w2.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        g22Var2.setAlpha(f);
                        o22Var.w2.v(f);
                        g22 g22Var4 = o22Var.w2;
                        d82 d82Var2 = o22Var.g2;
                        if (g22Var4 != d82Var2) {
                            if (o22Var.v2 == d82Var2) {
                                i = 0;
                            }
                            g22Var = o22Var.w2;
                            d82Var = o22Var.h2;
                            if (g22Var == d82Var) {
                                break;
                            } else {
                                i2 = 1;
                            }
                            o22Var.L1(i2);
                            o22Var.w2.setTranslationY(hm.L(78.0f) * f);
                            o22Var.v2.v(1.0f - Math.min(1.0f, f / 0.7f));
                            o22Var.v2.m(o22Var.i4);
                        } else {
                            i = 1;
                        }
                        o22Var.L1(i);
                        g22Var = o22Var.w2;
                        d82Var = o22Var.h2;
                        if (g22Var == d82Var) {
                        }
                        o22Var.L1(i2);
                        o22Var.w2.setTranslationY(hm.L(78.0f) * f);
                        o22Var.v2.v(1.0f - Math.min(1.0f, f / 0.7f));
                        o22Var.v2.m(o22Var.i4);
                    }
                    if (o22Var.q3 != null) {
                        o22Var.L1(1);
                    }
                    o22Var.b.invalidate();
                    break;
                }
                break;
            default:
                n12 n12Var = o22Var.v3;
                int childCount = n12Var.getChildCount();
                while (i2 < childCount) {
                    float f3 = (3 - i2) * 32.0f;
                    View childAt = n12Var.getChildAt(i2);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = r53.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(r53.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (r53.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof j22) {
                        ((j22) childAt).a.setAttachScale(f2);
                    }
                    i2++;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(this.c.X1);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
