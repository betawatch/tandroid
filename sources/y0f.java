// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y0f extends woe implements n1f, RandomAccess {
    public final ArrayList b;

    static {
        new y0f(10).a = false;
    }

    public y0f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // woe, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof n1f) {
            collection = ((n1f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // woe, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // n1f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // n1f
    public final void e(ate ateVar) {
        h();
        this.b.add(ateVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof ate)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, pye.a);
            if (yaf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        ate ateVar = (ate) obj;
        String str2 = ateVar.i() == 0 ? "" : new String(ateVar.b, ateVar.m(), ateVar.i(), pye.a);
        int m = ateVar.m();
        if (yaf.a.c(m, ateVar.i() + m, ateVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // woe, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof ate)) {
            return new String((byte[]) remove, pye.a);
        }
        ate ateVar = (ate) remove;
        return ateVar.i() == 0 ? "" : new String(ateVar.b, ateVar.m(), ateVar.i(), pye.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ate)) {
            return new String((byte[]) obj2, pye.a);
        }
        ate ateVar = (ate) obj2;
        return ateVar.i() == 0 ? "" : new String(ateVar.b, ateVar.m(), ateVar.i(), pye.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // tze
    public final tze zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ze8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new y0f(arrayList2);
    }

    @Override // n1f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // n1f
    public final n1f zze() {
        return this.a ? new caf(this) : this;
    }

    public y0f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // woe, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
