// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x5f extends h66 {
    public boolean I;
    public final /* synthetic */ n6f J;

    public x5f(n6f n6fVar) {
        this.J = n6fVar;
    }

    @Override // h66, k89
    public final void a0(bh2 bh2Var, w89 w89Var) {
        boolean z = i21.a;
        try {
            super.a0(bh2Var, w89Var);
        } catch (IndexOutOfBoundsException e) {
            xc4.g(e, true);
            pm.h3(new x7b(this, (byte) 26));
        }
    }

    @Override // h66
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // h66
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // h66, k89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
        int i2;
        e6f e6fVar;
        mi3 mi3Var;
        float f;
        int i3;
        View m;
        n6f n6fVar = this.J;
        e6f e6fVar2 = n6fVar.R;
        boolean z = false;
        if (e6fVar2.Z1) {
            return 0;
        }
        boolean z2 = e6fVar2.getScrollState() == 1;
        int paddingTop = n6fVar.R.getPaddingTop();
        if (i < 0 && n6fVar.y > 0 && n6fVar.H == 2) {
            n6fVar.R.setOverScrollMode(0);
            int K0 = n6fVar.J.K0();
            if (K0 == 0 && (m = n6fVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= pm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = n6fVar.J.m(K0);
                if (m2 != null) {
                    int i4 = op1.i(K0, 1, pm.M(yda.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = n6fVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                n6fVar.R.setOverScrollMode(2);
                i2 = (int) dja.A(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            e6fVar = n6fVar.R;
            if (e6fVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                e6fVar.setViewsOffset(f);
                i2 = i3;
            }
            if (n6fVar.H != 0 || n6fVar.y <= 0) {
                return super.n0(i2, bh2Var, w89Var);
            }
            int n0 = super.n0(i2, bh2Var, w89Var);
            mi3 mi3Var2 = n6fVar.x;
            if (mi3Var2 != null) {
                mi3Var2.a = n0;
            }
            int K02 = n6fVar.J.K0();
            View m4 = K02 == 0 ? n6fVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < pm.M(4.0f)) {
                n6fVar.c0 = 0L;
                n6fVar.d0 = false;
                n6fVar.H = (byte) 2;
                mi3 mi3Var3 = n6fVar.x;
                if (mi3Var3 != null) {
                    ValueAnimator valueAnimator = mi3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    fg3 fg3Var = mi3Var3.H;
                    if (fg3Var != null) {
                        fg3Var.removeCallbacks(mi3Var3.d0);
                    }
                    mi3Var3.x = 0.0f;
                    mi3Var3.y = false;
                    mi3Var3.e0 = false;
                    n6fVar.x.f(0.0f);
                    n6fVar.x.I = n6fVar.R;
                }
            } else {
                if (n6fVar.c0 == 0) {
                    n6fVar.c0 = System.currentTimeMillis();
                }
                if (n6fVar.H == 2 && (mi3Var = n6fVar.x) != null) {
                    mi3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - n6fVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (n6fVar.d0 != z) {
                    n6fVar.d0 = z;
                    if (n6fVar.H == 2) {
                        try {
                            n6fVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        mi3 mi3Var4 = n6fVar.x;
                        if (mi3Var4 != null) {
                            mi3Var4.a(z);
                        }
                    }
                }
                if (n6fVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (n6fVar.R.p3 / pm.M(72.0f));
                    e6f e6fVar3 = n6fVar.R;
                    e6fVar3.setViewsOffset(e6fVar3.p3 - ((i * 0.2f) * M));
                }
                mi3 mi3Var5 = n6fVar.x;
                if (mi3Var5 != null) {
                    mi3Var5.f(top2);
                    n6fVar.x.I = n6fVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        e6fVar = n6fVar.R;
        if (e6fVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            e6fVar.setViewsOffset(f);
            i2 = i3;
        }
        if (n6fVar.H != 0) {
        }
        return super.n0(i2, bh2Var, w89Var);
    }

    @Override // k89
    public final void u0(RecyclerView recyclerView, w89 w89Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, w89Var, i);
            return;
        }
        j66 j66Var = new j66(recyclerView.getContext(), 0);
        j66Var.a = i;
        v0(j66Var);
    }
}
