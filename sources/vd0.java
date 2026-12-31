// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vd0 implements ss7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                td0 td0Var = (td0) obj;
                if (td0Var.g && i == td0Var.e) {
                    switch (td0Var.h) {
                        case 0:
                            lqb lqbVar = (lqb) objArr[0];
                            if (lqbVar != null && lqbVar.id == ((iqb) td0Var.c).id && (z = td0Var.g)) {
                                if (z) {
                                    td0Var.g = false;
                                    td0Var.b.n(td0Var.a, td0Var.e);
                                }
                                td0Var.f.accept(lqbVar);
                                break;
                            }
                            break;
                        default:
                            if (((Long) objArr[0]).longValue() == ((s8d) td0Var.c).id) {
                                t8d t8dVar = (t8d) objArr[1];
                                boolean z2 = td0Var.g;
                                if (z2) {
                                    if (z2) {
                                        td0Var.g = false;
                                        td0Var.b.n(td0Var.a, td0Var.e);
                                    }
                                    td0Var.f.accept(t8dVar);
                                    break;
                                }
                            }
                            break;
                    }
                }
                break;
            case 1:
                ej6 ej6Var = (ej6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                ws7.e().n(this, ws7.l5);
                if (intValue == 200) {
                    try {
                        ej6Var.J = (GoogleSignInAccount) ryh.b(intent).getResult(pp.class);
                        ej6Var.h(null);
                        break;
                    } catch (pp e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                kk6 kk6Var = (kk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                ws7.e().n(this, ws7.l5);
                if (intValue2 == 200) {
                    try {
                        kk6Var.H = (GoogleSignInAccount) ryh.b(intent2).getResult(pp.class);
                        kk6Var.h(null);
                        break;
                    } catch (pp e2) {
                        qe4.g(e2, true);
                    }
                }
                break;
        }
    }
}
