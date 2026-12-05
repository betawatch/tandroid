// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zf9 extends rs5 {
    public final /* synthetic */ ag9 c;

    public zf9(ag9 ag9Var) {
        this.c = ag9Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ag9 ag9Var = this.c;
        q4f.j(i, ag9Var.h);
        Object[] objArr = ag9Var.e;
        int i2 = i << 1;
        boolean z = ag9Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // ls5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
