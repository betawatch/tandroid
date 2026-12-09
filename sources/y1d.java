// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y1d implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ y1d(c2d c2dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = c2dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        c2d c2dVar = this.b;
        switch (b) {
            case 0:
                h85 h85Var = (h85) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (h85Var != null) {
                    k2d k2dVar = new k2d();
                    k2dVar.h = true;
                    ArrayList arrayList = k2dVar.a;
                    arrayList.clear();
                    if (!h85Var.d()) {
                        arrayList.addAll(h85Var.f());
                    }
                    k2dVar.a0();
                    k2dVar.f = new gwc(c2dVar, cVar, (byte) 20);
                    c2dVar.presentFragment(k2dVar);
                    break;
                } else {
                    m41.b0(c2dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                e85 e85Var = (e85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (e85Var != null) {
                    if (!c2dVar.f) {
                        c2dVar.e.add(e85Var);
                        k2d k2dVar2 = new k2d();
                        h85 h85Var2 = e85Var.b;
                        ArrayList arrayList2 = k2dVar2.a;
                        arrayList2.clear();
                        if (!h85Var2.d()) {
                            arrayList2.addAll(h85Var2.f());
                        }
                        k2dVar2.a0();
                        k2dVar2.f = new szc(c2dVar, cVar, e85Var, (byte) 6);
                        c2dVar.presentFragment(k2dVar2);
                        break;
                    } else {
                        e85Var.close();
                        break;
                    }
                } else {
                    m41.b0(c2dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
