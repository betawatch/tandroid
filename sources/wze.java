// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wze extends une implements l0f, RandomAccess {
    public final ArrayList b;

    static {
        new wze(10).a = false;
    }

    public wze(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // une, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof l0f) {
            collection = ((l0f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // une, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // l0f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // l0f
    public final void e(yre yreVar) {
        h();
        this.b.add(yreVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof yre)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, nxe.a);
            if (w9f.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        yre yreVar = (yre) obj;
        String str2 = yreVar.i() == 0 ? "" : new String(yreVar.b, yreVar.m(), yreVar.i(), nxe.a);
        int m = yreVar.m();
        if (w9f.a.c(m, yreVar.i() + m, yreVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // une, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof yre)) {
            return new String((byte[]) remove, nxe.a);
        }
        yre yreVar = (yre) remove;
        return yreVar.i() == 0 ? "" : new String(yreVar.b, yreVar.m(), yreVar.i(), nxe.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof yre)) {
            return new String((byte[]) obj2, nxe.a);
        }
        yre yreVar = (yre) obj2;
        return yreVar.i() == 0 ? "" : new String(yreVar.b, yreVar.m(), yreVar.i(), nxe.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // rye
    public final rye zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            vd8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new wze(arrayList2);
    }

    @Override // l0f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // l0f
    public final l0f zze() {
        return this.a ? new a9f(this) : this;
    }

    public wze(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // une, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
