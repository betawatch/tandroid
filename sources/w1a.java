// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w1a implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2a b;

    public /* synthetic */ w1a(a2a a2aVar, byte b) {
        this.a = b;
        this.b = a2aVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        a2a a2aVar = this.b;
        switch (b) {
            case 0:
                z1a z1aVar = (z1a) obj;
                a2aVar.I = null;
                a2aVar.F = z1aVar;
                a2aVar.E = z1aVar != null;
                a2aVar.a();
                a2aVar.invalidate();
                pib pibVar = a2aVar.b;
                if (pibVar != null) {
                    pibVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                z1a z1aVar2 = a2aVar.F;
                if (z1aVar2 != null || eVar == null) {
                    z1aVar2.c(eVar);
                    break;
                }
        }
    }
}
