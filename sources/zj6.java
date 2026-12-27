// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zj6 implements Iterable {
    public final vj6 a;
    public final ag4 c;
    public final yj6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public zj6(vj6 vj6Var, Interpolator interpolator, long j) {
        this.a = vj6Var;
        this.d = new yj6(this, vj6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ag4(0, new jc5(this, (byte) 6), interpolator, j);
        }
    }

    public final void c(float f) {
        yj6 yj6Var = this.d;
        boolean z = yj6Var.a.i(f) || (yj6Var.c.a(f) || (yj6Var.g.a(f) || (yj6Var.f.a(f) || (yj6Var.e.a(f) || (yj6Var.d.a(f) || yj6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wj6 wj6Var = (wj6) obj;
            boolean z2 = wj6Var.f.a(f) || (wj6Var.e.a(f) || (wj6Var.d.a(f) || wj6Var.c.a(f)));
            Object obj2 = wj6Var.a;
            if (obj2 instanceof qge) {
                z2 = ((qge) obj2).a(f) || z2;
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

    public final wj6 g(int i) {
        return (wj6) this.b.get(i);
    }

    public final void h(boolean z) {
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
            wj6 wj6Var = (wj6) obj;
            Object obj2 = wj6Var.a;
            pge pgeVar = wj6Var.f;
            qge qgeVar = wj6Var.e;
            if (obj2 instanceof xj6) {
                xj6 xj6Var = (xj6) obj2;
                boolean z2 = wj6Var.b == 0;
                arrayList2.size();
                int b = xj6Var.b(z2);
                int width = xj6Var.getWidth();
                int height = xj6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || wj6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    qgeVar.d(i, i2, i6, i7);
                    pgeVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (qgeVar.b(f, f2, f3, f4)) {
                        k();
                        qgeVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (pgeVar.b(f5)) {
                        k();
                        pgeVar.c = f5;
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
                Object obj4 = ((wj6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((wj6) obj5).a;
        }
        yj6 yj6Var = this.d;
        if (!z) {
            yj6Var.f.d(i);
            yj6Var.g.d(i2);
            yj6Var.d.d(i3);
            yj6Var.e.d(i4);
            yj6Var.a.a();
            return;
        }
        pge pgeVar2 = yj6Var.f;
        vj6 vj6Var = yj6Var.a;
        pge pgeVar3 = yj6Var.e;
        pge pgeVar4 = yj6Var.d;
        pge pgeVar5 = yj6Var.g;
        float f6 = i;
        if (pgeVar2.b(f6)) {
            k();
            yj6Var.f.c = f6;
        }
        float f7 = i2;
        if (pgeVar5.b(f7)) {
            k();
            pgeVar5.c = f7;
        }
        float f8 = i3;
        if (pgeVar4.b(f8)) {
            k();
            pgeVar4.c = f8;
        }
        float f9 = i4;
        if (pgeVar3.b(f9)) {
            k();
            pgeVar3.c = f9;
        }
        if (vj6Var.h()) {
            k();
            vj6Var.k();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ag4 ag4Var = this.c;
        if (ag4Var == null) {
            l(false);
            return;
        }
        ag4Var.b();
        l(false);
        ag4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wj6 wj6Var = (wj6) arrayList.get(size);
            wj6Var.a(z);
            if (wj6Var.c() == 0.0f && wj6Var.h) {
                arrayList.remove(size);
                Object obj = wj6Var.a;
                if (obj instanceof cl3) {
                    ((cl3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        yj6 yj6Var = this.d;
        yj6Var.b.c(z);
        yj6Var.d.c(z);
        yj6Var.e.c(z);
        yj6Var.f.c(z);
        yj6Var.g.c(z);
        yj6Var.c.c(z);
        yj6Var.a.g(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ag4 ag4Var = this.c;
        yj6 yj6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ag4Var != null) {
                ag4Var.b();
                l(false);
                ag4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((wj6) arrayList2.get(size)).a;
                if (obj instanceof cl3) {
                    ((cl3) obj).a();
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
                    wj6 wj6Var = new wj6(arrayList.size(), it.next(), true);
                    arrayList2.add(wj6Var);
                    arrayList.add(wj6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            yj6Var.a(size2, false);
            h(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((wj6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((wj6) obj2).d.b(0.0f)) {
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
                    wj6 wj6Var2 = (wj6) obj3;
                    if (wj6Var2.d.b(0.0f)) {
                        k();
                        wj6Var2.d.c = 0.0f;
                        wj6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, wj6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        yj6Var.a(arrayList.size(), true);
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
                wj6 wj6Var3 = (wj6) arrayList2.get(i6);
                Object obj4 = wj6Var3.a;
                pge pgeVar = wj6Var3.d;
                pge pgeVar2 = wj6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (pgeVar2.b(f)) {
                        k();
                        pgeVar2.c = f;
                    }
                    if (wj6Var3.b != indexOf) {
                        wj6Var3.b = indexOf;
                        z5 = z5 || !wj6Var3.h;
                        z6 = true;
                    }
                    if (pgeVar.b(1.0f)) {
                        k();
                        pgeVar.c = 1.0f;
                        wj6Var3.h = false;
                        arrayList.add(wj6Var3);
                        yj6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (pgeVar.b(0.0f)) {
                    k();
                    pgeVar.c = 0.0f;
                    wj6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(wj6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, wj6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        le8.d();
                        return;
                    }
                    yj6Var.a(arrayList.size(), true);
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
                            if (((wj6) obj6).a == null) {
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
                            if (obj5.equals(((wj6) obj7).a)) {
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
                        wj6 wj6Var4 = new wj6(i7, obj5, false);
                        wj6Var4.d.c = 1.0f;
                        wj6Var4.h = false;
                        arrayList2.add(wj6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, wj6Var4);
                        if (binarySearch3 >= 0) {
                            no6.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, wj6Var4);
                            yj6Var.a(arrayList.size(), true);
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
        h(z2);
        if (this.f) {
            this.f = false;
            if (ag4Var != null) {
                ag4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ag4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                wj6 wj6Var5 = (wj6) obj8;
                pge pgeVar3 = wj6Var5.d;
                pgeVar3.b = pgeVar3.a;
                pge pgeVar4 = wj6Var5.c;
                pgeVar4.b = pgeVar4.a;
            }
        }
    }
}
