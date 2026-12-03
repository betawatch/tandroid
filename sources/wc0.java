// default package

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wc0 implements as7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc0 xc0Var = (xc0) obj;
                if (xc0Var.g && i == xc0Var.e) {
                    xc0Var.b(objArr);
                    break;
                }
                break;
            case 1:
                fj6 fj6Var = (fj6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                es7.e().n(this, es7.f5);
                if (intValue == 200) {
                    try {
                        fj6Var.G = (GoogleSignInAccount) sue.b(intent).getResult(no.class);
                        fj6Var.h(null);
                        break;
                    } catch (no e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                hk6 hk6Var = (hk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                es7.e().n(this, es7.f5);
                if (intValue2 == 200) {
                    try {
                        hk6Var.E = (GoogleSignInAccount) sue.b(intent2).getResult(no.class);
                        hk6Var.h(null);
                        break;
                    } catch (no e2) {
                        ve4.g(e2, true);
                    }
                }
                break;
        }
    }
}
