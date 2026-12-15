// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wuf extends rsf implements RandomAccess, yuf {
    public final List b;

    static {
        new wuf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wuf(int i) {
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

    @Override // rsf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof yuf) {
            collection = ((yuf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // yuf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // rsf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof dtf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, kuf.a);
            vqd vqdVar = owf.a;
            int length = bArr.length;
            vqdVar.getClass();
            if (vqd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        dtf dtfVar = (dtf) obj;
        Charset charset = kuf.a;
        if (dtfVar.j() == 0) {
            str = "";
        } else {
            str = new String(dtfVar.b, 0, dtfVar.j(), charset);
        }
        int j = dtfVar.j();
        byte[] bArr2 = dtfVar.b;
        owf.a.getClass();
        if (vqd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // rsf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof dtf)) {
            return new String((byte[]) remove, kuf.a);
        }
        dtf dtfVar = (dtf) remove;
        Charset charset = kuf.a;
        if (dtfVar.j() == 0) {
            return "";
        }
        return new String(dtfVar.b, 0, dtfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof dtf)) {
            return new String((byte[]) obj2, kuf.a);
        }
        dtf dtfVar = (dtf) obj2;
        Charset charset = kuf.a;
        if (dtfVar.j() == 0) {
            return "";
        }
        return new String(dtfVar.b, 0, dtfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // yuf
    public final yuf zzd() {
        return this.a ? new kwf(this) : this;
    }

    @Override // juf
    public final juf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            fd8.h();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new wuf(arrayList);
    }

    @Override // yuf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public wuf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public wuf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // rsf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
