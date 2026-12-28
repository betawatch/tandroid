// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yte extends tb6 {
    public boolean I;
    public final /* synthetic */ uue J;

    public yte(uue uueVar) {
        this.J = uueVar;
    }

    @Override // tb6, vf9
    public final void a0(ij2 ij2Var, hg9 hg9Var) {
        boolean z = y21.a;
        try {
            super.a0(ij2Var, hg9Var);
        } catch (IndexOutOfBoundsException e) {
            tg4.g(e, true);
            nm.h3(new ghb(this, (byte) 28));
        }
    }

    @Override // tb6
    public final void a1(View view, View view2, int i, int i2) {
        this.I = true;
        super.a1(view, view2, i, i2);
        this.I = false;
    }

    @Override // tb6
    public final void g1(int i, int i2) {
        if (this.I) {
            i2 -= this.J.R.getPaddingTop();
        }
        super.g1(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    @Override // tb6, vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        int i2;
        hue hueVar;
        fl3 fl3Var;
        float f;
        int i3;
        View m;
        uue uueVar = this.J;
        hue hueVar2 = uueVar.R;
        boolean z = false;
        if (hueVar2.Z1) {
            return 0;
        }
        boolean z2 = hueVar2.getScrollState() == 1;
        int paddingTop = uueVar.R.getPaddingTop();
        if (i < 0 && uueVar.y > 0 && uueVar.H == 2) {
            uueVar.R.setOverScrollMode(0);
            int K0 = uueVar.J.K0();
            if (K0 == 0 && (m = uueVar.J.m(K0)) != null) {
                m.setTranslationX(0.0f);
                if (m.getBottom() - paddingTop <= nm.M(1.0f)) {
                    K0 = 1;
                }
            }
            if (!z2) {
                View m2 = uueVar.J.m(K0);
                if (m2 != null) {
                    int i4 = mq1.i(K0, 1, nm.M(fna.l1 ? 78.0f : 72.0f) + 1, -(m2.getTop() - paddingTop));
                    if (i4 < Math.abs(i)) {
                        i2 = -i4;
                    }
                }
            } else if (K0 == 0) {
                View m3 = uueVar.J.m(K0);
                float top = ((m3.getTop() - paddingTop) / m3.getMeasuredHeight()) + 1.0f;
                if (top > 1.0f) {
                    top = 1.0f;
                }
                uueVar.R.setOverScrollMode(2);
                i2 = (int) emb.B(top, 0.25f, 0.45f, i);
                if (i2 > -1) {
                    i2 = -1;
                }
            }
            hueVar = uueVar.R;
            if (hueVar.p3 != 0.0f && i > 0 && z2) {
                f = ((int) r14) - i;
                if (f >= 0.0f) {
                    i3 = (int) f;
                    f = 0.0f;
                } else {
                    i3 = 0;
                }
                hueVar.setViewsOffset(f);
                i2 = i3;
            }
            if (uueVar.H != 0 || uueVar.y <= 0) {
                return super.n0(i2, ij2Var, hg9Var);
            }
            int n0 = super.n0(i2, ij2Var, hg9Var);
            fl3 fl3Var2 = uueVar.x;
            if (fl3Var2 != null) {
                fl3Var2.a = n0;
            }
            int K02 = uueVar.J.K0();
            View m4 = K02 == 0 ? uueVar.J.m(K02) : null;
            if (m4 != null) {
                m4.setTranslationX(0.0f);
            }
            if (K02 != 0 || m4 == null || m4.getBottom() - paddingTop < nm.M(4.0f)) {
                uueVar.c0 = 0L;
                uueVar.d0 = false;
                uueVar.H = (byte) 2;
                fl3 fl3Var3 = uueVar.x;
                if (fl3Var3 != null) {
                    ValueAnimator valueAnimator = fl3Var3.z;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    xi3 xi3Var = fl3Var3.H;
                    if (xi3Var != null) {
                        xi3Var.removeCallbacks(fl3Var3.d0);
                    }
                    fl3Var3.x = 0.0f;
                    fl3Var3.y = false;
                    fl3Var3.e0 = false;
                    uueVar.x.f(0.0f);
                    uueVar.x.I = uueVar.R;
                }
            } else {
                if (uueVar.c0 == 0) {
                    uueVar.c0 = System.currentTimeMillis();
                }
                if (uueVar.H == 2 && (fl3Var = uueVar.x) != null) {
                    fl3Var.g();
                }
                float top2 = ((m4.getTop() - paddingTop) / m4.getMeasuredHeight()) + 1.0f;
                if (top2 > 1.0f) {
                    top2 = 1.0f;
                }
                long currentTimeMillis = System.currentTimeMillis() - uueVar.c0;
                if (top2 > 0.85f && currentTimeMillis > 220) {
                    z = true;
                }
                if (uueVar.d0 != z) {
                    uueVar.d0 = z;
                    if (uueVar.H == 2) {
                        try {
                            uueVar.R.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        fl3 fl3Var4 = uueVar.x;
                        if (fl3Var4 != null) {
                            fl3Var4.a(z);
                        }
                    }
                }
                if (uueVar.H == 2 && i2 - n0 != 0 && i < 0 && z2) {
                    float M = 1.0f - (uueVar.R.p3 / nm.M(72.0f));
                    hue hueVar3 = uueVar.R;
                    hueVar3.setViewsOffset(hueVar3.p3 - ((i * 0.2f) * M));
                }
                fl3 fl3Var5 = uueVar.x;
                if (fl3Var5 != null) {
                    fl3Var5.f(top2);
                    uueVar.x.I = uueVar.R;
                }
            }
            if (m4 != null) {
                m4.invalidate();
            }
            return n0;
        }
        i2 = i;
        hueVar = uueVar.R;
        if (hueVar.p3 != 0.0f) {
            f = ((int) r14) - i;
            if (f >= 0.0f) {
            }
            hueVar.setViewsOffset(f);
            i2 = i3;
        }
        if (uueVar.H != 0) {
        }
        return super.n0(i2, ij2Var, hg9Var);
    }

    @Override // vf9
    public final void u0(RecyclerView recyclerView, hg9 hg9Var, int i) {
        if (this.J.y > 0 && i == 1) {
            super.u0(recyclerView, hg9Var, i);
            return;
        }
        vb6 vb6Var = new vb6(recyclerView.getContext(), 0);
        vb6Var.a = i;
        v0(vb6Var);
    }
}
