// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class vee extends x2e implements gfe, RandomAccess {
    public final ArrayList b;

    static {
        new vee(10).a = false;
    }

    public vee(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // x2e, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof gfe) {
            collection = ((gfe) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // x2e, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // gfe
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (bte.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof v5e) {
            v5e v5eVar = (v5e) obj;
            str = v5eVar.size() == 0 ? "" : new String(v5eVar.b, v5eVar.c(), v5eVar.size(), vbe.a);
            int c = v5eVar.c();
            if (!bte.a.b(v5eVar.b, c, v5eVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, vbe.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // dde
    public final dde i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            qf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new vee(arrayList2);
    }

    @Override // gfe
    public final gfe j() {
        return this.a ? new ure(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof v5e)) {
            return new String((byte[]) remove, vbe.a);
        }
        v5e v5eVar = (v5e) remove;
        return v5eVar.size() == 0 ? "" : new String(v5eVar.b, v5eVar.c(), v5eVar.size(), vbe.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof v5e)) {
            return new String((byte[]) obj2, vbe.a);
        }
        v5e v5eVar = (v5e) obj2;
        return v5eVar.size() == 0 ? "" : new String(v5eVar.b, v5eVar.c(), v5eVar.size(), vbe.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public vee(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // x2e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
