// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zsg extends kqg {
    public final transient rkg h;
    public final transient Object[] n;
    public final transient boolean r;

    public zsg(rkg rkgVar, Object[] objArr) {
        super((byte) 1);
        this.h = rkgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // kmg
    public final int c(Object[] objArr) {
        xpg xpgVar = this.f;
        if (xpgVar == null) {
            xpgVar = new usg(this);
            this.f = xpgVar;
        }
        return xpgVar.c(objArr);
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
        xpg xpgVar = this.f;
        if (xpgVar == null) {
            xpgVar = new usg(this);
            this.f = xpgVar;
        }
        return xpgVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
