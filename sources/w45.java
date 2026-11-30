// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w45 implements zec {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ x55 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ w45(x55 x55Var, ze2 ze2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = x55Var;
        this.f = ze2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        x55 x55Var = this.b;
        switch (b) {
            case 0:
                s45 s45Var = (s45) this.f;
                z35 z35Var = (z35) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                s55 s55Var = (s55) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                x55Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new nn0((Object) x55Var, (Object) z35Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) s55Var, (Object) tonconnectchallenge, (Object) s45Var, (byte) 4));
                    break;
                } else {
                    s45Var.a(x55.z(tL_error, "registerKey"));
                    break;
                }
            default:
                ze2 ze2Var = (ze2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                z35 z35Var2 = (z35) obj;
                String str3 = (String) obj2;
                x55Var.getClass();
                if (str3 == null && z35Var2 != null) {
                    z35 b2 = z35Var2.b();
                    Utilities.e.c(new nn0((Object) x55Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new ze2(b2, ze2Var, (byte) 23), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    ze2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ w45(x55 x55Var, s45 s45Var, z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, s55 s55Var) {
        this.b = x55Var;
        this.f = s45Var;
        this.g = z35Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = s55Var;
    }
}
