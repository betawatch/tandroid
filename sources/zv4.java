// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zv4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final kv4[] b;
    public final eo3 c;

    public zv4(List list, kv4[] kv4VarArr, eo3 eo3Var) {
        this.a = list.toArray();
        this.b = kv4VarArr;
        this.c = eo3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr = this.a;
        if (i < objArr.length) {
            return objArr[i];
        }
        return this.c.B(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof rr6)) {
                    return -1;
                }
                kv4 J = this.c.J((rr6) obj);
                kv4[] kv4VarArr = this.b;
                if (J != null && (binarySearch = Arrays.binarySearch(kv4VarArr, J, kv4.k)) >= 0 && kv4VarArr[binarySearch] == J) {
                    return objArr.length + binarySearch;
                }
                if (J == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < kv4VarArr.length; i2++) {
                    if (kv4VarArr[i2].a == J.a) {
                        return objArr.length + i2;
                    }
                }
                return -1;
            }
            if (objArr[i] == obj) {
                return i;
            }
            i++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length + this.b.length;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryPhotoList[");
        sb.append(this.a.length);
        sb.append(" + ");
        return nm9.k(sb, this.b.length, "]");
    }
}
