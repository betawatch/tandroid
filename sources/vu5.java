// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vu5 extends wu5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ wu5 e;

    public vu5(wu5 wu5Var, int i, int i2) {
        this.e = wu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a7f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // wu5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // qu5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // qu5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // qu5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // wu5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // qu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // wu5, java.util.List
    /* renamed from: x */
    public final wu5 subList(int i, int i2) {
        a7f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // wu5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
