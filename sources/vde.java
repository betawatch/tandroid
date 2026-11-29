// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vde extends rce {
    public final transient hfd s;
    public final transient Object[] w;
    public final transient int x;

    public vde(hfd hfdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = hfdVar;
        this.w = objArr;
        this.x = i;
    }

    public final vbe A() {
        return new pde(this);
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
        vbe vbeVar = this.n;
        if (vbeVar == null) {
            vbeVar = A();
            this.n = vbeVar;
        }
        return vbeVar.listIterator(0);
    }

    @Override // k7d
    public final int p(Object[] objArr) {
        vbe vbeVar = this.n;
        if (vbeVar == null) {
            vbeVar = A();
            this.n = vbeVar;
        }
        return vbeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
