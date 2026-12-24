// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xzf extends vvf {
    public final transient kqd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xzf(kqd kqdVar, Object[] objArr) {
        super((byte) 2);
        this.h = kqdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // dsd
    public final int c(Object[] objArr) {
        hqf hqfVar = this.f;
        if (hqfVar == null) {
            hqfVar = new lzf(this);
            this.f = hqfVar;
        }
        return hqfVar.c(objArr);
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
        hqf hqfVar = this.f;
        if (hqfVar == null) {
            hqfVar = new lzf(this);
            this.f = hqfVar;
        }
        return hqfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
