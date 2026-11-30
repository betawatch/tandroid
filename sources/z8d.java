// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z8d extends n6f {
    public final WeakReference a;

    public z8d(a9d a9dVar) {
        this.a = new WeakReference(a9dVar);
    }

    @Override // n6f
    public final void a() {
        a9d a9dVar = (a9d) this.a.get();
        if (a9dVar == null) {
            return;
        }
        a9dVar.g();
    }
}
