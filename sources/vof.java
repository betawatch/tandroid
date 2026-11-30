// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vof extends qmf implements RandomAccess, xof {
    public final List b;

    static {
        new vof();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vof(int i) {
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

    @Override // qmf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof xof) {
            collection = ((xof) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xof
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // qmf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof cnf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, jof.a);
            tkd tkdVar = nqf.a;
            int length = bArr.length;
            tkdVar.getClass();
            if (tkd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        cnf cnfVar = (cnf) obj;
        Charset charset = jof.a;
        if (cnfVar.j() == 0) {
            str = "";
        } else {
            str = new String(cnfVar.b, 0, cnfVar.j(), charset);
        }
        int j = cnfVar.j();
        byte[] bArr2 = cnfVar.b;
        nqf.a.getClass();
        if (tkd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // qmf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof cnf)) {
            return new String((byte[]) remove, jof.a);
        }
        cnf cnfVar = (cnf) remove;
        Charset charset = jof.a;
        if (cnfVar.j() == 0) {
            return "";
        }
        return new String(cnfVar.b, 0, cnfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof cnf)) {
            return new String((byte[]) obj2, jof.a);
        }
        cnf cnfVar = (cnf) obj2;
        Charset charset = jof.a;
        if (cnfVar.j() == 0) {
            return "";
        }
        return new String(cnfVar.b, 0, cnfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // xof
    public final xof zzd() {
        return this.a ? new jqf(this) : this;
    }

    @Override // iof
    public final iof zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            vd8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new vof(arrayList);
    }

    @Override // xof
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public vof(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public vof() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // qmf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
