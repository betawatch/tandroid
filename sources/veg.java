// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class veg extends gfg {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veg(weg wegVar, ffg ffgVar, ks2 ks2Var) {
        super(ffgVar);
        this.c = ks2Var;
        this.d = wegVar;
    }

    @Override // gfg
    public final void a() {
        hk5 iriVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((weg) obj).c.h((ks2) obj2);
                break;
            default:
                zeg zegVar = (zeg) obj2;
                sgg sggVar = (sgg) obj;
                if (zegVar.j(0)) {
                    ks2 ks2Var = sggVar.b;
                    if (!ks2Var.d()) {
                        if (zegVar.x && !ks2Var.b()) {
                            zegVar.g();
                            zegVar.c();
                            break;
                        } else {
                            zegVar.h(ks2Var);
                            break;
                        }
                    } else {
                        bhg bhgVar = sggVar.c;
                        c7i.h(bhgVar);
                        ks2 ks2Var2 = bhgVar.c;
                        if (!ks2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ks2Var2)), new Exception());
                            zegVar.h(ks2Var2);
                            break;
                        } else {
                            zegVar.H = true;
                            IBinder iBinder = bhgVar.b;
                            if (iBinder == null) {
                                iriVar = null;
                            } else {
                                int i = h5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                iriVar = queryLocalInterface instanceof hk5 ? (hk5) queryLocalInterface : new iri(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            c7i.h(iriVar);
                            zegVar.I = iriVar;
                            zegVar.J = bhgVar.d;
                            zegVar.K = bhgVar.e;
                            zegVar.c();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veg(xeg xegVar, zeg zegVar, zeg zegVar2, sgg sggVar) {
        super(zegVar);
        this.c = zegVar2;
        this.d = sggVar;
    }
}
