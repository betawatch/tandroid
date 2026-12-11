// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vwd extends cwd {
    public final /* synthetic */ dxd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vwd(dxd dxdVar) {
        super((byte) 4);
        this.s = dxdVar;
    }

    @Override // cwd
    public final nvd B() {
        return new pwd(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.s.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // cwd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return zef.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // zcd
    public final bic u() {
        return A().listIterator(0);
    }
}
