// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zc0 implements kp7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ad0 ad0Var = (ad0) obj;
                if (ad0Var.g && i == ad0Var.e) {
                    ad0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                dh6 dh6Var = (dh6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                op7.e().n(this, op7.f5);
                if (intValue == 200) {
                    try {
                        dh6Var.G = (GoogleSignInAccount) cre.b(intent).getResult(bp.class);
                        dh6Var.h(null);
                        break;
                    } catch (bp e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                gi6 gi6Var = (gi6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                op7.e().n(this, op7.f5);
                if (intValue2 == 200) {
                    try {
                        gi6Var.E = (GoogleSignInAccount) cre.b(intent2).getResult(bp.class);
                        gi6Var.h(null);
                        break;
                    } catch (bp e2) {
                        fd4.g(e2, true);
                    }
                }
                break;
        }
    }
}
