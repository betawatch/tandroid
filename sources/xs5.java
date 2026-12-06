// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xs5 extends ys5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ ys5 e;

    public xs5(ys5 ys5Var, int i, int i2) {
        this.e = ys5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u4f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ys5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ss5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // ss5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // ss5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // ys5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ss5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // ys5, java.util.List
    /* renamed from: x */
    public final ys5 subList(int i, int i2) {
        u4f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // ys5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
