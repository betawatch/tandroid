// default package

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z24 implements kc4, af9, z2a, y55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t54 b;

    public /* synthetic */ z24(t54 t54Var, byte b) {
        this.a = b;
        this.b = t54Var;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.b.R();
    }

    @Override // z2a
    public final void a(int i) {
        int i2;
        h54 h54Var;
        byte b = this.a;
        t54 t54Var = this.b;
        switch (b) {
            case 2:
                a54 a54Var = t54Var.m0;
                int i3 = t54Var.g1;
                z44 z44Var = t54Var.r0;
                c54 c54Var = t54Var.o0;
                if (i != t54Var.w0 || !z44Var.y.isEmpty()) {
                    t54Var.l0.I0();
                    t54Var.t0.k(i, 0);
                    if (i == t54Var.v0 || i == t54Var.w0) {
                        t54Var.s0.d.setText("");
                        if (i != t54Var.w0 || (i2 = z44Var.M) < 1) {
                            v44 v44Var = t54Var.x1;
                            a54Var.g1((v44Var == null || !v44Var.A()) ? 1 : 0, 0);
                        } else {
                            a54Var.g1(i2, -nm.M(4.0f));
                        }
                        if (i == t54Var.w0) {
                            ArrayList arrayList = gj7.w1(i3).D3;
                            if (!arrayList.isEmpty()) {
                                c54Var.a((String) arrayList.get(0), true);
                            }
                        }
                    } else {
                        ArrayList arrayList2 = gj7.w1(i3).D3;
                        t54Var.n0.H((String) arrayList2.get(i - t54Var.x0));
                        int i4 = i - t54Var.x0;
                        if (i4 > 0) {
                            c54Var.a((String) arrayList2.get(i4 - 1), true);
                        }
                        if (i - t54Var.x0 < arrayList2.size() - 1) {
                            c54Var.a((String) arrayList2.get((i - t54Var.x0) + 1), true);
                        }
                    }
                    t54Var.C(2);
                    break;
                }
                break;
            default:
                h34 h34Var = t54Var.K0;
                ArrayList arrayList3 = t54Var.h1;
                o34 o34Var = t54Var.F0;
                l54 l54Var = t54Var.C0;
                j34 j34Var = t54Var.H0;
                if (!t54Var.W0) {
                    if (i != t54Var.L1) {
                        if (h34Var != null && (h54Var = h34Var.r) != null && h54Var.getSelectedCategory() != null) {
                            h34Var.b(null, false);
                            h54Var.R1(null);
                        }
                        if (i != t54Var.J1) {
                            if (i != t54Var.K1) {
                                if (i != t54Var.M1) {
                                    int i5 = i - t54Var.I1;
                                    if (i5 < arrayList3.size()) {
                                        if (i5 >= arrayList3.size()) {
                                            i5 = arrayList3.size() - 1;
                                        }
                                        t54Var.M0 = false;
                                        j34Var.I0();
                                        t54Var.E(l54Var.E(arrayList3.get(i5)), 0);
                                        t54Var.C(0);
                                        t54Var.m(0);
                                        int i6 = t54Var.K1;
                                        if (i6 <= 0 && (i6 = t54Var.J1) <= 0) {
                                            i6 = t54Var.I1;
                                        }
                                        o34Var.k(i, i6);
                                        t54Var.b2 = false;
                                        t54Var.Y();
                                        break;
                                    }
                                } else {
                                    j34Var.I0();
                                    t54Var.E(l54Var.E("premium"), 0);
                                    t54Var.C(0);
                                    int i7 = t54Var.M1;
                                    o34Var.k(i7, i7 > 0 ? i7 : t54Var.I1);
                                    break;
                                }
                            } else {
                                j34Var.I0();
                                t54Var.E(l54Var.E("fav"), 0);
                                t54Var.C(0);
                                int i8 = t54Var.K1;
                                o34Var.k(i8, i8 > 0 ? i8 : t54Var.I1);
                                break;
                            }
                        } else {
                            j34Var.I0();
                            t54Var.E(l54Var.E("recent"), 0);
                            t54Var.C(0);
                            int i9 = t54Var.J1;
                            o34Var.k(i9, i9 > 0 ? i9 : t54Var.I1);
                            break;
                        }
                    } else {
                        t54Var.x1.f(new g1f(t54Var.getContext(), new u34(t54Var), t54Var.B1, t54Var.C1, t54Var.D1, null, t54Var.d2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        String str;
        int i2;
        t54 t54Var = this.b;
        int i3 = t54Var.G1;
        int[] iArr = t54Var.H1;
        h44 h44Var = t54Var.T;
        x04 x04Var = t54Var.F1;
        if (view instanceof d54) {
            d54 d54Var = (d54) view;
            if (d54Var.b) {
                View I = h44Var.I(view);
                kg9 W = I != null ? h44Var.W(I) : null;
                if (W != null && W.b() <= t54Var.getRecentEmoji().size()) {
                    t54Var.x1.n();
                }
                h44Var.J1(view);
                return true;
            }
            if (d54Var.getSpan() == null && (str = (String) d54Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                String str2 = !d54Var.b ? (String) nz3.j.get(replace) : null;
                boolean z = lt2.a(replace, null, null) != null;
                if (z || f14.k.contains(replace)) {
                    t54Var.V1 = d54Var;
                    t54Var.Y1 = t54Var.W1;
                    t54Var.Z1 = t54Var.X1;
                    if (z) {
                        replace = t54.b(replace, str2);
                    } else {
                        int indexOf = lt2.a.indexOf(str2) + 1;
                        w04 w04Var = x04Var.c;
                        int[] iArr2 = w04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            w04Var.invalidate();
                        }
                    }
                    x04Var.getClass();
                    w04 w04Var2 = x04Var.c;
                    int i4 = x04Var.e;
                    boolean z2 = lt2.a(replace, null, null) != null;
                    x04Var.d = z2;
                    Drawable[] drawableArr = w04Var2.b;
                    int[] iArr3 = w04Var2.n;
                    w04Var2.f = z2;
                    w04Var2.e = replace;
                    if (z2) {
                        drawableArr[0] = lt2.a(replace, -1, -1);
                        drawableArr[1] = lt2.a(w04Var2.e, 0, -2);
                        drawableArr[2] = lt2.a(w04Var2.e, 1, -2);
                        drawableArr[3] = lt2.a(w04Var2.e, 2, -2);
                        drawableArr[4] = lt2.a(w04Var2.e, 3, -2);
                        drawableArr[5] = lt2.a(w04Var2.e, 4, -2);
                        drawableArr[6] = lt2.a(w04Var2.e, -2, 0);
                        drawableArr[7] = lt2.a(w04Var2.e, -2, 1);
                        drawableArr[8] = lt2.a(w04Var2.e, -2, 2);
                        drawableArr[9] = lt2.a(w04Var2.e, -2, 3);
                        drawableArr[10] = lt2.a(w04Var2.e, -2, 4);
                        Pair c = lt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                w04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                w04Var2.invalidate();
                            }
                            w04Var2.K = iArr3[0] == iArr3[1];
                        }
                        w04Var2.M = true;
                    } else {
                        int i5 = 0;
                        while (i5 < 6) {
                            drawableArr[i5] = nz3.f(i5 != 0 ? t54.b(replace, (String) lt2.a.get(i5 - 1)) : replace);
                            i5++;
                        }
                    }
                    w04Var2.invalidate();
                    x04Var.setWidth(nm.M((x04Var.d ? 3 : 0) + 30) + (i4 * 6));
                    x04Var.setHeight(((x04Var.d ? 2 : 1) * i4) + nm.M(x04Var.d ? 11.66f : 15.0f));
                    int M = nm.M((x04Var.d ? 3 : 0) + 30) + (i4 * 6);
                    int M2 = ((x04Var.d ? 2 : 1) * i4) + nm.M(x04Var.d ? 11.66f : 15.0f);
                    d54Var.getLocationOnScreen(iArr);
                    if (x04Var.d) {
                        i2 = 0;
                    } else {
                        i2 = nm.M((r4 << 2) - (nm.S1() ? 5 : 1)) + (w04Var2.n[0] * i3);
                    }
                    if (iArr[0] - i2 < nm.M(5.0f)) {
                        i2 = mq1.h(5.0f, iArr[0] - i2, i2);
                    } else {
                        int i6 = (iArr[0] - i2) + M;
                        Point point = nm.q;
                        if (i6 > point.x - nm.M(5.0f)) {
                            i2 += ((iArr[0] - i2) + M) - (point.x - nm.M(5.0f));
                        }
                    }
                    int i7 = -i2;
                    int top = d54Var.getTop() < 0 ? d54Var.getTop() : 0;
                    w04Var2.setArrowX((nm.M(nm.S1() ? 30.0f : 22.0f) - i7) + ((int) nm.O(0.5f)));
                    x04Var.setFocusable(true);
                    x04Var.showAsDropDown(view, i7, (((view.getMeasuredHeight() - i3) / 2) + ((-view.getMeasuredHeight()) - M2)) - top);
                    t54Var.h.requestDisallowInterceptTouchEvent(true);
                    h44Var.j1(true);
                    h44Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // y55
    public final void q(int i) {
        t54 t54Var = this.b;
        iu3 iu3Var = t54Var.m2;
        if (Build.VERSION.SDK_INT < 31 || iu3Var == null) {
            return;
        }
        if (esg.a(i, 4)) {
            iu3Var.h(t54Var.p2.e());
        }
        iu3Var.e(t54Var.n2, t54Var.getWidth(), t54Var.getHeight());
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
