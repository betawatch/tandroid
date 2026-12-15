// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class z1e extends bqd implements k2e, RandomAccess {
    public final ArrayList b;

    static {
        new z1e(10).a = false;
    }

    public z1e(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // bqd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof k2e) {
            collection = ((k2e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // k2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // bqd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // i0e
    public final i0e f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ld8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new z1e(arrayList2);
    }

    @Override // k2e
    public final k2e g() {
        return this.a ? new zee(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (gge.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof atd) {
            atd atdVar = (atd) obj;
            str = atdVar.size() == 0 ? "" : new String(atdVar.b, atdVar.h(), atdVar.size(), azd.a);
            int h = atdVar.h();
            if (!gge.a.b(atdVar.b, h, atdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, azd.a);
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
        if (!(remove instanceof atd)) {
            return new String((byte[]) remove, azd.a);
        }
        atd atdVar = (atd) remove;
        return atdVar.size() == 0 ? "" : new String(atdVar.b, atdVar.h(), atdVar.size(), azd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof atd)) {
            return new String((byte[]) obj2, azd.a);
        }
        atd atdVar = (atd) obj2;
        return atdVar.size() == 0 ? "" : new String(atdVar.b, atdVar.h(), atdVar.size(), azd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public z1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // bqd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
