// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zz0 extends rd4 {
    public final /* synthetic */ byte o = 0;
    public final Rect p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(d01 d01Var, d01 d01Var2) {
        super(d01Var2);
        this.q = d01Var;
        this.p = new Rect();
    }

    @Override // rd4
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d01 d01Var = (d01) view;
                ArrayList arrayList = d01Var.V;
                if (d01Var.c0 >= 0.5f) {
                    w2a w2aVar = d01Var.m0;
                    if (w2aVar == null || !w2aVar.getBounds().contains((int) f, (int) f2)) {
                        int size = arrayList.size() - 1;
                        while (size >= 0) {
                            c01 c01Var = (c01) arrayList.get(size);
                            float f3 = c01Var.i;
                            RectF rectF = c01Var.a;
                            if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                                Rect bounds = c01Var.d.l.getBounds();
                                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - cm.M(24.0f)))) {
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                size--;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                tl9 tl9Var = (tl9) view;
                if (Math.abs(f - tl9Var.o0) > cm.M(30.0f) || Math.abs(f2 - tl9Var.n0) > cm.M(30.0f) || tl9Var.b() || tl9Var.y0) {
                    if (Math.abs(f - tl9Var.p0) > cm.M(30.0f) || Math.abs(f2 - tl9Var.n0) > cm.M(30.0f) || tl9Var.b() || tl9Var.y0) {
                        if (Math.abs(f - tl9Var.m0) > cm.M(60.0f) || Math.abs(f2 - tl9Var.n0) > cm.M(60.0f)) {
                        }
                    }
                }
                break;
        }
        return 1;
    }

    @Override // rd4
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d01 d01Var = (d01) view;
                ArrayList arrayList2 = d01Var.V;
                if (d01Var.c0 >= 0.5f) {
                    w2a w2aVar = d01Var.m0;
                    if (w2aVar != null && !w2aVar.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        c01 c01Var = (c01) arrayList2.get(i);
                        if (Math.abs(c01Var.i) < 0.4f && !c01Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!c01Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                tl9 tl9Var = (tl9) view;
                if (!tl9Var.b() && !tl9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!tl9Var.b() && !tl9Var.y0) {
                    arrayList.add(2);
                    break;
                }
                break;
        }
    }

    @Override // rd4
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                d01 d01Var = (d01) view;
                ArrayList arrayList = d01Var.V;
                if (i2 == 16) {
                    if (i == 1) {
                        vz0 vz0Var = d01Var.a;
                        if (vz0Var != null) {
                            vz0Var.f();
                        }
                        d01Var.a(false);
                    } else {
                        if (i >= 2000) {
                            i3 = i - 2000;
                            z = true;
                        } else if (i >= 1000) {
                            i3 = i - 1000;
                            z = false;
                        }
                        if (i3 >= 0 && i3 < arrayList.size()) {
                            c01 c01Var = (c01) arrayList.get(i3);
                            vz0 vz0Var2 = d01Var.a;
                            if (z) {
                                if (vz0Var2 != null) {
                                    vz0Var2.g(c01Var.c, new x0(this, c01Var, (byte) 11));
                                }
                            } else if (vz0Var2 != null) {
                                d01Var.a(false);
                                c01Var.getClass();
                                d01Var.a.e(c01Var.c);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                tl9 tl9Var = (tl9) view;
                if (tl9Var.a != null && !tl9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !tl9Var.b()) {
                                tl9Var.d(180.0f);
                                ((rsb) tl9Var.a).b();
                            }
                        } else if (tl9Var.b()) {
                            ((rsb) tl9Var.a).a();
                        } else if (tl9Var.v0) {
                            tl9Var.v0 = false;
                            tl9Var.D0 = false;
                            tl9Var.z0 = SystemClock.elapsedRealtime();
                            tl9Var.y0 = true;
                            ((rsb) tl9Var.a).e(false);
                            tl9Var.invalidate();
                        } else {
                            boolean z2 = tl9Var.s0;
                            sl9 sl9Var = tl9Var.a;
                            if (!z2) {
                                ((rsb) sl9Var).d();
                            } else if (((rsb) sl9Var).a.Z()) {
                                tl9Var.V = 0L;
                                tl9Var.U = System.currentTimeMillis();
                                tl9Var.E0 = false;
                                ((rsb) tl9Var.a).f(new bb9(this, (byte) 13), false);
                            }
                        }
                    } else if (!tl9Var.b()) {
                        if (tl9Var.v0 && tl9Var.E0) {
                            tl9Var.D0 = false;
                            tl9Var.K0.e(true, 1.0f);
                            lr5 lr5Var = ((rsb) tl9Var.a).a.X0;
                            lr5Var.a.t(on6.M0(2131744182, null), true, true);
                            lr5Var.invalidate();
                            tl9Var.invalidate();
                        } else {
                            ((rsb) tl9Var.a).c();
                        }
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // rd4
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        boolean z2;
        byte b = this.o;
        String str = "";
        View view = this.q;
        Rect rect = this.p;
        switch (b) {
            case 0:
                d01 d01Var = (d01) view;
                ArrayList arrayList = d01Var.V;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i != 1) {
                    if (i < 2000) {
                        if (i < 1000) {
                            rect.set(0, 0, 1, 1);
                            v4Var.h(rect);
                            v4Var.p(false);
                            break;
                        } else {
                            i2 = i - 1000;
                            z = false;
                        }
                    } else {
                        i2 = i - 2000;
                        z = true;
                    }
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        c01 c01Var = (c01) arrayList.get(i2);
                        uz0 uz0Var = c01Var.c;
                        RectF rectF = c01Var.a;
                        if (uz0Var != null && uz0Var.b() != null) {
                            str = c01Var.c.b();
                        }
                        if (!z) {
                            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? on6.M0(2131747423, null) : y40.k(new StringBuilder(on6.M0(2131747423, null)), ", ", str));
                            break;
                        } else {
                            Rect bounds = c01Var.d.l.getBounds();
                            rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + cm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + cm.M(24.0f) + bounds.bottom));
                            v4Var.h(rect);
                            v4Var.j(TextUtils.isEmpty(str) ? on6.M0(2131752000, null) : y40.k(new StringBuilder(on6.M0(2131752000, null)), ", ", str));
                            break;
                        }
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.h(rect);
                        v4Var.p(false);
                        break;
                    }
                } else {
                    w2a w2aVar = d01Var.m0;
                    if (w2aVar != null) {
                        rect.set(w2aVar.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(on6.M0(2131753086, null));
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                tl9 tl9Var = (tl9) view;
                v4Var.i("android.widget.Button");
                if (i == 0) {
                    int M = cm.M(22.0f);
                    float f = tl9Var.o0;
                    float f2 = M;
                    float f3 = tl9Var.n0;
                    rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                    v4Var.h(rect);
                    v4Var.j((tl9Var.v0 && tl9Var.E0) ? on6.M0(2131754841, null) : on6.M0(2131754908, null));
                    z2 = (tl9Var.y0 || tl9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 1) {
                    int M2 = cm.M(40.0f);
                    float f4 = tl9Var.m0;
                    float f5 = M2;
                    float f6 = tl9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    v4Var.j(tl9Var.b() ? on6.M0(2131745238, null) : tl9Var.v0 ? on6.M0(2131754749, null) : tl9Var.s0 ? on6.M0(2131754753, null) : on6.M0(2131754742, null));
                    accessibilityNodeInfo.setEnabled(!tl9Var.y0);
                    if (!tl9Var.y0) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else if (i == 2) {
                    int M3 = cm.M(22.0f);
                    float f7 = tl9Var.p0;
                    float f8 = M3;
                    float f9 = tl9Var.n0;
                    rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                    v4Var.h(rect);
                    v4Var.j(on6.M0(2131754747, null));
                    z2 = (tl9Var.y0 || tl9Var.b()) ? false : true;
                    accessibilityNodeInfo.setEnabled(z2);
                    if (z2) {
                        v4Var.b(s4.e);
                        break;
                    }
                } else {
                    rect.set(0, 0, 1, 1);
                    v4Var.h(rect);
                    v4Var.p(false);
                    v4Var.j("");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(tl9 tl9Var, tl9 tl9Var2) {
        super(tl9Var2);
        this.q = tl9Var;
        this.p = new Rect();
    }
}
