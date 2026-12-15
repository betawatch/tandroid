// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final ix4[] b;
    public final pd3 c;

    public zx4(List list, ix4[] ix4VarArr, pd3 pd3Var) {
        this.a = list.toArray();
        this.b = ix4VarArr;
        this.c = pd3Var;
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
                if (!(obj instanceof qu6)) {
                    return -1;
                }
                ix4 G = this.c.G((qu6) obj);
                ix4[] ix4VarArr = this.b;
                if (G != null && (binarySearch = Arrays.binarySearch(ix4VarArr, G, ix4.k)) >= 0 && ix4VarArr[binarySearch] == G) {
                    return objArr.length + binarySearch;
                }
                if (G == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < ix4VarArr.length; i2++) {
                    if (ix4VarArr[i2].a == G.a) {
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
        return ms9.k(sb, this.b.length, "]");
    }
}
