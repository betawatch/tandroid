// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
