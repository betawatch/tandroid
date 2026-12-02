// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ve9 extends vs5 {
    public final transient ns5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ve9(ns5 ns5Var, Object[] objArr, int i, int i2) {
        this.d = ns5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // ds5, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // ds5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ds5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vfc iterator() {
        return h().listIterator(0);
    }

    @Override // vs5
    public final js5 r() {
        return new ue9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
