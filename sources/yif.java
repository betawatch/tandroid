// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yif extends eif {
    public final transient shf r;
    public final transient Object[] s;
    public final transient int w;

    public yif(shf shfVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = shfVar;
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
        ehf ehfVar = this.n;
        if (ehfVar == null) {
            ehfVar = new uif(this);
            this.n = ehfVar;
        }
        return ehfVar.listIterator(0);
    }

    @Override // v9f
    public final int p(Object[] objArr) {
        ehf ehfVar = this.n;
        if (ehfVar == null) {
            ehfVar = new uif(this);
            this.n = ehfVar;
        }
        return ehfVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
