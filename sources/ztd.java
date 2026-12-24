// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ztd extends kud {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztd(aud audVar, jud judVar, vx2 vx2Var) {
        super(judVar);
        this.c = vx2Var;
        this.d = audVar;
    }

    @Override // kud
    public final void a() {
        hv5 w6gVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((aud) obj).c.h((vx2) obj2);
                break;
            default:
                dud dudVar = (dud) obj2;
                wvd wvdVar = (wvd) obj;
                if (dudVar.j(0)) {
                    vx2 vx2Var = wvdVar.b;
                    if (!vx2Var.d()) {
                        if (dudVar.x && !vx2Var.b()) {
                            dudVar.g();
                            dudVar.a();
                            break;
                        } else {
                            dudVar.h(vx2Var);
                            break;
                        }
                    } else {
                        hwd hwdVar = wvdVar.c;
                        zkf.h(hwdVar);
                        vx2 vx2Var2 = hwdVar.c;
                        if (!vx2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(vx2Var2)), new Exception());
                            dudVar.h(vx2Var2);
                            break;
                        } else {
                            dudVar.H = true;
                            IBinder iBinder = hwdVar.b;
                            if (iBinder == null) {
                                w6gVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                w6gVar = queryLocalInterface instanceof hv5 ? (hv5) queryLocalInterface : new w6g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            zkf.h(w6gVar);
                            dudVar.I = w6gVar;
                            dudVar.J = hwdVar.d;
                            dudVar.K = hwdVar.e;
                            dudVar.a();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztd(bud budVar, dud dudVar, dud dudVar2, wvd wvdVar) {
        super(dudVar);
        this.c = dudVar2;
        this.d = wvdVar;
    }
}
