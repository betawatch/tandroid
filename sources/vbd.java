// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vbd extends l9f {
    public final WeakReference a;

    public vbd(wbd wbdVar) {
        this.a = new WeakReference(wbdVar);
    }

    @Override // l9f
    public final void a() {
        wbd wbdVar = (wbd) this.a.get();
        if (wbdVar == null) {
            return;
        }
        wbdVar.g();
    }
}
