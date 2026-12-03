// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xqf extends sof implements RandomAccess, zqf {
    public final List b;

    static {
        new xqf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqf(int i) {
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

    @Override // sof, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof zqf) {
            collection = ((zqf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // zqf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // sof, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof epf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, lqf.a);
            wmd wmdVar = psf.a;
            int length = bArr.length;
            wmdVar.getClass();
            if (wmd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        epf epfVar = (epf) obj;
        Charset charset = lqf.a;
        if (epfVar.j() == 0) {
            str = "";
        } else {
            str = new String(epfVar.b, 0, epfVar.j(), charset);
        }
        int j = epfVar.j();
        byte[] bArr2 = epfVar.b;
        psf.a.getClass();
        if (wmd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // sof, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof epf)) {
            return new String((byte[]) remove, lqf.a);
        }
        epf epfVar = (epf) remove;
        Charset charset = lqf.a;
        if (epfVar.j() == 0) {
            return "";
        }
        return new String(epfVar.b, 0, epfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof epf)) {
            return new String((byte[]) obj2, lqf.a);
        }
        epf epfVar = (epf) obj2;
        Charset charset = lqf.a;
        if (epfVar.j() == 0) {
            return "";
        }
        return new String(epfVar.b, 0, epfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // zqf
    public final zqf zzd() {
        return this.a ? new lsf(this) : this;
    }

    @Override // kqf
    public final kqf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            zf8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new xqf(arrayList);
    }

    @Override // zqf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public xqf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public xqf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // sof, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
