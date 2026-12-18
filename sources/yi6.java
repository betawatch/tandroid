// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yi6 implements Iterable {
    public final ui6 a;
    public final ef4 c;
    public final xi6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public yi6(ui6 ui6Var, Interpolator interpolator, long j) {
        this.a = ui6Var;
        this.d = new xi6(this, ui6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ef4(0, new hn4((Object) this, (byte) 13), interpolator, j);
        }
    }

    public final void f(float f) {
        xi6 xi6Var = this.d;
        boolean z = xi6Var.a.k(f) || (xi6Var.c.a(f) || (xi6Var.g.a(f) || (xi6Var.f.a(f) || (xi6Var.e.a(f) || (xi6Var.d.a(f) || xi6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vi6 vi6Var = (vi6) obj;
            boolean z2 = vi6Var.f.a(f) || (vi6Var.e.a(f) || (vi6Var.d.a(f) || vi6Var.c.a(f)));
            Object obj2 = vi6Var.a;
            if (obj2 instanceof kwc) {
                z2 = ((kwc) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.L();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final vi6 g(int i) {
        return (vi6) this.b.get(i);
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
            vi6 vi6Var = (vi6) obj;
            Object obj2 = vi6Var.a;
            jwc jwcVar = vi6Var.f;
            kwc kwcVar = vi6Var.e;
            if (obj2 instanceof wi6) {
                wi6 wi6Var = (wi6) obj2;
                boolean z2 = vi6Var.b == 0;
                arrayList2.size();
                int b = wi6Var.b(z2);
                int width = wi6Var.getWidth();
                int height = wi6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || vi6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    kwcVar.d(i, i2, i6, i7);
                    jwcVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (kwcVar.b(f, f2, f3, f4)) {
                        k();
                        kwcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (jwcVar.b(f5)) {
                        k();
                        jwcVar.c = f5;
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
                Object obj4 = ((vi6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((vi6) obj5).a;
        }
        xi6 xi6Var = this.d;
        if (!z) {
            xi6Var.f.d(i);
            xi6Var.g.d(i2);
            xi6Var.d.d(i3);
            xi6Var.e.d(i4);
            xi6Var.a.c();
            return;
        }
        jwc jwcVar2 = xi6Var.f;
        ui6 ui6Var = xi6Var.a;
        jwc jwcVar3 = xi6Var.e;
        jwc jwcVar4 = xi6Var.d;
        jwc jwcVar5 = xi6Var.g;
        float f6 = i;
        if (jwcVar2.b(f6)) {
            k();
            xi6Var.f.c = f6;
        }
        float f7 = i2;
        if (jwcVar5.b(f7)) {
            k();
            jwcVar5.c = f7;
        }
        float f8 = i3;
        if (jwcVar4.b(f8)) {
            k();
            jwcVar4.c = f8;
        }
        float f9 = i4;
        if (jwcVar3.b(f9)) {
            k();
            jwcVar3.c = f9;
        }
        if (ui6Var.j()) {
            k();
            ui6Var.q();
        }
    }

    public final void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        ef4 ef4Var = this.c;
        if (ef4Var == null) {
            l(false);
            return;
        }
        ef4Var.b();
        l(false);
        ef4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vi6 vi6Var = (vi6) arrayList.get(size);
            vi6Var.a(z);
            if (vi6Var.c() == 0.0f && vi6Var.h) {
                arrayList.remove(size);
                Object obj = vi6Var.a;
                if (obj instanceof fk3) {
                    ((fk3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        xi6 xi6Var = this.d;
        xi6Var.b.c(z);
        xi6Var.d.c(z);
        xi6Var.e.c(z);
        xi6Var.f.c(z);
        xi6Var.g.c(z);
        xi6Var.c.c(z);
        xi6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ef4 ef4Var = this.c;
        xi6 xi6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ef4Var != null) {
                ef4Var.b();
                l(false);
                ef4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((vi6) arrayList2.get(size)).a;
                if (obj instanceof fk3) {
                    ((fk3) obj).a();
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
                    vi6 vi6Var = new vi6(arrayList.size(), it.next(), true);
                    arrayList2.add(vi6Var);
                    arrayList.add(vi6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            xi6Var.a(size2, false);
            j(false);
            this.a.L();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((vi6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((vi6) obj2).d.b(0.0f)) {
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
                    vi6 vi6Var2 = (vi6) obj3;
                    if (vi6Var2.d.b(0.0f)) {
                        k();
                        vi6Var2.d.c = 0.0f;
                        vi6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, vi6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        xi6Var.a(arrayList.size(), true);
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
                vi6 vi6Var3 = (vi6) arrayList2.get(i6);
                Object obj4 = vi6Var3.a;
                jwc jwcVar = vi6Var3.d;
                jwc jwcVar2 = vi6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (jwcVar2.b(f)) {
                        k();
                        jwcVar2.c = f;
                    }
                    if (vi6Var3.b != indexOf) {
                        vi6Var3.b = indexOf;
                        z5 = z5 || !vi6Var3.h;
                        z6 = true;
                    }
                    if (jwcVar.b(1.0f)) {
                        k();
                        jwcVar.c = 1.0f;
                        vi6Var3.h = false;
                        arrayList.add(vi6Var3);
                        xi6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (jwcVar.b(0.0f)) {
                    k();
                    jwcVar.c = 0.0f;
                    vi6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(vi6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, vi6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        ce8.d();
                        return;
                    }
                    xi6Var.a(arrayList.size(), true);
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
                            if (((vi6) obj6).a == null) {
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
                            if (obj5.equals(((vi6) obj7).a)) {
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
                        vi6 vi6Var4 = new vi6(i7, obj5, false);
                        vi6Var4.d.c = 1.0f;
                        vi6Var4.h = false;
                        arrayList2.add(vi6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, vi6Var4);
                        if (binarySearch3 >= 0) {
                            nn6.k("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, vi6Var4);
                            xi6Var.a(arrayList.size(), true);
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
            if (ef4Var != null) {
                ef4Var.a(1.0f);
                return;
            }
            return;
        }
        if (ef4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                vi6 vi6Var5 = (vi6) obj8;
                jwc jwcVar3 = vi6Var5.d;
                jwcVar3.b = jwcVar3.a;
                jwc jwcVar4 = vi6Var5.c;
                jwcVar4.b = jwcVar4.a;
            }
        }
    }
}
