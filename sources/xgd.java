// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xgd extends ihd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgd(ygd ygdVar, hhd hhdVar, mv2 mv2Var) {
        super(hhdVar);
        this.c = mv2Var;
        this.d = ygdVar;
    }

    @Override // ihd
    public final void a() {
        gp5 cufVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ygd) obj).c.f((mv2) obj2);
                break;
            default:
                bhd bhdVar = (bhd) obj2;
                uid uidVar = (uid) obj;
                if (bhdVar.i(0)) {
                    mv2 mv2Var = uidVar.b;
                    if (!mv2Var.c()) {
                        if (bhdVar.x && !mv2Var.b()) {
                            bhdVar.e();
                            bhdVar.b();
                            break;
                        } else {
                            bhdVar.f(mv2Var);
                            break;
                        }
                    } else {
                        fjd fjdVar = uidVar.c;
                        l7f.h(fjdVar);
                        mv2 mv2Var2 = fjdVar.c;
                        if (!mv2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var2)), new Exception());
                            bhdVar.f(mv2Var2);
                            break;
                        } else {
                            bhdVar.E = true;
                            IBinder iBinder = fjdVar.b;
                            if (iBinder == null) {
                                cufVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                cufVar = queryLocalInterface instanceof gp5 ? (gp5) queryLocalInterface : new cuf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            l7f.h(cufVar);
                            bhdVar.F = cufVar;
                            bhdVar.G = fjdVar.d;
                            bhdVar.H = fjdVar.e;
                            bhdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgd(zgd zgdVar, bhd bhdVar, bhd bhdVar2, uid uidVar) {
        super(bhdVar);
        this.c = bhdVar2;
        this.d = uidVar;
    }
}
