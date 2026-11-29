// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z86 implements Iterable {
    public final v86 a;
    public final w94 c;
    public final y86 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public z86(v86 v86Var, Interpolator interpolator, long j) {
        this.a = v86Var;
        this.d = new y86(this, v86Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new w94(0, new tk3((Object) this, (byte) 14), interpolator, j);
        }
    }

    public final void h(float f) {
        y86 y86Var = this.d;
        boolean z = y86Var.a.n(f) || (y86Var.c.a(f) || (y86Var.g.a(f) || (y86Var.f.a(f) || (y86Var.e.a(f) || (y86Var.d.a(f) || y86Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w86 w86Var = (w86) obj;
            boolean z2 = w86Var.f.a(f) || (w86Var.e.a(f) || (w86Var.d.a(f) || w86Var.c.a(f)));
            Object obj2 = w86Var.a;
            if (obj2 instanceof dgc) {
                z2 = ((dgc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.A();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final w86 i(int i) {
        return (w86) this.b.get(i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void j(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            w86 w86Var = (w86) obj;
            Object obj2 = w86Var.a;
            cgc cgcVar = w86Var.f;
            dgc dgcVar = w86Var.e;
            if (obj2 instanceof x86) {
                x86 x86Var = (x86) obj2;
                boolean z2 = w86Var.b == 0;
                arrayList2.size();
                int b = x86Var.b(z2);
                int width = x86Var.getWidth();
                int height = x86Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || w86Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    dgcVar.d(i, i2, i6, i7);
                    cgcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (dgcVar.b(f, f2, f3, f4)) {
                        k();
                        dgcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (cgcVar.b(f5)) {
                        k();
                        cgcVar.c = f5;
                    }
                }
                i3 = Math.max(i3, width);
                i4 = Math.max(i4, height);
                i2 = i7;
                i = i6;
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = this.b;
        if (z) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                Object obj4 = ((w86) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((w86) obj5).a;
        }
        y86 y86Var = this.d;
        if (!z) {
            y86Var.f.d(i);
            y86Var.g.d(i2);
            y86Var.d.d(i3);
            y86Var.e.d(i4);
            y86Var.a.c();
            return;
        }
        cgc cgcVar2 = y86Var.f;
        v86 v86Var = y86Var.a;
        cgc cgcVar3 = y86Var.e;
        cgc cgcVar4 = y86Var.d;
        cgc cgcVar5 = y86Var.g;
        float f6 = i;
        if (cgcVar2.b(f6)) {
            k();
            y86Var.f.c = f6;
        }
        float f7 = i2;
        if (cgcVar5.b(f7)) {
            k();
            cgcVar5.c = f7;
        }
        float f8 = i3;
        if (cgcVar4.b(f8)) {
            k();
            cgcVar4.c = f8;
        }
        float f9 = i4;
        if (cgcVar3.b(f9)) {
            k();
            cgcVar3.c = f9;
        }
        if (v86Var.l()) {
            k();
            v86Var.p();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        w94 w94Var = this.c;
        if (w94Var == null) {
            l(false);
            return;
        }
        w94Var.b();
        l(false);
        w94Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w86 w86Var = (w86) arrayList.get(size);
            w86Var.a(z);
            if (w86Var.c() == 0.0f && w86Var.h) {
                arrayList.remove(size);
                Object obj = w86Var.a;
                if (obj instanceof eg3) {
                    ((eg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        y86 y86Var = this.d;
        y86Var.b.c(z);
        y86Var.d.c(z);
        y86Var.e.c(z);
        y86Var.f.c(z);
        y86Var.g.c(z);
        y86Var.c.c(z);
        y86Var.a.k(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        w94 w94Var = this.c;
        y86 y86Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (w94Var != null) {
                w94Var.b();
                l(false);
                w94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((w86) arrayList2.get(size)).a;
                if (obj instanceof eg3) {
                    ((eg3) obj).a();
                }
            }
            arrayList2.clear();
            arrayList.clear();
            int size2 = list != null ? list.size() : 0;
            if (size2 > 0) {
                arrayList2.ensureCapacity(size2);
                arrayList.ensureCapacity(size2);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    w86 w86Var = new w86(arrayList.size(), it.next(), true);
                    arrayList2.add(w86Var);
                    arrayList.add(w86Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            y86Var.a(size2, false);
            j(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((w86) arrayList.get(i2)).equals(list.get(i2))) {
                    }
                }
                isEmpty = true;
            }
            isEmpty = false;
            break;
        }
        isEmpty = arrayList.isEmpty();
        if (isEmpty) {
            return;
        }
        k();
        if (list == null || list.isEmpty()) {
            if (!this.f) {
                int size3 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    if (((w86) obj2).d.b(0.0f)) {
                        k();
                        break;
                    }
                }
            }
            if (this.f) {
                int size4 = arrayList2.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    w86 w86Var2 = (w86) obj3;
                    if (w86Var2.d.b(0.0f)) {
                        k();
                        w86Var2.d.c = 0.0f;
                        w86Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, w86Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        y86Var.a(arrayList.size(), true);
                    }
                }
            }
            z2 = true;
            z3 = false;
        } else {
            boolean z5 = false;
            int i5 = 0;
            boolean z6 = false;
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                w86 w86Var3 = (w86) arrayList2.get(i6);
                Object obj4 = w86Var3.a;
                cgc cgcVar = w86Var3.d;
                cgc cgcVar2 = w86Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (cgcVar2.b(f)) {
                        k();
                        cgcVar2.c = f;
                    }
                    if (w86Var3.b != indexOf) {
                        w86Var3.b = indexOf;
                        z5 = z5 || !w86Var3.h;
                        z6 = true;
                    }
                    if (cgcVar.b(1.0f)) {
                        k();
                        cgcVar.c = 1.0f;
                        w86Var3.h = false;
                        arrayList.add(w86Var3);
                        y86Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (cgcVar.b(0.0f)) {
                    k();
                    cgcVar.c = 0.0f;
                    w86Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(w86Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, w86Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        vr8.c();
                        return;
                    }
                    y86Var.a(arrayList.size(), true);
                } else {
                    continue;
                }
            }
            if (z5) {
                Collections.sort(arrayList);
            }
            if (i5 < list.size()) {
                arrayList2.ensureCapacity((list.size() - i5) + arrayList2.size());
                int i7 = 0;
                for (Object obj5 : list) {
                    if (obj5 == null) {
                        int size5 = arrayList2.size();
                        i = 0;
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj6 = arrayList2.get(i8);
                            i8++;
                            if (((w86) obj6).a == null) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    } else {
                        int size6 = arrayList2.size();
                        i = 0;
                        int i9 = 0;
                        while (i9 < size6) {
                            Object obj7 = arrayList2.get(i9);
                            i9++;
                            if (obj5.equals(((w86) obj7).a)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    }
                    if (i == -1) {
                        if (i7 != arrayList2.size()) {
                            z6 = true;
                        }
                        k();
                        w86 w86Var4 = new w86(i7, obj5, false);
                        w86Var4.d.c = 1.0f;
                        w86Var4.h = false;
                        arrayList2.add(w86Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, w86Var4);
                        if (binarySearch3 >= 0) {
                            no5.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, w86Var4);
                            y86Var.a(arrayList.size(), true);
                        }
                    }
                    i7++;
                }
            }
            z3 = z6;
            z2 = true;
        }
        if (z3) {
            Collections.sort(arrayList2);
        }
        j(z2);
        if (this.f) {
            this.f = false;
            if (w94Var != null) {
                w94Var.a(1.0f);
                return;
            }
            return;
        }
        if (w94Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                w86 w86Var5 = (w86) obj8;
                cgc cgcVar3 = w86Var5.d;
                cgcVar3.b = cgcVar3.a;
                cgc cgcVar4 = w86Var5.c;
                cgcVar4.b = cgcVar4.a;
            }
        }
    }
}
