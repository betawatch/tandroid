// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class w1f extends vpe implements l2f, RandomAccess {
    public final ArrayList b;

    static {
        new w1f(10).a = false;
    }

    public w1f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // vpe, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof l2f) {
            collection = ((l2f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // vpe, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // l2f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // l2f
    public final void e(zte zteVar) {
        h();
        this.b.add(zteVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof zte)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, nze.a);
            if (ybf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        zte zteVar = (zte) obj;
        String str2 = zteVar.i() == 0 ? "" : new String(zteVar.b, zteVar.m(), zteVar.i(), nze.a);
        int m = zteVar.m();
        if (ybf.a.c(m, zteVar.i() + m, zteVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // vpe, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof zte)) {
            return new String((byte[]) remove, nze.a);
        }
        zte zteVar = (zte) remove;
        return zteVar.i() == 0 ? "" : new String(zteVar.b, zteVar.m(), zteVar.i(), nze.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof zte)) {
            return new String((byte[]) obj2, nze.a);
        }
        zte zteVar = (zte) obj2;
        return zteVar.i() == 0 ? "" : new String(zteVar.b, zteVar.m(), zteVar.i(), nze.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // r0f
    public final r0f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            zf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new w1f(arrayList2);
    }

    @Override // l2f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // l2f
    public final l2f zze() {
        return this.a ? new cbf(this) : this;
    }

    public w1f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // vpe, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
