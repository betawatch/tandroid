// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class z0f extends xoe implements o1f, RandomAccess {
    public final ArrayList b;

    static {
        new z0f(10).a = false;
    }

    public z0f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // xoe, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof o1f) {
            collection = ((o1f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xoe, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // o1f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // o1f
    public final void e(bte bteVar) {
        h();
        this.b.add(bteVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof bte)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, qye.a);
            if (zaf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        bte bteVar = (bte) obj;
        String str2 = bteVar.i() == 0 ? "" : new String(bteVar.b, bteVar.m(), bteVar.i(), qye.a);
        int m = bteVar.m();
        if (zaf.a.c(m, bteVar.i() + m, bteVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // xoe, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof bte)) {
            return new String((byte[]) remove, qye.a);
        }
        bte bteVar = (bte) remove;
        return bteVar.i() == 0 ? "" : new String(bteVar.b, bteVar.m(), bteVar.i(), qye.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof bte)) {
            return new String((byte[]) obj2, qye.a);
        }
        bte bteVar = (bte) obj2;
        return bteVar.i() == 0 ? "" : new String(bteVar.b, bteVar.m(), bteVar.i(), qye.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // uze
    public final uze zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            af8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new z0f(arrayList2);
    }

    @Override // o1f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // o1f
    public final o1f zze() {
        return this.a ? new daf(this) : this;
    }

    public z0f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // xoe, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
