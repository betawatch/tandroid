// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zih extends vhh {
    public final transient rkg s;
    public final transient Object[] w;
    public final transient int x;

    public zih(rkg rkgVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = rkgVar;
        this.w = objArr;
        this.x = i;
    }

    public final zgh A() {
        return new tih(this);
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
        zgh zghVar = this.n;
        if (zghVar == null) {
            zghVar = A();
            this.n = zghVar;
        }
        return zghVar.listIterator(0);
    }

    @Override // adg
    public final int p(Object[] objArr) {
        zgh zghVar = this.n;
        if (zghVar == null) {
            zghVar = A();
            this.n = zghVar;
        }
        return zghVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
