// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yu5 extends zu5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ zu5 e;

    public yu5(zu5 zu5Var, int i, int i2) {
        this.e = zu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m7f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // zu5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // tu5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // tu5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // tu5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // zu5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // tu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // zu5, java.util.List
    /* renamed from: x */
    public final zu5 subList(int i, int i2) {
        m7f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // zu5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
