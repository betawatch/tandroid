// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z75 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ tw7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ z75(pk7 pk7Var, HashMap hashMap, String str, kp6 kp6Var, long j, int i) {
        this.d = pk7Var;
        this.e = hashMap;
        this.f = str;
        this.g = kp6Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                bm.g3(new ft0(tL_error, tLObject, (TwoStepVerificationActivity) tw7Var, (e) obj3, this.b, (vt0) obj2, (h00) obj, this.c));
                break;
            default:
                bm.g3(new lf((pk7) tw7Var, (HashMap) obj3, (String) obj2, tLObject, (kp6) obj, this.b, this.c));
                break;
        }
    }

    public /* synthetic */ z75(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, vt0 vt0Var, h00 h00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = vt0Var;
        this.g = h00Var;
        this.c = i;
    }
}
