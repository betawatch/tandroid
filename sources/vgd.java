// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vgd extends ghd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgd(wgd wgdVar, fhd fhdVar, mv2 mv2Var) {
        super(fhdVar);
        this.c = mv2Var;
        this.d = wgdVar;
    }

    @Override // ghd
    public final void a() {
        fp5 aufVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((wgd) obj).c.f((mv2) obj2);
                break;
            default:
                zgd zgdVar = (zgd) obj2;
                sid sidVar = (sid) obj;
                if (zgdVar.i(0)) {
                    mv2 mv2Var = sidVar.b;
                    if (!mv2Var.c()) {
                        if (zgdVar.x && !mv2Var.b()) {
                            zgdVar.e();
                            zgdVar.b();
                            break;
                        } else {
                            zgdVar.f(mv2Var);
                            break;
                        }
                    } else {
                        djd djdVar = sidVar.c;
                        j7f.h(djdVar);
                        mv2 mv2Var2 = djdVar.c;
                        if (!mv2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var2)), new Exception());
                            zgdVar.f(mv2Var2);
                            break;
                        } else {
                            zgdVar.E = true;
                            IBinder iBinder = djdVar.b;
                            if (iBinder == null) {
                                aufVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                aufVar = queryLocalInterface instanceof fp5 ? (fp5) queryLocalInterface : new auf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            j7f.h(aufVar);
                            zgdVar.F = aufVar;
                            zgdVar.G = djdVar.d;
                            zgdVar.H = djdVar.e;
                            zgdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgd(xgd xgdVar, zgd zgdVar, zgd zgdVar2, sid sidVar) {
        super(zgdVar);
        this.c = zgdVar2;
        this.d = sidVar;
    }
}
