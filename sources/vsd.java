// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vsd extends gqd {
    public final transient kkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public vsd(kkd kkdVar, Object[] objArr) {
        super((byte) 1);
        this.h = kkdVar;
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

    @Override // dmd
    public final int h(Object[] objArr) {
        tpd tpdVar = this.f;
        if (tpdVar == null) {
            tpdVar = new rsd(this);
            this.f = tpdVar;
        }
        return tpdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        tpd tpdVar = this.f;
        if (tpdVar == null) {
            tpdVar = new rsd(this);
            this.f = tpdVar;
        }
        return tpdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
