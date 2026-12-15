// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xgd extends pgd {
    public final WeakReference c;

    public xgd(zgd zgdVar) {
        super((byte) 1);
        this.c = new WeakReference(zgdVar);
    }

    @Override // pgd
    public final void U(sid sidVar) {
        zgd zgdVar = (zgd) this.c.get();
        if (zgdVar == null) {
            return;
        }
        vgd vgdVar = new vgd(this, zgdVar, zgdVar, sidVar);
        ahd ahdVar = zgdVar.a.e;
        ahdVar.sendMessage(ahdVar.obtainMessage(1, vgdVar));
    }
}
