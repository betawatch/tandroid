// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vu4 extends AbstractList implements RandomAccess {
    public final fu4[] a;
    public final kg4 b;

    public vu4(fu4[] fu4VarArr, kg4 kg4Var) {
        this.a = fu4VarArr;
        this.b = kg4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.b0(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        fu4 c0 = obj instanceof vp6 ? this.b.c0((vp6) obj) : null;
        if (c0 == null) {
            return -1;
        }
        mz2 mz2Var = fu4.k;
        fu4[] fu4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(fu4VarArr, c0, mz2Var);
        if (binarySearch >= 0 && fu4VarArr[binarySearch] == c0) {
            return binarySearch;
        }
        for (int i = 0; i < fu4VarArr.length; i++) {
            if (fu4VarArr[i].a == c0.a) {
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
