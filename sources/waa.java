// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class waa implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aba b;

    public /* synthetic */ waa(aba abaVar, byte b) {
        this.a = b;
        this.b = abaVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        aba abaVar = this.b;
        switch (b) {
            case 0:
                zaa zaaVar = (zaa) obj;
                abaVar.L = null;
                abaVar.I = zaaVar;
                abaVar.H = zaaVar != null;
                abaVar.a();
                abaVar.invalidate();
                vsb vsbVar = abaVar.b;
                if (vsbVar != null) {
                    vsbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                zaa zaaVar2 = abaVar.I;
                if (zaaVar2 != null || eVar == null) {
                    zaaVar2.c(eVar);
                    break;
                }
        }
    }
}
