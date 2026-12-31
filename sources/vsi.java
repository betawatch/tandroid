// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vsi extends qqi implements RandomAccess, xsi {
    public final List b;

    static {
        new vsi();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsi(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // qqi, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof xsi) {
            collection = ((xsi) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xsi
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // qqi, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof cri)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, jsi.a);
            ojf ojfVar = nui.a;
            int length = bArr.length;
            ojfVar.getClass();
            if (ojf.a(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        cri criVar = (cri) obj;
        Charset charset = jsi.a;
        if (criVar.h() == 0) {
            str = "";
        } else {
            str = new String(criVar.b, 0, criVar.h(), charset);
        }
        int h = criVar.h();
        byte[] bArr2 = criVar.b;
        nui.a.getClass();
        if (ojf.a(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // qqi, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof cri)) {
            return new String((byte[]) remove, jsi.a);
        }
        cri criVar = (cri) remove;
        Charset charset = jsi.a;
        if (criVar.h() == 0) {
            return "";
        }
        return new String(criVar.b, 0, criVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof cri)) {
            return new String((byte[]) obj2, jsi.a);
        }
        cri criVar = (cri) obj2;
        Charset charset = jsi.a;
        if (criVar.h() == 0) {
            return "";
        }
        return new String(criVar.b, 0, criVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // xsi
    public final xsi zzd() {
        return this.a ? new jui(this) : this;
    }

    @Override // isi
    public final isi zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            h58.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new vsi(arrayList);
    }

    @Override // xsi
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public vsi(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public vsi() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // qqi, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
