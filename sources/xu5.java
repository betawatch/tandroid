// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xu5 extends yu5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ yu5 e;

    public xu5(yu5 yu5Var, int i, int i2) {
        this.e = yu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        k7f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // yu5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // su5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // su5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // su5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // yu5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // su5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // yu5, java.util.List
    /* renamed from: x */
    public final yu5 subList(int i, int i2) {
        k7f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // yu5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
