// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vba implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zba b;

    public /* synthetic */ vba(zba zbaVar, byte b) {
        this.a = b;
        this.b = zbaVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        zba zbaVar = this.b;
        switch (b) {
            case 0:
                yba ybaVar = (yba) obj;
                zbaVar.L = null;
                zbaVar.I = ybaVar;
                zbaVar.H = ybaVar != null;
                zbaVar.a();
                zbaVar.invalidate();
                utb utbVar = zbaVar.b;
                if (utbVar != null) {
                    utbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                yba ybaVar2 = zbaVar.I;
                if (ybaVar2 != null || eVar == null) {
                    ybaVar2.c(eVar);
                    break;
                }
        }
    }
}
