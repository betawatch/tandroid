// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzd extends cod implements k0e, RandomAccess {
    public final ArrayList b;

    static {
        new zzd(10).a = false;
    }

    public zzd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // cod, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof k0e) {
            collection = ((k0e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // k0e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // cod, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // jyd
    public final jyd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            mc8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new zzd(arrayList2);
    }

    @Override // k0e
    public final k0e g() {
        return this.a ? new ade(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (hee.a.b(r0, 0, r0.length) != false) goto L17;
     */
    @Override // java.util.AbstractList, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof brd) {
            brd brdVar = (brd) obj;
            str = brdVar.size() == 0 ? "" : new String(brdVar.b, brdVar.h(), brdVar.size(), bxd.a);
            int h = brdVar.h();
            if (!hee.a.b(brdVar.b, h, brdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, bxd.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof brd)) {
            return new String((byte[]) remove, bxd.a);
        }
        brd brdVar = (brd) remove;
        return brdVar.size() == 0 ? "" : new String(brdVar.b, brdVar.h(), brdVar.size(), bxd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof brd)) {
            return new String((byte[]) obj2, bxd.a);
        }
        brd brdVar = (brd) obj2;
        return brdVar.size() == 0 ? "" : new String(brdVar.b, brdVar.h(), brdVar.size(), bxd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public zzd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // cod, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
