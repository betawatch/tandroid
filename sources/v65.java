// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v65 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ v65(li7 li7Var, HashMap hashMap, String str, vn6 vn6Var, long j, int i) {
        this.d = li7Var;
        this.e = hashMap;
        this.f = str;
        this.g = vn6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                am.f3(new jt0(tL_error, tLObject, (TwoStepVerificationActivity) nu7Var, (e) obj3, this.b, (zt0) obj2, (f00) obj, this.c));
                break;
            default:
                am.f3(new kf((li7) nu7Var, (HashMap) obj3, (String) obj2, tLObject, (vn6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ v65(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, zt0 zt0Var, f00 f00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = zt0Var;
        this.g = f00Var;
        this.c = i;
    }
}
