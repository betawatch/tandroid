// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zgd extends khd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zgd(ahd ahdVar, jhd jhdVar, mv2 mv2Var) {
        super(jhdVar);
        this.c = mv2Var;
        this.d = ahdVar;
    }

    @Override // khd
    public final void a() {
        ip5 eufVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ahd) obj).c.f((mv2) obj2);
                break;
            default:
                dhd dhdVar = (dhd) obj2;
                wid widVar = (wid) obj;
                if (dhdVar.i(0)) {
                    mv2 mv2Var = widVar.b;
                    if (!mv2Var.c()) {
                        if (dhdVar.x && !mv2Var.b()) {
                            dhdVar.e();
                            dhdVar.b();
                            break;
                        } else {
                            dhdVar.f(mv2Var);
                            break;
                        }
                    } else {
                        hjd hjdVar = widVar.c;
                        n7f.h(hjdVar);
                        mv2 mv2Var2 = hjdVar.c;
                        if (!mv2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var2)), new Exception());
                            dhdVar.f(mv2Var2);
                            break;
                        } else {
                            dhdVar.E = true;
                            IBinder iBinder = hjdVar.b;
                            if (iBinder == null) {
                                eufVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                eufVar = queryLocalInterface instanceof ip5 ? (ip5) queryLocalInterface : new euf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            n7f.h(eufVar);
                            dhdVar.F = eufVar;
                            dhdVar.G = hjdVar.d;
                            dhdVar.H = hjdVar.e;
                            dhdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zgd(bhd bhdVar, dhd dhdVar, dhd dhdVar2, wid widVar) {
        super(dhdVar);
        this.c = dhdVar2;
        this.d = widVar;
    }
}
