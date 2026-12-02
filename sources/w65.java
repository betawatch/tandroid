// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w65 implements ohc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ x75 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ w65(x75 x75Var, tf2 tf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = x75Var;
        this.f = tf2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        x75 x75Var = this.b;
        switch (b) {
            case 0:
                z55 z55Var = (z55) this.f;
                r55 r55Var = (r55) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                s75 s75Var = (s75) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                x75Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new yn0((Object) x75Var, (Object) r55Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) s75Var, (Object) tonconnectchallenge, (Object) z55Var, (byte) 4));
                    break;
                } else {
                    z55Var.a(x75.z(tL_error, "registerKey"));
                    break;
                }
            default:
                tf2 tf2Var = (tf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                r55 r55Var2 = (r55) obj;
                String str3 = (String) obj2;
                x75Var.getClass();
                if (str3 == null && r55Var2 != null) {
                    r55 b2 = r55Var2.b();
                    Utilities.e.c(new yn0((Object) x75Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new tf2(b2, tf2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    tf2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ w65(x75 x75Var, z55 z55Var, r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, s75 s75Var) {
        this.b = x75Var;
        this.f = z55Var;
        this.g = r55Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = s75Var;
    }
}
