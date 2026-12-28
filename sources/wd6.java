// default package

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wd6 implements Iterable {
    public final sd6 a;
    public final lc4 c;
    public final vd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public wd6(sd6 sd6Var, Interpolator interpolator, long j) {
        this.a = sd6Var;
        this.d = new vd6(this, sd6Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new lc4(0, new bf3((Object) this, (byte) 16), interpolator, j);
        }
    }

    public final void c(float f) {
        vd6 vd6Var = this.d;
        boolean z = vd6Var.a.y(f) || (vd6Var.c.a(f) || (vd6Var.g.a(f) || (vd6Var.f.a(f) || (vd6Var.e.a(f) || (vd6Var.d.a(f) || vd6Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            td6 td6Var = (td6) obj;
            boolean z2 = td6Var.f.a(f) || (td6Var.e.a(f) || (td6Var.d.a(f) || td6Var.c.a(f)));
            Object obj2 = td6Var.a;
            if (obj2 instanceof p8f) {
                z2 = ((p8f) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.J0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final td6 g(int i) {
        return (td6) this.b.get(i);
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
            td6 td6Var = (td6) obj;
            Object obj2 = td6Var.a;
            o8f o8fVar = td6Var.f;
            p8f p8fVar = td6Var.e;
            if (obj2 instanceof ud6) {
                ud6 ud6Var = (ud6) obj2;
                boolean z2 = td6Var.b == 0;
                arrayList2.size();
                int b = ud6Var.b(z2);
                int width = ud6Var.getWidth();
                int height = ud6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (!z || td6Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    p8fVar.d(i, i2, i6, i7);
                    o8fVar.d(b);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (p8fVar.b(f, f2, f3, f4)) {
                        k();
                        p8fVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (o8fVar.b(f5)) {
                        k();
                        o8fVar.c = f5;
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
                Object obj4 = ((td6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((td6) obj5).a;
        }
        vd6 vd6Var = this.d;
        if (!z) {
            vd6Var.f.d(i);
            vd6Var.g.d(i2);
            vd6Var.d.d(i3);
            vd6Var.e.d(i4);
            vd6Var.a.b();
            return;
        }
        o8f o8fVar2 = vd6Var.f;
        sd6 sd6Var = vd6Var.a;
        o8f o8fVar3 = vd6Var.e;
        o8f o8fVar4 = vd6Var.d;
        o8f o8fVar5 = vd6Var.g;
        float f6 = i;
        if (o8fVar2.b(f6)) {
            k();
            vd6Var.f.c = f6;
        }
        float f7 = i2;
        if (o8fVar5.b(f7)) {
            k();
            o8fVar5.c = f7;
        }
        float f8 = i3;
        if (o8fVar4.b(f8)) {
            k();
            o8fVar4.c = f8;
        }
        float f9 = i4;
        if (o8fVar3.b(f9)) {
            k();
            o8fVar3.c = f9;
        }
        if (sd6Var.s()) {
            k();
            sd6Var.B();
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
        lc4 lc4Var = this.c;
        if (lc4Var == null) {
            l(false);
            return;
        }
        lc4Var.b();
        l(false);
        lc4Var.c(0.0f);
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            td6 td6Var = (td6) arrayList.get(size);
            td6Var.a(z);
            if (td6Var.c() == 0.0f && td6Var.h) {
                arrayList.remove(size);
                Object obj = td6Var.a;
                if (obj instanceof gi3) {
                    ((gi3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        vd6 vd6Var = this.d;
        vd6Var.b.c(z);
        vd6Var.d.c(z);
        vd6Var.e.c(z);
        vd6Var.f.c(z);
        vd6Var.g.c(z);
        vd6Var.c.c(z);
        vd6Var.a.o(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        lc4 lc4Var = this.c;
        vd6 vd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (lc4Var != null) {
                lc4Var.b();
                l(false);
                lc4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((td6) arrayList2.get(size)).a;
                if (obj instanceof gi3) {
                    ((gi3) obj).a();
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
                    td6 td6Var = new td6(arrayList.size(), it.next(), true);
                    arrayList2.add(td6Var);
                    arrayList.add(td6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            vd6Var.a(size2, false);
            h(false);
            this.a.J0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((td6) arrayList.get(i2)).equals(list.get(i2))) {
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
                    if (((td6) obj2).d.b(0.0f)) {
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
                    td6 td6Var2 = (td6) obj3;
                    if (td6Var2.d.b(0.0f)) {
                        k();
                        td6Var2.d.c = 0.0f;
                        td6Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, td6Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        vd6Var.a(arrayList.size(), true);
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
                td6 td6Var3 = (td6) arrayList2.get(i6);
                Object obj4 = td6Var3.a;
                o8f o8fVar = td6Var3.d;
                o8f o8fVar2 = td6Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (o8fVar2.b(f)) {
                        k();
                        o8fVar2.c = f;
                    }
                    if (td6Var3.b != indexOf) {
                        td6Var3.b = indexOf;
                        z5 = z5 || !td6Var3.h;
                        z6 = true;
                    }
                    if (o8fVar.b(1.0f)) {
                        k();
                        o8fVar.c = 1.0f;
                        td6Var3.h = false;
                        arrayList.add(td6Var3);
                        vd6Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (o8fVar.b(0.0f)) {
                    k();
                    o8fVar.c = 0.0f;
                    td6Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(td6Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, td6Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        q78.d();
                        return;
                    }
                    vd6Var.a(arrayList.size(), true);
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
                            if (((td6) obj6).a == null) {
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
                            if (obj5.equals(((td6) obj7).a)) {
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
                        td6 td6Var4 = new td6(i7, obj5, false);
                        td6Var4.d.c = 1.0f;
                        td6Var4.h = false;
                        arrayList2.add(td6Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, td6Var4);
                        if (binarySearch3 >= 0) {
                            ji6.l("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, td6Var4);
                            vd6Var.a(arrayList.size(), true);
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
            if (lc4Var != null) {
                lc4Var.a(1.0f);
                return;
            }
            return;
        }
        if (lc4Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                td6 td6Var5 = (td6) obj8;
                o8f o8fVar3 = td6Var5.d;
                o8fVar3.b = o8fVar3.a;
                o8f o8fVar4 = td6Var5.c;
                o8fVar4.b = o8fVar4.a;
            }
        }
    }
}
