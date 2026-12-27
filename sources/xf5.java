// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xf5 implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wg5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ xf5(wg5 wg5Var, vi2 vi2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = wg5Var;
        this.f = vi2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                ee5 ee5Var = (ee5) this.f;
                re5 re5Var = (re5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                sg5 sg5Var = (sg5) this.h;
                zqc zqcVar = (zqc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wg5Var.getClass();
                if (tL_error == null && zqcVar != null) {
                    Utilities.e.b(new iq0((Object) wg5Var, (Object) re5Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) sg5Var, (Object) zqcVar, (Object) ee5Var, (byte) 4));
                    break;
                } else {
                    ee5Var.a(wg5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                vi2 vi2Var = (vi2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                re5 re5Var2 = (re5) obj;
                String str3 = (String) obj2;
                wg5Var.getClass();
                if (str3 == null && re5Var2 != null) {
                    re5 b2 = re5Var2.b();
                    Utilities.e.b(new iq0((Object) wg5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new vi2(b2, vi2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    vi2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ xf5(wg5 wg5Var, ee5 ee5Var, re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, sg5 sg5Var) {
        this.b = wg5Var;
        this.f = ee5Var;
        this.g = re5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = sg5Var;
    }
}
