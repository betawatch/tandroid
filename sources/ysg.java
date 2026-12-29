// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ysg extends mog {
    public final transient Object s;

    public ysg(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // mog
    public final xng A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            dmg dmgVar = xng.n;
            if (objArr[i] == null) {
                i3g.j(mob.j(i, "at index "));
                return null;
            }
        }
        return xng.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // mog, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new gqg(this.s);
    }

    @Override // o5g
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
        return zt6.o("[", this.s.toString(), "]");
    }

    @Override // o5g
    public final s8f u() {
        return new gqg(this.s);
    }
}
