// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wt2 implements vba {
    public final AtomicReference a;

    public wt2(eca ecaVar) {
        this.a = new AtomicReference(ecaVar);
    }

    @Override // vba
    public final Iterator iterator() {
        vba vbaVar = (vba) this.a.getAndSet(null);
        if (vbaVar != null) {
            return vbaVar.iterator();
        }
        une.b("This sequence can be consumed only once.");
        return null;
    }
}
