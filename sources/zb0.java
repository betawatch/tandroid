// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zb0 implements hq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zb0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ac0 ac0Var = (ac0) obj;
                if (ac0Var.g && i == ac0Var.e) {
                    ac0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                nh6 nh6Var = (nh6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                lq7.e().n(this, lq7.f5);
                if (intValue == 200) {
                    try {
                        nh6Var.G = (GoogleSignInAccount) nse.b(intent).getResult(ao.class);
                        nh6Var.h(null);
                        break;
                    } catch (ao e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                pi6 pi6Var = (pi6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                lq7.e().n(this, lq7.f5);
                if (intValue2 == 200) {
                    try {
                        pi6Var.E = (GoogleSignInAccount) nse.b(intent2).getResult(ao.class);
                        pi6Var.h(null);
                        break;
                    } catch (ao e2) {
                        ed4.g(e2, true);
                    }
                }
                break;
        }
    }
}
