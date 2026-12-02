// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xid extends did {
    public final transient rhd r;
    public final transient Object[] s;
    public final transient int w;

    public xid(rhd rhdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = rhdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        dhd dhdVar = this.n;
        if (dhdVar == null) {
            dhdVar = new tid(this);
            this.n = dhdVar;
        }
        return dhdVar.listIterator(0);
    }

    @Override // u9d
    public final int p(Object[] objArr) {
        dhd dhdVar = this.n;
        if (dhdVar == null) {
            dhdVar = new tid(this);
            this.n = dhdVar;
        }
        return dhdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
