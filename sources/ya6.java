// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ya6 implements Iterable {
    public final ua6 a;
    public final ta4 c;
    public final xa6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ya6(ua6 ua6Var, Interpolator interpolator, long j) {
        this.a = ua6Var;
        this.d = new xa6(this, ua6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ta4(0, new fj4((Object) this, (byte) 11), interpolator, j);
        }
    }

    public final void h(float f) {
        xa6 xa6Var = this.d;
        boolean z = xa6Var.a.r(f) || (xa6Var.c.a(f) || (xa6Var.g.a(f) || (xa6Var.f.a(f) || (xa6Var.e.a(f) || (xa6Var.d.a(f) || xa6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            va6 va6Var = (va6) obj;
            boolean z2 = va6Var.f.a(f) || (va6Var.e.a(f) || (va6Var.d.a(f) || va6Var.c.a(f)));
            Object obj2 = va6Var.a;
            if (obj2 instanceof bjc) {
                z2 = ((bjc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.K();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final va6 i(int i) {
        return (va6) this.b.get(i);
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
            va6 va6Var = (va6) obj;
            Object obj2 = va6Var.a;
            ajc ajcVar = va6Var.f;
            bjc bjcVar = va6Var.e;
            if (obj2 instanceof wa6) {
                wa6 wa6Var = (wa6) obj2;
                boolean z2 = va6Var.b == 0;
                arrayList2.size();
                int b = wa6Var.b(z2);
                int width = wa6Var.getWidth();
                int height = wa6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || va6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    bjcVar.d(i, i2, i6, i7);
                    ajcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (bjcVar.b(f, f2, f3, f4)) {
                        k();
                        bjcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (ajcVar.b(f5)) {
                        k();
                        ajcVar.c = f5;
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
                Object obj4 = ((va6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((va6) obj5).a;
        }
        xa6 xa6Var = this.d;
        if (!z) {
            xa6Var.f.d(i);
            xa6Var.g.d(i2);
            xa6Var.d.d(i3);
            xa6Var.e.d(i4);
            xa6Var.a.d();
            return;
        }
        ajc ajcVar2 = xa6Var.f;
        ua6 ua6Var = xa6Var.a;
        ajc ajcVar3 = xa6Var.e;
        ajc ajcVar4 = xa6Var.d;
        ajc ajcVar5 = xa6Var.g;
        float f6 = i;
        if (ajcVar2.b(f6)) {
            k();
            xa6Var.f.c = f6;
        }
        float f7 = i2;
        if (ajcVar5.b(f7)) {
            k();
            ajcVar5.c = f7;
        }
        float f8 = i3;
        if (ajcVar4.b(f8)) {
            k();
            ajcVar4.c = f8;
        }
        float f9 = i4;
        if (ajcVar3.b(f9)) {
            k();
            ajcVar3.c = f9;
        }
        if (ua6Var.q()) {
            k();
            ua6Var.u();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ta4 ta4Var = this.c;
        if (ta4Var == null) {
            l(false);
            return;
        }
        ta4Var.b();
        l(false);
        ta4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            va6 va6Var = (va6) arrayList.get(size);
            va6Var.a(z);
            if (va6Var.c() == 0.0f && va6Var.h) {
                arrayList.remove(size);
                Object obj = va6Var.a;
                if (obj instanceof ug3) {
                    ((ug3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        xa6 xa6Var = this.d;
        xa6Var.b.c(z);
        xa6Var.d.c(z);
        xa6Var.e.c(z);
        xa6Var.f.c(z);
        xa6Var.g.c(z);
        xa6Var.c.c(z);
        xa6Var.a.l(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ta4 ta4Var = this.c;
        xa6 xa6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ta4Var != null) {
                ta4Var.b();
                l(false);
                ta4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((va6) arrayList2.get(size)).a;
                if (obj instanceof ug3) {
                    ((ug3) obj).a();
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
                    va6 va6Var = new va6(arrayList.size(), it.next(), true);
                    arrayList2.add(va6Var);
                    arrayList.add(va6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            xa6Var.a(size2, false);
            j(false);
            this.a.K();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((va6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((va6) obj2).d.b(0.0f)) {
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
                    va6 va6Var2 = (va6) obj3;
                    if (va6Var2.d.b(0.0f)) {
                        k();
                        va6Var2.d.c = 0.0f;
                        va6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, va6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        xa6Var.a(arrayList.size(), true);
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
                va6 va6Var3 = (va6) arrayList2.get(i6);
                Object obj4 = va6Var3.a;
                ajc ajcVar = va6Var3.d;
                ajc ajcVar2 = va6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (ajcVar2.b(f)) {
                        k();
                        ajcVar2.c = f;
                    }
                    if (va6Var3.b != indexOf) {
                        va6Var3.b = indexOf;
                        z5 = z5 || !va6Var3.h;
                        z6 = true;
                    }
                    if (ajcVar.b(1.0f)) {
                        k();
                        ajcVar.c = 1.0f;
                        va6Var3.h = false;
                        arrayList.add(va6Var3);
                        xa6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (ajcVar.b(0.0f)) {
                    k();
                    ajcVar.c = 0.0f;
                    va6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(va6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, va6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        yf8.d();
                        return;
                    }
                    xa6Var.a(arrayList.size(), true);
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
                            if (((va6) obj6).a == null) {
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
                            if (obj5.equals(((va6) obj7).a)) {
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
                        va6 va6Var4 = new va6(i7, obj5, false);
                        va6Var4.d.c = 1.0f;
                        va6Var4.h = false;
                        arrayList2.add(va6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, va6Var4);
                        if (binarySearch3 >= 0) {
                            nf6.i("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, va6Var4);
                            xa6Var.a(arrayList.size(), true);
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
            if (ta4Var != null) {
                ta4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ta4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                va6 va6Var5 = (va6) obj8;
                ajc ajcVar3 = va6Var5.d;
                ajcVar3.b = ajcVar3.a;
                ajc ajcVar4 = va6Var5.c;
                ajcVar4.b = ajcVar4.a;
            }
        }
    }
}
