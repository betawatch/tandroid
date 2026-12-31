// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xd9 extends vr5 {
    public final /* synthetic */ yd9 c;

    public xd9(yd9 yd9Var) {
        this.c = yd9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yd9 yd9Var = this.c;
        a7i.j(i, yd9Var.h);
        Object[] objArr = yd9Var.e;
        int i2 = i << 1;
        boolean z = yd9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // rr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
