// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x65 implements lhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y75 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ x65(y75 y75Var, tf2 tf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = y75Var;
        this.f = tf2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y75 y75Var = this.b;
        switch (b) {
            case 0:
                a65 a65Var = (a65) this.f;
                s55 s55Var = (s55) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                t75 t75Var = (t75) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                y75Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new yn0((Object) y75Var, (Object) s55Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) t75Var, (Object) tonconnectchallenge, (Object) a65Var, (byte) 4));
                    break;
                } else {
                    a65Var.a(y75.z(tL_error, "registerKey"));
                    break;
                }
            default:
                tf2 tf2Var = (tf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                s55 s55Var2 = (s55) obj;
                String str3 = (String) obj2;
                y75Var.getClass();
                if (str3 == null && s55Var2 != null) {
                    s55 b2 = s55Var2.b();
                    Utilities.e.c(new yn0((Object) y75Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new tf2(b2, tf2Var, (byte) 23), (byte) 5));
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

    public /* synthetic */ x65(y75 y75Var, a65 a65Var, s55 s55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, t75 t75Var) {
        this.b = y75Var;
        this.f = a65Var;
        this.g = s55Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = t75Var;
    }
}
