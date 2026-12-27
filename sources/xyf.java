// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xyf extends luf {
    public final transient Object s;

    public xyf(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // luf
    public final vtf A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            bsf bsfVar = vtf.n;
            if (objArr[i] == null) {
                yaf.i(ayb.i(i, "at index "));
                return null;
            }
        }
        return vtf.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // luf, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new fwf(this.s);
    }

    @Override // kbf
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return qz6.n("[", this.s.toString(), "]");
    }

    @Override // kbf
    public final jee u() {
        return new fwf(this.s);
    }
}
