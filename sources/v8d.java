// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v8d extends n8d {
    public final WeakReference c;

    public v8d(x8d x8dVar) {
        super((byte) 1);
        this.c = new WeakReference(x8dVar);
    }

    @Override // n8d
    public final void U(qad qadVar) {
        x8d x8dVar = (x8d) this.c.get();
        if (x8dVar == null) {
            return;
        }
        t8d t8dVar = new t8d(this, x8dVar, x8dVar, qadVar);
        y8d y8dVar = x8dVar.a.e;
        y8dVar.sendMessage(y8dVar.obtainMessage(1, t8dVar));
    }
}
