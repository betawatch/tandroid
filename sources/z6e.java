// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z6e extends k4e {
    public final transient ryd h;
    public final transient Object[] n;
    public final transient boolean r;

    public z6e(ryd rydVar, Object[] objArr) {
        super((byte) 1);
        this.h = rydVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // i0e
    public final int c(Object[] objArr) {
        v3e v3eVar = this.f;
        if (v3eVar == null) {
            v3eVar = new u6e(this);
            this.f = v3eVar;
        }
        return v3eVar.c(objArr);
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
        v3e v3eVar = this.f;
        if (v3eVar == null) {
            v3eVar = new u6e(this);
            this.f = v3eVar;
        }
        return v3eVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
