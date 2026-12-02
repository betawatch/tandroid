// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ypf extends tnf implements RandomAccess, aqf {
    public final List b;

    static {
        new ypf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // tnf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof aqf) {
            collection = ((aqf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // aqf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // tnf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof fof)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, mpf.a);
            xld xldVar = qrf.a;
            int length = bArr.length;
            xldVar.getClass();
            if (xld.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        fof fofVar = (fof) obj;
        Charset charset = mpf.a;
        if (fofVar.j() == 0) {
            str = "";
        } else {
            str = new String(fofVar.b, 0, fofVar.j(), charset);
        }
        int j = fofVar.j();
        byte[] bArr2 = fofVar.b;
        qrf.a.getClass();
        if (xld.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // tnf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof fof)) {
            return new String((byte[]) remove, mpf.a);
        }
        fof fofVar = (fof) remove;
        Charset charset = mpf.a;
        if (fofVar.j() == 0) {
            return "";
        }
        return new String(fofVar.b, 0, fofVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof fof)) {
            return new String((byte[]) obj2, mpf.a);
        }
        fof fofVar = (fof) obj2;
        Charset charset = mpf.a;
        if (fofVar.j() == 0) {
            return "";
        }
        return new String(fofVar.b, 0, fofVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // aqf
    public final aqf zzd() {
        return this.a ? new mrf(this) : this;
    }

    @Override // lpf
    public final lpf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            af8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new ypf(arrayList);
    }

    @Override // aqf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public ypf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public ypf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // tnf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
