// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z2a implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3a b;

    public /* synthetic */ z2a(d3a d3aVar, byte b) {
        this.a = b;
        this.b = d3aVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        d3a d3aVar = this.b;
        switch (b) {
            case 0:
                c3a c3aVar = (c3a) obj;
                d3aVar.I = null;
                d3aVar.F = c3aVar;
                d3aVar.E = c3aVar != null;
                d3aVar.a();
                d3aVar.invalidate();
                ikb ikbVar = d3aVar.b;
                if (ikbVar != null) {
                    ikbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                c3a c3aVar2 = d3aVar.F;
                if (c3aVar2 != null || eVar == null) {
                    c3aVar2.c(eVar);
                    break;
                }
        }
    }
}
