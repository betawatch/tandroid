// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xtf extends vpf {
    public final transient kkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public xtf(kkd kkdVar, Object[] objArr) {
        super((byte) 2);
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
        ikf ikfVar = this.f;
        if (ikfVar == null) {
            ikfVar = new ltf(this);
            this.f = ikfVar;
        }
        return ikfVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ikf ikfVar = this.f;
        if (ikfVar == null) {
            ikfVar = new ltf(this);
            this.f = ikfVar;
        }
        return ikfVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
