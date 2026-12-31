// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y3i extends xrh implements n4i, RandomAccess {
    public final ArrayList b;

    static {
        new y3i(10).a = false;
    }

    public y3i(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // xrh, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof n4i) {
            collection = ((n4i) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xrh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // n4i
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // n4i
    public final void f(bwh bwhVar) {
        c();
        this.b.add(bwhVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof bwh)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, p1i.a);
            if (zdi.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        bwh bwhVar = (bwh) obj;
        String str2 = bwhVar.g() == 0 ? "" : new String(bwhVar.b, bwhVar.m(), bwhVar.g(), p1i.a);
        int m = bwhVar.m();
        if (zdi.a.c(m, bwhVar.g() + m, bwhVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // xrh, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof bwh)) {
            return new String((byte[]) remove, p1i.a);
        }
        bwh bwhVar = (bwh) remove;
        return bwhVar.g() == 0 ? "" : new String(bwhVar.b, bwhVar.m(), bwhVar.g(), p1i.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof bwh)) {
            return new String((byte[]) obj2, p1i.a);
        }
        bwh bwhVar = (bwh) obj2;
        return bwhVar.g() == 0 ? "" : new String(bwhVar.b, bwhVar.m(), bwhVar.g(), p1i.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // u2i
    public final u2i zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            h58.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new y3i(arrayList2);
    }

    @Override // n4i
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // n4i
    public final n4i zze() {
        return this.a ? new cdi(this) : this;
    }

    public y3i(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // xrh, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
