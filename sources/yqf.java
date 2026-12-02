// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yqf extends tof implements RandomAccess, arf {
    public final List b;

    static {
        new yqf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqf(int i) {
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

    @Override // tof, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof arf) {
            collection = ((arf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // arf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // tof, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof fpf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, mqf.a);
            xmd xmdVar = qsf.a;
            int length = bArr.length;
            xmdVar.getClass();
            if (xmd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        fpf fpfVar = (fpf) obj;
        Charset charset = mqf.a;
        if (fpfVar.j() == 0) {
            str = "";
        } else {
            str = new String(fpfVar.b, 0, fpfVar.j(), charset);
        }
        int j = fpfVar.j();
        byte[] bArr2 = fpfVar.b;
        qsf.a.getClass();
        if (xmd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // tof, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof fpf)) {
            return new String((byte[]) remove, mqf.a);
        }
        fpf fpfVar = (fpf) remove;
        Charset charset = mqf.a;
        if (fpfVar.j() == 0) {
            return "";
        }
        return new String(fpfVar.b, 0, fpfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof fpf)) {
            return new String((byte[]) obj2, mqf.a);
        }
        fpf fpfVar = (fpf) obj2;
        Charset charset = mqf.a;
        if (fpfVar.j() == 0) {
            return "";
        }
        return new String(fpfVar.b, 0, fpfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // arf
    public final arf zzd() {
        return this.a ? new msf(this) : this;
    }

    @Override // lqf
    public final lqf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            zf8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new yqf(arrayList);
    }

    @Override // arf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public yqf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public yqf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // tof, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
