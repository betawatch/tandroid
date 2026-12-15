// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x2a implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3a b;

    public /* synthetic */ x2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 0:
                a3a a3aVar = (a3a) obj;
                b3aVar.I = null;
                b3aVar.F = a3aVar;
                b3aVar.E = a3aVar != null;
                b3aVar.a();
                b3aVar.invalidate();
                gkb gkbVar = b3aVar.b;
                if (gkbVar != null) {
                    gkbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                a3a a3aVar2 = b3aVar.F;
                if (a3aVar2 != null || eVar == null) {
                    a3aVar2.c(eVar);
                    break;
                }
        }
    }
}
