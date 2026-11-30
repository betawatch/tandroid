// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yvc implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;
    public final /* synthetic */ m01 c;
    public final /* synthetic */ c d;

    public /* synthetic */ yvc(cwc cwcVar, m01 m01Var, c cVar, byte b) {
        this.a = b;
        this.b = cwcVar;
        this.c = m01Var;
        this.d = cVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.d;
        m01 m01Var = this.c;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                z35 z35Var = (z35) obj;
                String str = (String) obj2;
                m01Var.c(false);
                if (z35Var != null) {
                    jwc jwcVar = new jwc();
                    jwcVar.h = true;
                    ArrayList arrayList = jwcVar.a;
                    arrayList.clear();
                    if (!z35Var.d()) {
                        arrayList.addAll(z35Var.f());
                    }
                    jwcVar.Y();
                    jwcVar.f = new fmc(cwcVar, cVar, (byte) 27);
                    cwcVar.presentFragment(jwcVar);
                    break;
                } else {
                    e31.b0(cwcVar).f0(str != null ? str : "NULL_ERROR", false);
                    break;
                }
            default:
                w35 w35Var = (w35) obj;
                String str2 = (String) obj2;
                m01Var.c(false);
                if (w35Var != null) {
                    if (!cwcVar.f) {
                        cwcVar.e.add(w35Var);
                        jwc jwcVar2 = new jwc();
                        z35 z35Var2 = w35Var.b;
                        ArrayList arrayList2 = jwcVar2.a;
                        arrayList2.clear();
                        if (!z35Var2.d()) {
                            arrayList2.addAll(z35Var2.f());
                        }
                        jwcVar2.Y();
                        jwcVar2.f = new avc(cwcVar, cVar, w35Var, (byte) 4);
                        cwcVar.presentFragment(jwcVar2);
                        break;
                    } else {
                        w35Var.close();
                        break;
                    }
                } else {
                    e31.b0(cwcVar).f0(str2 != null ? str2 : "NULL_ERROR", false);
                    break;
                }
        }
    }
}
