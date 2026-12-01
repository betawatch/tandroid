// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xpf extends snf implements RandomAccess, zpf {
    public final List b;

    static {
        new xpf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpf(int i) {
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

    @Override // snf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof zpf) {
            collection = ((zpf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // zpf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // snf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof eof)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, lpf.a);
            wld wldVar = prf.a;
            int length = bArr.length;
            wldVar.getClass();
            if (wld.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        eof eofVar = (eof) obj;
        Charset charset = lpf.a;
        if (eofVar.j() == 0) {
            str = "";
        } else {
            str = new String(eofVar.b, 0, eofVar.j(), charset);
        }
        int j = eofVar.j();
        byte[] bArr2 = eofVar.b;
        prf.a.getClass();
        if (wld.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // snf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof eof)) {
            return new String((byte[]) remove, lpf.a);
        }
        eof eofVar = (eof) remove;
        Charset charset = lpf.a;
        if (eofVar.j() == 0) {
            return "";
        }
        return new String(eofVar.b, 0, eofVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof eof)) {
            return new String((byte[]) obj2, lpf.a);
        }
        eof eofVar = (eof) obj2;
        Charset charset = lpf.a;
        if (eofVar.j() == 0) {
            return "";
        }
        return new String(eofVar.b, 0, eofVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // zpf
    public final zpf zzd() {
        return this.a ? new lrf(this) : this;
    }

    @Override // kpf
    public final kpf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            ze8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new xpf(arrayList);
    }

    @Override // zpf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public xpf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public xpf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // snf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
