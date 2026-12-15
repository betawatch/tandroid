// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zgd extends rgd {
    public final WeakReference c;

    public zgd(bhd bhdVar) {
        super((byte) 1);
        this.c = new WeakReference(bhdVar);
    }

    @Override // rgd
    public final void U(uid uidVar) {
        bhd bhdVar = (bhd) this.c.get();
        if (bhdVar == null) {
            return;
        }
        xgd xgdVar = new xgd(this, bhdVar, bhdVar, uidVar);
        chd chdVar = bhdVar.a.e;
        chdVar.sendMessage(chdVar.obtainMessage(1, xgdVar));
    }
}
