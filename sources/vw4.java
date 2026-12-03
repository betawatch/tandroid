// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class vw4 extends AbstractList implements RandomAccess {
    public final fw4[] a;
    public final yw4 b;

    public vw4(fw4[] fw4VarArr, yw4 yw4Var) {
        this.a = fw4VarArr;
        this.b = yw4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.a(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        fw4 b = obj instanceof ms6 ? this.b.b((ms6) obj) : null;
        if (b == null) {
            return -1;
        }
        c23 c23Var = fw4.k;
        fw4[] fw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(fw4VarArr, b, c23Var);
        if (binarySearch >= 0 && fw4VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < fw4VarArr.length; i++) {
            if (fw4VarArr[i].a == b.a) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
