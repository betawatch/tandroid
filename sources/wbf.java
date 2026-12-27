// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wbf extends uah {
    public final WeakReference a;

    public wbf(xbf xbfVar) {
        this.a = new WeakReference(xbfVar);
    }

    @Override // uah
    public final void a() {
        xbf xbfVar = (xbf) this.a.get();
        if (xbfVar == null) {
            return;
        }
        xbfVar.h();
    }
}
