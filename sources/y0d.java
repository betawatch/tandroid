// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y0d implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1d b;
    public final /* synthetic */ k11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ y0d(c1d c1dVar, k11 k11Var, c cVar, byte b) {
        this.a = b;
        this.b = c1dVar;
        this.c = k11Var;
        this.d = cVar;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        k11 k11Var = this.c;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                v65 v65Var = (v65) obj;
                String str = (String) obj2;
                k11Var.c(false);
                if (v65Var != null) {
                    j1d j1dVar = new j1d();
                    j1dVar.h = true;
                    ArrayList arrayList = j1dVar.a;
                    arrayList.clear();
                    if (!v65Var.d()) {
                        arrayList.addAll(v65Var.f());
                    }
                    j1dVar.a0();
                    j1dVar.f = new ixc(c1dVar, cVar, (byte) 10);
                    c1dVar.presentFragment(j1dVar);
                    break;
                } else {
                    c41.b0(c1dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                s65 s65Var = (s65) obj;
                String str2 = (String) obj2;
                k11Var.c(false);
                if (s65Var != null) {
                    if (!c1dVar.f) {
                        c1dVar.e.add(s65Var);
                        j1d j1dVar2 = new j1d();
                        v65 v65Var2 = s65Var.b;
                        ArrayList arrayList2 = j1dVar2.a;
                        arrayList2.clear();
                        if (!v65Var2.d()) {
                            arrayList2.addAll(v65Var2.f());
                        }
                        j1dVar2.a0();
                        j1dVar2.f = new tyc(c1dVar, cVar, s65Var, (byte) 6);
                        c1dVar.presentFragment(j1dVar2);
                        break;
                    } else {
                        s65Var.close();
                        break;
                    }
                } else {
                    c41.b0(c1dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
