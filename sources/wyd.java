// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wyd extends hwd {
    public final transient kqd h;
    public final transient Object[] n;
    public final transient boolean r;

    public wyd(kqd kqdVar, Object[] objArr) {
        super((byte) 1);
        this.h = kqdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // dsd
    public final int c(Object[] objArr) {
        tvd tvdVar = this.f;
        if (tvdVar == null) {
            tvdVar = new ryd(this);
            this.f = tvdVar;
        }
        return tvdVar.c(objArr);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        tvd tvdVar = this.f;
        if (tvdVar == null) {
            tvdVar = new ryd(this);
            this.f = tvdVar;
        }
        return tvdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
