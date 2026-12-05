// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yzd extends lvd {
    public final transient Object s;

    public yzd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // lvd
    public final wud A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            ctd ctdVar = wud.n;
            if (objArr[i] == null) {
                b8d.i(io9.j(i, "at index "));
                return null;
            }
        }
        return wud.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // lvd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new fxd(this.s);
    }

    @Override // hcd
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
        return wx6.o("[", this.s.toString(), "]");
    }

    @Override // hcd
    public final khc u() {
        return new fxd(this.s);
    }
}
