// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wsd extends prf {
    public final WeakReference a;

    public wsd(xsd xsdVar) {
        this.a = new WeakReference(xsdVar);
    }

    @Override // prf
    public final void a() {
        xsd xsdVar = (xsd) this.a.get();
        if (xsdVar == null) {
            return;
        }
        xsdVar.h();
    }
}
