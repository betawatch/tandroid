// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w5g extends emf {
    public static final w5g c;
    public final ArrayList b;

    static {
        w5g w5gVar = new w5g(new ArrayList(10));
        c = w5gVar;
        w5gVar.a = false;
    }

    public w5g(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override // lwf
    public final lwf i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            lf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new w5g(arrayList2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }
}
