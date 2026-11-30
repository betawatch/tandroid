// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zc9 extends sq5 {
    public final /* synthetic */ ad9 c;

    public zc9(ad9 ad9Var) {
        this.c = ad9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ad9 ad9Var = this.c;
        u0f.j(i, ad9Var.h);
        Object[] objArr = ad9Var.e;
        int i2 = i << 1;
        boolean z = ad9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // mq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
