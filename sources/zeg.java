// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zeg extends kfg {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zeg(afg afgVar, jfg jfgVar, gt2 gt2Var) {
        super(jfgVar);
        this.c = gt2Var;
        this.d = afgVar;
    }

    @Override // kfg
    public final void a() {
        fm5 priVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((afg) obj).c.g((gt2) obj2);
                break;
            default:
                dfg dfgVar = (dfg) obj2;
                xgg xggVar = (xgg) obj;
                if (dfgVar.i(0)) {
                    gt2 gt2Var = xggVar.b;
                    if (!gt2Var.d()) {
                        if (dfgVar.x && !gt2Var.b()) {
                            dfgVar.f();
                            dfgVar.a();
                            break;
                        } else {
                            dfgVar.g(gt2Var);
                            break;
                        }
                    } else {
                        ghg ghgVar = xggVar.c;
                        z6i.h(ghgVar);
                        gt2 gt2Var2 = ghgVar.c;
                        if (!gt2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(gt2Var2)), new Exception());
                            dfgVar.g(gt2Var2);
                            break;
                        } else {
                            dfgVar.H = true;
                            IBinder iBinder = ghgVar.b;
                            if (iBinder == null) {
                                priVar = null;
                            } else {
                                int i = h5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                priVar = queryLocalInterface instanceof fm5 ? (fm5) queryLocalInterface : new pri(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            z6i.h(priVar);
                            dfgVar.I = priVar;
                            dfgVar.J = ghgVar.d;
                            dfgVar.K = ghgVar.e;
                            dfgVar.a();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zeg(bfg bfgVar, dfg dfgVar, dfg dfgVar2, xgg xggVar) {
        super(dfgVar);
        this.c = dfgVar2;
        this.d = xggVar;
    }
}
