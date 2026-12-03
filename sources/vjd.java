// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vjd extends bjd {
    public final transient pid r;
    public final transient Object[] s;
    public final transient int w;

    public vjd(pid pidVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = pidVar;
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
        bid bidVar = this.n;
        if (bidVar == null) {
            bidVar = new rjd(this);
            this.n = bidVar;
        }
        return bidVar.listIterator(0);
    }

    @Override // sad
    public final int p(Object[] objArr) {
        bid bidVar = this.n;
        if (bidVar == null) {
            bidVar = new rjd(this);
            this.n = bidVar;
        }
        return bidVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
