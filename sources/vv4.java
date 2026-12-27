// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vv4 extends wv4 {
    public final /* synthetic */ Iterable[] a;

    public vv4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        uv4 uv4Var = new uv4(this, this.a.length);
        h76 h76Var = new h76();
        h76Var.b = g76.e;
        h76Var.c = uv4Var;
        return h76Var;
    }
}
