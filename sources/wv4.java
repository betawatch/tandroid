// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wv4 extends xv4 {
    public final /* synthetic */ Iterable[] a;

    public wv4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        vv4 vv4Var = new vv4(this, this.a.length);
        j76 j76Var = new j76();
        j76Var.b = i76.e;
        j76Var.c = vv4Var;
        return j76Var;
    }
}
