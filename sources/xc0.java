// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xc0 implements as7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc0 yc0Var = (yc0) obj;
                if (yc0Var.g && i == yc0Var.e) {
                    yc0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                gj6 gj6Var = (gj6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                es7.e().n(this, es7.f5);
                if (intValue == 200) {
                    try {
                        gj6Var.G = (GoogleSignInAccount) rue.b(intent).getResult(oo.class);
                        gj6Var.h(null);
                        break;
                    } catch (oo e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                ik6 ik6Var = (ik6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                es7.e().n(this, es7.f5);
                if (intValue2 == 200) {
                    try {
                        ik6Var.E = (GoogleSignInAccount) rue.b(intent2).getResult(oo.class);
                        ik6Var.h(null);
                        break;
                    } catch (oo e2) {
                        ve4.g(e2, true);
                    }
                }
                break;
        }
    }
}
