// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zud extends mqd {
    public final transient Object s;

    public zud(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // mqd
    public final xpd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            dod dodVar = xpd.n;
            if (objArr[i] == null) {
                w3d.j(mk9.k(i, "at index "));
                return null;
            }
        }
        return xpd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // mqd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new gsd(this.s);
    }

    @Override // k7d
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
        return te4.y("[", this.s.toString(), "]");
    }

    @Override // k7d
    public final xcc u() {
        return new gsd(this.s);
    }
}
