// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z3c extends b86 {
    public boolean I;
    public final /* synthetic */ w4c J;

    public z3c(w4c w4cVar) {
        this.J = w4cVar;
    }

    @Override // b86, jc9
    public final void a0(qi2 qi2Var, vc9 vc9Var) {
        boolean z = r11.a;
        try {
            super.a0(qi2Var, vc9Var);
        } catch (IndexOutOfBoundsException e) {
            ae4.g(e, true);
            gl.d3(new ixb(this, (byte) 3));
        }
    }

    @Override // b86
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // b86
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.O.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // b86, jc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, qi2 qi2Var, vc9 vc9Var) {
        int i2;
        i4c i4cVar;
        cj3 cj3Var;
        float f;
        int i3;
        View m;
        w4c w4cVar = this.J;
        i4c i4cVar2 = w4cVar.O;
        boolean z = false;
        if (i4cVar2.W1) {
            return 0;
        }
        boolean z2 = i4cVar2.getScrollState() == 1;
        int paddingTop = w4cVar.O.getPaddingTop();
        if (i < 0 && w4cVar.y > 0 && w4cVar.E == 2) {
            w4cVar.O.setOverScrollMode(0);
            int K0 = w4cVar.G.K0();
            if (K0 == 0 && (m = w4cVar.G.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= gl.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = w4cVar.G.m(K0);
                if (m2 != null) {
                    int h = pp1.h(K0, 1, gl.M(vja.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (h < Math.abs(i)) {
                        i2 = -h;
                    }
                }
            } else if (K0 == 0) {
                View m3 = w4cVar.G.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                w4cVar.O.setOverScrollMode(2);
                i2 = (int) nsb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            i4cVar = w4cVar.O;
            if (i4cVar.m3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                i4cVar.setViewsOffset(f);
                i2 = i3;
            }
            if (w4cVar.E != 0 || w4cVar.y <= 0) {
                return super.n0(i2, qi2Var, vc9Var);
            }
            int n0 = super.n0(i2, qi2Var, vc9Var);
            cj3 cj3Var2 = w4cVar.x;
            if (cj3Var2 != null) {
                cj3Var2.a = n0;
            }
            int K02 = w4cVar.G.K0();
            View m4 = K02 == 0 ? w4cVar.G.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < gl.M(4.0f)) {
                w4cVar.Z = 0L;
                w4cVar.a0 = false;
                w4cVar.E = (byte) 2;
                cj3 cj3Var3 = w4cVar.x;
                if (cj3Var3 != null) {
                    ValueAnimator valueAnimator = cj3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    tg3 tg3Var = cj3Var3.H;
                    if (tg3Var != null) {
                        tg3Var.removeCallbacks(cj3Var3.d0);
                    }
                    cj3Var3.x = 0.0f;
                    cj3Var3.y = false;
                    cj3Var3.e0 = false;
                    w4cVar.x.f(0.0f);
                    w4cVar.x.I = w4cVar.O;
                }
            } else {
                if (w4cVar.Z == 0) {
                    w4cVar.Z = System.currentTimeMillis();
                }
                if (w4cVar.E == 2 && (cj3Var = w4cVar.x) != null) {
                    cj3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - w4cVar.Z;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (w4cVar.a0 != z) {
                    w4cVar.a0 = z;
                    if (w4cVar.E == 2) {
                        try {
                            w4cVar.O.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        cj3 cj3Var4 = w4cVar.x;
                        if (cj3Var4 != null) {
                            cj3Var4.a(z);
                        }
                    }
                }
                if (w4cVar.E == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (w4cVar.O.m3 / gl.M(72.0f));
                    i4c i4cVar3 = w4cVar.O;
                    i4cVar3.setViewsOffset(i4cVar3.m3 - ((i * 0.2f) * M));
                }
                cj3 cj3Var5 = w4cVar.x;
                if (cj3Var5 != null) {
                    cj3Var5.f(top2);
                    w4cVar.x.I = w4cVar.O;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        i4cVar = w4cVar.O;
        if (i4cVar.m3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            i4cVar.setViewsOffset(f);
            i2 = i3;
        }
        if (w4cVar.E != 0) {
        }
        return super.n0(i2, qi2Var, vc9Var);
    }

    @Override // jc9
    public final void u0(RecyclerView recyclerView, vc9 vc9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, vc9Var, i);
            return;
        }
        d86 d86Var = new d86(recyclerView.getContext(), 0);
        d86Var.a = i;
        v0(d86Var);
    }
}
