// default package

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vf5 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ug5 b;
    public final /* synthetic */ TL_wallet.tonConnectSession c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ vf5(ug5 ug5Var, ui2 ui2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = ug5Var;
        this.f = ui2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 0:
                de5 de5Var = (de5) this.f;
                qe5 qe5Var = (qe5) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                qg5 qg5Var = (qg5) this.h;
                rpc rpcVar = (rpc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ug5Var.getClass();
                if (tL_error == null && rpcVar != null) {
                    Utilities.e.b(new iq0((Object) ug5Var, (Object) qe5Var, (Object) tonconnectsession, (Object) str, (Object) bArr, (Object) qg5Var, (Object) rpcVar, (Object) de5Var, (byte) 4));
                    break;
                } else {
                    de5Var.a(ug5.z(tL_error, "registerKey"));
                    break;
                }
            default:
                ui2 ui2Var = (ui2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                qe5 qe5Var2 = (qe5) obj;
                String str3 = (String) obj2;
                ug5Var.getClass();
                if (str3 == null && qe5Var2 != null) {
                    qe5 b2 = qe5Var2.b();
                    Utilities.e.b(new iq0((Object) ug5Var, (Object) b2, (Object) tonconnectsession2, (Object) str2, (Object) bArr2, (Object) jSONArray, (Object) tL_urlAuthResultRequest, (Object) new ui2(b2, ui2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    ui2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ vf5(ug5 ug5Var, de5 de5Var, qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, qg5 qg5Var) {
        this.b = ug5Var;
        this.f = de5Var;
        this.g = qe5Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = qg5Var;
    }
}
