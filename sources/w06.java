// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w06 extends x06 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ x06 e;

    public w06(x06 x06Var, int i, int i2) {
        this.e = x06Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tjf.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // s06
    public final Object[] h() {
        return this.e.h();
    }

    @Override // x06, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // s06
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // s06
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // x06, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // s06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // x06, java.util.List
    /* renamed from: y */
    public final x06 subList(int i, int i2) {
        tjf.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // x06, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
