// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fc6 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ vc6(LaunchActivity launchActivity, fc6 fc6Var, int i, TL_account.authorizationForm authorizationform, uqc uqcVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = fc6Var;
        this.c = i;
        this.i = authorizationform;
        this.e = uqcVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                an.h3(new y02(this.b, this.d, tLObject, this.c, (TL_account.authorizationForm) obj5, (uqc) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                break;
            case 1:
                int[] iArr = (int[]) obj5;
                uqc uqcVar = (uqc) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                LaunchActivity launchActivity = this.b;
                fc6 fc6Var = this.d;
                if (authorizationform == null) {
                    an.h3(new a56((Object) launchActivity, (Object) fc6Var, (Object) tL_error, (byte) 9));
                    break;
                } else {
                    hrc hrcVar = new hrc();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(hrcVar, new vc6(launchActivity, fc6Var, i, authorizationform, uqcVar, str2, str3, str4));
                    break;
                }
            default:
                String str6 = LaunchActivity.I1;
                an.h3(new y02(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                break;
        }
    }

    public /* synthetic */ vc6(LaunchActivity launchActivity, int[] iArr, int i, fc6 fc6Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = fc6Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
