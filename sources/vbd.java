// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
