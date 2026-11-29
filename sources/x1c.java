// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x1c extends v66 {
    public boolean I;
    public final /* synthetic */ u2c J;

    public x1c(u2c u2cVar) {
        this.J = u2cVar;
    }

    @Override // v66, ia9
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (IndexOutOfBoundsException e) {
            fd4.g(e, true);
            hm.c3(new l0c(this, (byte) 2));
        }
    }

    @Override // v66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // v66
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // v66, ia9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int i2;
        g2c g2cVar;
        ej3 ej3Var;
        float f;
        int i3;
        View m;
        u2c u2cVar = this.J;
        g2c g2cVar2 = u2cVar.O;
        boolean z = false;
        if (g2cVar2.W1) {
            return 0;
        }
        boolean z2 = g2cVar2.getScrollState() == 1;
        int paddingTop = u2cVar.O.getPaddingTop();
        if (i < 0 && u2cVar.y > 0 && u2cVar.E == 2) {
            u2cVar.O.setOverScrollMode(0);
            int K0 = u2cVar.G.K0();
            if (K0 == 0 && (m = u2cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= hm.L(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = u2cVar.G.m(K0);
                if (m2 != null) {
                    int h = bq1.h(K0, 1, hm.L(rha.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = u2cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                u2cVar.O.setOverScrollMode(2);
                i2 = (int) yqb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            g2cVar = u2cVar.O;
            if (g2cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                g2cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (u2cVar.E != 0 || u2cVar.y <= 0) {
                return super.n0(i2, vi2Var, ua9Var);
            }
            int n0 = super.n0(i2, vi2Var, ua9Var);
            ej3 ej3Var2 = u2cVar.x;
            if (ej3Var2 != null) {
                ej3Var2.a = n0;
            }
            int K02 = u2cVar.G.K0();
            View m4 = K02 == 0 ? u2cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < hm.L(4.0f)) {
                u2cVar.Z = 0L;
                u2cVar.a0 = false;
                u2cVar.E = (byte) 2;
                ej3 ej3Var3 = u2cVar.x;
                if (ej3Var3 != null) {
                    ValueAnimator valueAnimator = ej3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xg3 xg3Var = ej3Var3.H;
                    if (xg3Var != null) {
                        xg3Var.removeCallbacks(ej3Var3.d0);
                    }
                    ej3Var3.x = 0.0f;
                    ej3Var3.y = false;
                    ej3Var3.e0 = false;
                    u2cVar.x.f(0.0f);
                    u2cVar.x.I = u2cVar.O;
                }
            } else {
                if (u2cVar.Z == 0) {
                    u2cVar.Z = System.currentTimeMillis();
                }
                if (u2cVar.E == 2 && (ej3Var = u2cVar.x) != null) {
                    ej3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - u2cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (u2cVar.a0 != z) {
                    u2cVar.a0 = z;
                    if (u2cVar.E == 2) {
                        try {
                            u2cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ej3 ej3Var4 = u2cVar.x;
                        if (ej3Var4 != null) {
                            ej3Var4.a(z);
                        }
                    }
                }
                if (u2cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float L = 1.0f - (u2cVar.O.m3 / hm.L(72.0f));
                    g2c g2cVar3 = u2cVar.O;
                    g2cVar3.setViewsOffset(g2cVar3.m3 - ((i * 0.2f) * L));
                }
                ej3 ej3Var5 = u2cVar.x;
                if (ej3Var5 != null) {
                    ej3Var5.f(top2);
                    u2cVar.x.I = u2cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        g2cVar = u2cVar.O;
        if (g2cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            g2cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (u2cVar.E != 0) {
        }
        return super.n0(i2, vi2Var, ua9Var);
    }

    @Override // ia9
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, ua9Var, i);
            return;
        }
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }
}
