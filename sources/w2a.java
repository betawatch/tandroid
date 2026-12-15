// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w2a implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3a b;

    public /* synthetic */ w2a(a3a a3aVar, byte b) {
        this.a = b;
        this.b = a3aVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        a3a a3aVar = this.b;
        switch (b) {
            case 0:
                z2a z2aVar = (z2a) obj;
                a3aVar.I = null;
                a3aVar.F = z2aVar;
                a3aVar.E = z2aVar != null;
                a3aVar.a();
                a3aVar.invalidate();
                dkb dkbVar = a3aVar.b;
                if (dkbVar != null) {
                    dkbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                z2a z2aVar2 = a3aVar.F;
                if (z2aVar2 != null || eVar == null) {
                    z2aVar2.c(eVar);
                    break;
                }
        }
    }
}
