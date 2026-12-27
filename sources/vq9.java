// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vq9 extends f16 {
    public final transient x06 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public vq9(x06 x06Var, Object[] objArr, int i, int i2) {
        this.d = x06Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // o06, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // o06
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // o06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final jee iterator() {
        return c().listIterator(0);
    }

    @Override // f16
    public final t06 r() {
        return new uq9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
