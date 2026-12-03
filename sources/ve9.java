// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ve9 extends ws5 {
    public final transient os5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ve9(os5 os5Var, Object[] objArr, int i, int i2) {
        this.d = os5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // es5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // es5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // es5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vfc iterator() {
        return h().listIterator(0);
    }

    @Override // ws5
    public final ks5 r() {
        return new ue9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
