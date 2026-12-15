// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yud extends ksd {
    public final transient pmd h;
    public final transient Object[] n;
    public final transient boolean r;

    public yud(pmd pmdVar, Object[] objArr) {
        super((byte) 1);
        this.h = pmdVar;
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

    @Override // hod
    public final int h(Object[] objArr) {
        xrd xrdVar = this.f;
        if (xrdVar == null) {
            xrdVar = new uud(this);
            this.f = xrdVar;
        }
        return xrdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        xrd xrdVar = this.f;
        if (xrdVar == null) {
            xrdVar = new uud(this);
            this.f = xrdVar;
        }
        return xrdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
