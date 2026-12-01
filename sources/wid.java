// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wid extends cid {
    public final transient qhd r;
    public final transient Object[] s;
    public final transient int w;

    public wid(qhd qhdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = qhdVar;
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
        chd chdVar = this.n;
        if (chdVar == null) {
            chdVar = new sid(this);
            this.n = chdVar;
        }
        return chdVar.listIterator(0);
    }

    @Override // t9d
    public final int p(Object[] objArr) {
        chd chdVar = this.n;
        if (chdVar == null) {
            chdVar = new sid(this);
            this.n = chdVar;
        }
        return chdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
