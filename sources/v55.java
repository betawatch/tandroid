// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class v55 {
    public final /* synthetic */ d65 a;

    public v55(d65 d65Var) {
        this.a = d65Var;
    }

    public final void a() {
        int i;
        d65 d65Var = this.a;
        ArrayList arrayList = d65Var.c;
        ArrayList arrayList2 = d65Var.G;
        long j = d65Var.v;
        long j2 = d65.I;
        if (j != j2) {
            d65Var.v = j2;
            d65Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = yle.wm + ane.b;
        if (d65Var.u != j3) {
            d65Var.u = j3;
            i |= 16;
        }
        Iterator it = d65Var.n.iterator();
        while (it.hasNext()) {
            if (((ch9) it.next()).f0()) {
                d65Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (uvg.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                b65 b65Var = (b65) arrayList2.get(i2);
                b65Var.a.a(b65Var.b.k());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            c65 c65Var = (c65) arrayList.get(i3);
            if (uvg.a(i, 32)) {
                t55 t55Var = c65Var.b;
                u65 u65Var = d65.H;
                if (!Objects.equals(t55Var.b, u65Var)) {
                    t55Var.b = u65Var;
                    t55Var.g(u65Var);
                }
            }
            if (uvg.a(i, 16)) {
                c65Var.b.updateColors();
            }
            c65Var.b.invalidateSelf();
            c65Var.a.invalidate();
            c65Var.h = true;
        }
        d65Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        ur urVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        d65 d65Var = this.a;
        ArrayList arrayList2 = d65Var.o;
        Trace.beginSection("G.CheckPositions");
        d65Var.A = false;
        RectF rectF = d65Var.e;
        Rect rect2 = d65Var.z;
        Rect rect3 = d65Var.y;
        n65 n65Var = d65Var.D;
        ArrayList arrayList3 = d65Var.c;
        RectF rectF2 = d65Var.x;
        int width = d65Var.m.getWidth();
        int height = d65Var.m.getHeight();
        if (d65Var.B == width && d65Var.C == height) {
            z = false;
        } else {
            d65Var.B = width;
            d65Var.C = height;
            z = true;
        }
        if (d65Var.f) {
            d65Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            c65 c65Var = (c65) arrayList3.get(i2);
            View view = c65Var.a;
            RectF rectF3 = c65Var.g;
            boolean z6 = z;
            RectF rectF4 = c65Var.f;
            int i3 = size;
            RectF rectF5 = c65Var.d;
            int i4 = i2;
            RectF rectF6 = c65Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = c65Var.e;
            RectF rectF8 = rectF;
            t55 t55Var = c65Var.b;
            ArrayList arrayList5 = arrayList3;
            if (tjf.c(view, d65Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    c65Var.h = true;
                    t55Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                t55Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    c65Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    c65Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-t55Var.c(), -t55Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    c65Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = t55Var.a;
                rect2.set(rect4);
                if (rect4.isEmpty()) {
                    rect = rect3;
                } else {
                    float f = rect2.left;
                    float f2 = rectF6.left;
                    float f3 = rect2.top;
                    float f4 = rectF6.top;
                    rect = rect3;
                    rectF2.union(f + f2, f3 + f4, rect2.right + f2, rect2.bottom + f4);
                }
                rectF2.inset(-t55Var.c(), -t55Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = c65Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && t55Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != d65Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = c65Var.i == z4 || (z4 && !(!z4 && t55Var.e()));
                            if (z5) {
                                c65Var.i = z4;
                                c65Var.h = true;
                                z3 = true;
                                z2 = true;
                            }
                            if ((!z4 || z5) && z3) {
                                z = true;
                                i2 = i4 + 1;
                                size = i3;
                                arrayList2 = arrayList4;
                                rectF = rectF8;
                                arrayList3 = arrayList5;
                                rect3 = rect;
                            } else if (z4 && z2) {
                                d65Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (c65Var.i == z4) {
                }
                if (z5) {
                }
                if (z4) {
                }
                z = true;
                i2 = i4 + 1;
                size = i3;
                arrayList2 = arrayList4;
                rectF = rectF8;
                arrayList3 = arrayList5;
                rect3 = rect;
            } else {
                rect = rect3;
            }
            z = z6;
            i2 = i4 + 1;
            size = i3;
            arrayList2 = arrayList4;
            rectF = rectF8;
            arrayList3 = arrayList5;
            rect3 = rect;
        }
        ArrayList arrayList6 = arrayList2;
        RectF rectF9 = rectF;
        ArrayList arrayList7 = arrayList3;
        boolean z7 = z;
        if (z7) {
            n65Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                c65 c65Var2 = (c65) arrayList.get(i5);
                if (c65Var2.i && c65Var2.b.j()) {
                    RectF rectF10 = c65Var2.g;
                    n65Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                n65Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            p65 p65Var = d65Var.d;
            n65 n65Var2 = d65Var.E;
            p65Var.getClass();
            if (n65Var == n65Var2) {
                ej6.j("positions and output must be different arrays");
                return;
            }
            n65Var2.b = 0;
            o65 o65Var = p65Var.a;
            boolean z8 = o65Var.b;
            float f6 = o65Var.a;
            if (z8) {
                f6 *= nm.p;
            }
            p65Var.c = f6;
            o65 o65Var2 = p65Var.b;
            boolean z9 = o65Var2.b;
            float f7 = o65Var2.a;
            if (z9) {
                f7 *= nm.p;
            }
            p65Var.d = f7;
            int i6 = n65Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = n65Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < n65Var2.b) {
                    RectF c2 = n65Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = p65Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = p65Var.d;
                        if (f13 >= f17 ? f18 >= f11 || f11 - f18 <= f19 : f17 - f13 <= f19) {
                            if (f14 < f12) {
                                f12 = f14;
                            }
                            if (f17 < f11) {
                                f11 = f17;
                            }
                            if (f15 > f10) {
                                f10 = f15;
                            }
                            if (f18 > f13) {
                                f13 = f18;
                            }
                            n65Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                n65Var2.a(f12, f11, f10, f13);
            }
            int i9 = n65Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = n65Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = n65Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        n65Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                n65Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = d65Var.w;
        d65Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                ju3 ju3Var = (ju3) arrayList8.get(i13);
                if (ju3Var.e) {
                    ju3Var.e = false;
                    d65Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        c12 c12Var = d65Var.p;
        if (c12Var != null && (urVar = d65Var.q) != null) {
            urVar.a = 0;
            w22 w22Var = c12Var.b;
            ArrayList arrayList9 = w22Var.h4;
            if (w22Var.d != null) {
                urVar.a(w22Var.i3.a);
                int childCount = w22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = w22Var.d.getChildAt(i14);
                    if (childAt instanceof k22) {
                        k22 k22Var = (k22) childAt;
                        urVar.a(i14);
                        urVar.c(k22Var);
                        if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            k22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                urVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            k22Var.c0(urVar);
                        }
                    }
                }
            }
            ur urVar2 = d65Var.q;
            boolean z10 = urVar2.a != urVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= urVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) urVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) urVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) urVar2.d;
            float[] fArr2 = (float[]) urVar2.c;
            urVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            urVar2.c = fArr;
            urVar2.b = urVar2.a;
            if (z10) {
                d65Var.i++;
            }
        }
        long j = d65Var.t;
        long j2 = d65Var.i;
        if (j != j2) {
            d65Var.t = j2;
            i12 |= 8;
        }
        long j3 = d65Var.s;
        long j4 = d65Var.h;
        if (j3 != j4) {
            d65Var.s = j4;
            i12 |= 2;
        }
        long j5 = d65Var.r;
        long j6 = d65Var.g;
        if (j5 != j6) {
            d65Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            z55 z55Var = d65Var.a;
            if (z55Var != null) {
                z55Var.l(i12);
            }
            Trace.endSection();
        } else if (!d65Var.A) {
            return;
        }
        boolean a = uvg.a(i12, 4);
        boolean z11 = uvg.a(i12, 1) || uvg.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            c65 c65Var3 = (c65) arrayList.get(i17);
            boolean z12 = c65Var3.i;
            t55 t55Var2 = c65Var3.b;
            if (z12 && (c65Var3.h || a || z11)) {
                c65Var3.h = false;
                if (t55Var2.j()) {
                    t55Var2.a();
                } else {
                    t55Var2.invalidateSelf();
                    c65Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
