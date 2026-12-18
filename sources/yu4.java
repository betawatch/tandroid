// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yu4 extends zu4 {
    public final /* synthetic */ Iterable[] a;

    public yu4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        xu4 xu4Var = new xu4(this, this.a.length);
        j66 j66Var = new j66();
        j66Var.b = i66.e;
        j66Var.c = xu4Var;
        return j66Var;
    }
}
