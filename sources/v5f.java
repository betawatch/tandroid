// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class v5f extends ute implements k6f, RandomAccess {
    public final ArrayList b;

    static {
        new v5f(10).a = false;
    }

    public v5f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // ute, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof k6f) {
            collection = ((k6f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ute, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // k6f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // k6f
    public final void e(yxe yxeVar) {
        h();
        this.b.add(yxeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof yxe)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, m3f.a);
            if (xff.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        yxe yxeVar = (yxe) obj;
        String str2 = yxeVar.i() == 0 ? "" : new String(yxeVar.b, yxeVar.m(), yxeVar.i(), m3f.a);
        int m = yxeVar.m();
        if (xff.a.c(m, yxeVar.i() + m, yxeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // ute, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof yxe)) {
            return new String((byte[]) remove, m3f.a);
        }
        yxe yxeVar = (yxe) remove;
        return yxeVar.i() == 0 ? "" : new String(yxeVar.b, yxeVar.m(), yxeVar.i(), m3f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof yxe)) {
            return new String((byte[]) obj2, m3f.a);
        }
        yxe yxeVar = (yxe) obj2;
        return yxeVar.i() == 0 ? "" : new String(yxeVar.b, yxeVar.m(), yxeVar.i(), m3f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // q4f
    public final q4f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            fd8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new v5f(arrayList2);
    }

    @Override // k6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // k6f
    public final k6f zze() {
        return this.a ? new aff(this) : this;
    }

    public v5f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // ute, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
