// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v6g extends t2g {
    public final transient mxd h;
    public final transient Object[] n;
    public final transient boolean r;

    public v6g(mxd mxdVar, Object[] objArr) {
        super((byte) 2);
        this.h = mxdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // dzd
    public final int f(Object[] objArr) {
        fxf fxfVar = this.f;
        if (fxfVar == null) {
            fxfVar = new j6g(this);
            this.f = fxfVar;
        }
        return fxfVar.f(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        fxf fxfVar = this.f;
        if (fxfVar == null) {
            fxfVar = new j6g(this);
            this.f = fxfVar;
        }
        return fxfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
