// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class x1e extends zpd implements i2e, RandomAccess {
    public final ArrayList b;

    static {
        new x1e(10).a = false;
    }

    public x1e(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // zpd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof i2e) {
            collection = ((i2e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // i2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // zpd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // g0e
    public final g0e f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            jd8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new x1e(arrayList2);
    }

    @Override // i2e
    public final i2e g() {
        return this.a ? new xee(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (ege.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof ysd) {
            ysd ysdVar = (ysd) obj;
            str = ysdVar.size() == 0 ? "" : new String(ysdVar.b, ysdVar.h(), ysdVar.size(), yyd.a);
            int h = ysdVar.h();
            if (!ege.a.b(ysdVar.b, h, ysdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, yyd.a);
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
        if (!(remove instanceof ysd)) {
            return new String((byte[]) remove, yyd.a);
        }
        ysd ysdVar = (ysd) remove;
        return ysdVar.size() == 0 ? "" : new String(ysdVar.b, ysdVar.h(), ysdVar.size(), yyd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ysd)) {
            return new String((byte[]) obj2, yyd.a);
        }
        ysd ysdVar = (ysd) obj2;
        return ysdVar.size() == 0 ? "" : new String(ysdVar.b, ysdVar.h(), ysdVar.size(), yyd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public x1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // zpd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
