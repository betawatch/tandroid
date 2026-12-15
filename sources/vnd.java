// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vnd extends bnd {
    public final transient pmd r;
    public final transient Object[] s;
    public final transient int w;

    public vnd(pmd pmdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = pmdVar;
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
        bmd bmdVar = this.n;
        if (bmdVar == null) {
            bmdVar = new rnd(this);
            this.n = bmdVar;
        }
        return bmdVar.listIterator(0);
    }

    @Override // red
    public final int p(Object[] objArr) {
        bmd bmdVar = this.n;
        if (bmdVar == null) {
            bmdVar = new rnd(this);
            this.n = bmdVar;
        }
        return bmdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
