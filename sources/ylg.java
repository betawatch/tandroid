// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ylg extends dlg {
    public final transient rkg r;
    public final transient Object[] s;
    public final transient int w;

    public ylg(rkg rkgVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = rkgVar;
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
        dkg dkgVar = this.n;
        if (dkgVar == null) {
            dkgVar = new ulg(this);
            this.n = dkgVar;
        }
        return dkgVar.listIterator(0);
    }

    @Override // adg
    public final int p(Object[] objArr) {
        dkg dkgVar = this.n;
        if (dkgVar == null) {
            dkgVar = new ulg(this);
            this.n = dkgVar;
        }
        return dkgVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
