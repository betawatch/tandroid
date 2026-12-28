// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y7h extends u6h {
    public final transient o9g s;
    public final transient Object[] w;
    public final transient int x;

    public y7h(o9g o9gVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = o9gVar;
        this.w = objArr;
        this.x = i;
    }

    public final y5h A() {
        return new s7h(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        y5h y5hVar = this.n;
        if (y5hVar == null) {
            y5hVar = A();
            this.n = y5hVar;
        }
        return y5hVar.listIterator(0);
    }

    @Override // u1g
    public final int p(Object[] objArr) {
        y5h y5hVar = this.n;
        if (y5hVar == null) {
            y5hVar = A();
            this.n = y5hVar;
        }
        return y5hVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
