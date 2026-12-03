// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zp8 implements doc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ zp8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // doc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                cq8 cq8Var = (cq8) callback;
                ArrayList arrayList = cq8Var.j1;
                if (((yq8) arrayList.get(i)).a == 0) {
                    cq8Var.D1.setTitle(of6.M0(2131751306, null));
                    cq8Var.D1.requestLayout();
                } else if (((yq8) arrayList.get(i)).a == 14) {
                    cq8Var.D1.setTitle(of6.M0(2131743446, null));
                    cq8Var.D1.requestLayout();
                } else if (((yq8) arrayList.get(i)).a == 40) {
                    cq8Var.D1.setTitle(of6.M0(2131750794, null));
                    cq8Var.D1.requestLayout();
                } else if (((yq8) arrayList.get(i)).a == 28) {
                    cq8Var.D1.setTitle(of6.M0(2131743891, null));
                    cq8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                gib gibVar = (gib) this.b;
                whb whbVar = (whb) callback;
                nb8 currentPeerView = whbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((xhb) whbVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    whbVar.F();
                    cib cibVar = gibVar.u0;
                    if (cibVar != null) {
                        if (i >= 3) {
                            if (i > whbVar.A0.b() - 4) {
                                gibVar.u0.j(true);
                                break;
                            }
                        } else {
                            cibVar.j(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // doc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                wx0 wx0Var = (wx0) this.b;
                wx0Var.b = f;
                wx0Var.c = i;
                wx0Var.invalidate();
                cq8 cq8Var = (cq8) callback;
                cq8Var.w1 = i;
                cq8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                cq8Var.y1 = f;
                d();
                break;
            default:
                whb whbVar = (whb) callback;
                whbVar.J0 = i;
                whbVar.K0 = i2 > 0 ? i + 1 : i - 1;
                whbVar.L0 = f;
                long j = xgc.h(whbVar.z0).n;
                int i3 = whbVar.J0;
                if (i3 >= 0 && (whbVar.y0 != null ? whbVar.x0 == j : !(i3 >= whbVar.B0.size() || ((Long) whbVar.B0.get(whbVar.J0)).longValue() != j))) {
                    ((xhb) whbVar.C0).d(1.0f - whbVar.L0);
                    break;
                } else {
                    int i4 = whbVar.K0;
                    if (i4 >= 0 && (whbVar.y0 != null ? whbVar.x0 == j : !(i4 >= whbVar.B0.size() || ((Long) whbVar.B0.get(whbVar.K0)).longValue() != j))) {
                        ((xhb) whbVar.C0).d(whbVar.L0);
                        break;
                    } else {
                        ((xhb) whbVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // doc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                whb whbVar = (whb) this.c;
                ((xhb) whbVar.C0).d.U();
                Runnable runnable = whbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    whbVar.H0 = null;
                }
                whbVar.G0 = i;
                gib gibVar = whbVar.S0;
                if (gibVar.o0.G0 == 1) {
                    ol.r(gibVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        cq8 cq8Var = (cq8) this.c;
        yp8 yp8Var = cq8Var.n1;
        ArrayList arrayList = cq8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= yp8Var.getChildCount()) {
                break;
            }
            bq8 bq8Var = (bq8) yp8Var.getChildAt(i);
            if (!cq8Var.r1 || !(bq8Var.f instanceof qp8)) {
                int i2 = bq8Var.a;
                tz7 tz7Var = bq8Var.e;
                if (i2 == cq8Var.w1) {
                    f = (-bq8Var.getMeasuredWidth()) * cq8Var.y1;
                    tz7Var.setOffset(f);
                } else if (i2 == cq8Var.x1) {
                    f = ((-bq8Var.getMeasuredWidth()) * cq8Var.y1) + bq8Var.getMeasuredWidth();
                    tz7Var.setOffset(f);
                } else {
                    tz7Var.setOffset(bq8Var.getMeasuredWidth());
                }
            }
            if (bq8Var.f instanceof qp8) {
                bq8Var.setTranslationX(-f);
                bq8Var.b.setTranslationX(f);
                bq8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = cq8Var.w1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((yq8) arrayList.get(cq8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = cq8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((yq8) arrayList.get(cq8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                cq8Var.l1 = 1.0f;
                float f2 = cq8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                cq8Var.k1 = f;
                cq8Var.m1 = true;
            } else {
                f = 1.0f - cq8Var.y1;
                cq8Var.k1 = f;
                cq8Var.l1 = f;
                cq8Var.m1 = true;
            }
        } else if (z2) {
            f = cq8Var.y1;
            cq8Var.k1 = f;
            cq8Var.l1 = f;
            cq8Var.m1 = false;
        } else {
            cq8Var.k1 = 0.0f;
            cq8Var.l1 = 0.0f;
            cq8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != cq8Var.A1) {
            cq8Var.A1 = i5;
            cq8Var.o1.invalidate();
            ol.d3(new qj8(this, (byte) 5));
        }
    }

    private final void e(int i) {
    }
}
