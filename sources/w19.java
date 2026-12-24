// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w19 implements h5d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ w19(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // h5d
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                z19 z19Var = (z19) callback;
                ArrayList arrayList = z19Var.m1;
                if (((w29) arrayList.get(i)).a == 0) {
                    z19Var.G1.setTitle(xo6.M0(2131751272, null));
                    z19Var.G1.requestLayout();
                } else if (((w29) arrayList.get(i)).a == 14) {
                    z19Var.G1.setTitle(xo6.M0(2131743251, null));
                    z19Var.G1.requestLayout();
                } else if (((w29) arrayList.get(i)).a == 40) {
                    z19Var.G1.setTitle(xo6.M0(2131750760, null));
                    z19Var.G1.requestLayout();
                } else if (((w29) arrayList.get(i)).a == 28) {
                    z19Var.G1.setTitle(xo6.M0(2131743698, null));
                    z19Var.G1.requestLayout();
                }
                d();
                break;
            default:
                lwb lwbVar = (lwb) this.b;
                bwb bwbVar = (bwb) callback;
                jn8 currentPeerView = bwbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((cwb) bwbVar.F0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    bwbVar.F();
                    hwb hwbVar = lwbVar.x0;
                    if (hwbVar != null) {
                        if (i >= 3) {
                            if (i > bwbVar.D0.b() - 4) {
                                lwbVar.x0.h(true);
                                break;
                            }
                        } else {
                            hwbVar.h(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                uz0 uz0Var = (uz0) this.b;
                uz0Var.b = f;
                uz0Var.c = i;
                uz0Var.invalidate();
                z19 z19Var = (z19) callback;
                z19Var.z1 = i;
                z19Var.A1 = i2 > 0 ? i + 1 : i - 1;
                z19Var.B1 = f;
                d();
                break;
            default:
                bwb bwbVar = (bwb) callback;
                bwbVar.M0 = i;
                bwbVar.N0 = i2 > 0 ? i + 1 : i - 1;
                bwbVar.O0 = f;
                long j = hwc.h(bwbVar.C0).n;
                int i3 = bwbVar.M0;
                if (i3 >= 0 && (bwbVar.B0 != null ? bwbVar.A0 == j : !(i3 >= bwbVar.E0.size() || ((Long) bwbVar.E0.get(bwbVar.M0)).longValue() != j))) {
                    ((cwb) bwbVar.F0).d(1.0f - bwbVar.O0);
                    break;
                } else {
                    int i4 = bwbVar.N0;
                    if (i4 >= 0 && (bwbVar.B0 != null ? bwbVar.A0 == j : !(i4 >= bwbVar.E0.size() || ((Long) bwbVar.E0.get(bwbVar.N0)).longValue() != j))) {
                        ((cwb) bwbVar.F0).d(bwbVar.O0);
                        break;
                    } else {
                        ((cwb) bwbVar.F0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // h5d
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                bwb bwbVar = (bwb) this.c;
                ((cwb) bwbVar.F0).d.U();
                Runnable runnable = bwbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    bwbVar.K0 = null;
                }
                bwbVar.J0 = i;
                lwb lwbVar = bwbVar.V0;
                if (lwbVar.r0.J0 == 1) {
                    cn.r(lwbVar.e1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        z19 z19Var = (z19) this.c;
        v19 v19Var = z19Var.q1;
        ArrayList arrayList = z19Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= v19Var.getChildCount()) {
                break;
            }
            y19 y19Var = (y19) v19Var.getChildAt(i);
            if (!z19Var.u1 || !(y19Var.f instanceof m19)) {
                int i2 = y19Var.a;
                nb8 nb8Var = y19Var.e;
                if (i2 == z19Var.z1) {
                    f = (-y19Var.getMeasuredWidth()) * z19Var.B1;
                    nb8Var.setOffset(f);
                } else if (i2 == z19Var.A1) {
                    f = ((-y19Var.getMeasuredWidth()) * z19Var.B1) + y19Var.getMeasuredWidth();
                    nb8Var.setOffset(f);
                } else {
                    nb8Var.setOffset(y19Var.getMeasuredWidth());
                }
            }
            if (y19Var.f instanceof m19) {
                y19Var.setTranslationX(-f);
                y19Var.b.setTranslationX(f);
                y19Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = z19Var.z1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((w29) arrayList.get(z19Var.z1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = z19Var.A1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((w29) arrayList.get(z19Var.A1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                z19Var.o1 = 1.0f;
                float f2 = z19Var.B1;
                f = f2 == 0.0f ? 1.0f : f2;
                z19Var.n1 = f;
                z19Var.p1 = true;
            } else {
                f = 1.0f - z19Var.B1;
                z19Var.n1 = f;
                z19Var.o1 = f;
                z19Var.p1 = true;
            }
        } else if (z2) {
            f = z19Var.B1;
            z19Var.n1 = f;
            z19Var.o1 = f;
            z19Var.p1 = false;
        } else {
            z19Var.n1 = 0.0f;
            z19Var.o1 = 0.0f;
            z19Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != z19Var.D1) {
            z19Var.D1 = i5;
            z19Var.r1.invalidate();
            cn.g3(new aq8(this, (byte) 21));
        }
    }

    private final void e(int i) {
    }
}
