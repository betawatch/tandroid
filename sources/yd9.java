// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yd9 extends hs5 {
    public final transient zr5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public yd9(zr5 zr5Var, Object[] objArr, int i, int i2) {
        this.d = zr5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // rr5, java.util.AbstractCollection, java.util.Collection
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

    @Override // rr5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // rr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final vgf iterator() {
        return c().listIterator(0);
    }

    @Override // hs5
    public final vr5 r() {
        return new xd9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
