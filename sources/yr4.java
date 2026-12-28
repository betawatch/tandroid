// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yr4 extends zr4 {
    public final /* synthetic */ Iterable[] a;

    public yr4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        xr4 xr4Var = new xr4(this, this.a.length);
        r16 r16Var = new r16();
        r16Var.b = q16.e;
        r16Var.c = xr4Var;
        return r16Var;
    }
}
