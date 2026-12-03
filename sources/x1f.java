// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class x1f extends wpe implements m2f, RandomAccess {
    public final ArrayList b;

    static {
        new x1f(10).a = false;
    }

    public x1f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // wpe, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof m2f) {
            collection = ((m2f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // wpe, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // m2f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // m2f
    public final void e(aue aueVar) {
        h();
        this.b.add(aueVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof aue)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, oze.a);
            if (zbf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        aue aueVar = (aue) obj;
        String str2 = aueVar.i() == 0 ? "" : new String(aueVar.b, aueVar.m(), aueVar.i(), oze.a);
        int m = aueVar.m();
        if (zbf.a.c(m, aueVar.i() + m, aueVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // wpe, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof aue)) {
            return new String((byte[]) remove, oze.a);
        }
        aue aueVar = (aue) remove;
        return aueVar.i() == 0 ? "" : new String(aueVar.b, aueVar.m(), aueVar.i(), oze.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof aue)) {
            return new String((byte[]) obj2, oze.a);
        }
        aue aueVar = (aue) obj2;
        return aueVar.i() == 0 ? "" : new String(aueVar.b, aueVar.m(), aueVar.i(), oze.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // s0f
    public final s0f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            zf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new x1f(arrayList2);
    }

    @Override // m2f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // m2f
    public final m2f zze() {
        return this.a ? new dbf(this) : this;
    }

    public x1f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // wpe, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
