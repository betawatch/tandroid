// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x3d implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4d b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ c d;

    public /* synthetic */ x3d(b4d b4dVar, u11 u11Var, c cVar, byte b) {
        this.a = b;
        this.b = b4dVar;
        this.c = u11Var;
        this.d = cVar;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        u11 u11Var = this.c;
        b4d b4dVar = this.b;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj;
                String str = (String) obj2;
                u11Var.c(false);
                if (b95Var != null) {
                    i4d i4dVar = new i4d();
                    i4dVar.h = true;
                    ArrayList arrayList = i4dVar.a;
                    arrayList.clear();
                    if (!b95Var.d()) {
                        arrayList.addAll(b95Var.f());
                    }
                    i4dVar.b0();
                    i4dVar.f = new kwc(b4dVar, cVar, (byte) 21);
                    b4dVar.presentFragment(i4dVar);
                    break;
                } else {
                    m41.b0(b4dVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                y85 y85Var = (y85) obj;
                String str2 = (String) obj2;
                u11Var.c(false);
                if (y85Var != null) {
                    if (!b4dVar.f) {
                        b4dVar.e.add(y85Var);
                        i4d i4dVar2 = new i4d();
                        b95 b95Var2 = y85Var.b;
                        ArrayList arrayList2 = i4dVar2.a;
                        arrayList2.clear();
                        if (!b95Var2.d()) {
                            arrayList2.addAll(b95Var2.f());
                        }
                        i4dVar2.b0();
                        i4dVar2.f = new f0d(b4dVar, cVar, y85Var, (byte) 9);
                        b4dVar.presentFragment(i4dVar2);
                        break;
                    } else {
                        y85Var.close();
                        break;
                    }
                } else {
                    m41.b0(b4dVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
