// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y58 implements Runnable {
    public final /* synthetic */ bqd H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ hy0 K;
    public final /* synthetic */ y71 a;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ TLRPC.TL_urlAuthResultRequest c;
    public final /* synthetic */ d4c[] d;
    public final /* synthetic */ z8d e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ cnd h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ d01 x;
    public final /* synthetic */ String y;

    public /* synthetic */ y58(y71 y71Var, y71 y71Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, d4c[] d4cVarArr, z8d z8dVar, String[] strArr, cnd cndVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, d01 d01Var, String str, bqd bqdVar, boolean z, String str2, hy0 hy0Var) {
        this.a = y71Var;
        this.b = y71Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = d4cVarArr;
        this.e = z8dVar;
        this.f = strArr;
        this.h = cndVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = d01Var;
        this.y = str;
        this.H = bqdVar;
        this.I = z;
        this.J = str2;
        this.K = hy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final y71 y71Var = this.a;
        if (y71Var.U || this.b.U) {
            return;
        }
        final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
        boolean z = tL_urlAuthResultRequest.request_wallet;
        d4c[] d4cVarArr = this.d;
        byte b = 0;
        if (z && d4cVarArr[0] == null) {
            return;
        }
        y71Var.setLoading(true);
        final c2d c2dVar = new c2d();
        final z8d z8dVar = this.e;
        if (TLObject.hasFlag(z8dVar.flags, 2)) {
            c2dVar.flags |= 2;
            c2dVar.peer = z8dVar.peer;
            c2dVar.msg_id = z8dVar.msg_id;
            c2dVar.button_id = z8dVar.button_id;
        }
        if (TLObject.hasFlag(z8dVar.flags, 4)) {
            c2dVar.flags |= 4;
            c2dVar.url = z8dVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            c2dVar.match_code = str;
        }
        cnd cndVar = this.h;
        c2dVar.write_allowed = cndVar != null && cndVar.e.h;
        c2dVar.share_phone_number = this.n[0];
        d4c d4cVar = d4cVarArr[0];
        c2dVar.tonconnect_session = d4cVar;
        d4cVarArr[0] = null;
        if (this.r[0]) {
            if (d4cVar != null) {
                Arrays.fill(d4cVar.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        oc ocVar = new oc(b);
        final boolean[] zArr = this.w;
        final d01 d01Var = this.x;
        final String str2 = this.y;
        final bqd bqdVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final hy0 hy0Var = this.K;
        connectionsManager.sendRequestTyped(c2dVar, ocVar, new xfe() { // from class: v58
            @Override // xfe
            public final void a(Object obj, Object obj2) {
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                y71.this.setLoading(false);
                c2d c2dVar2 = c2dVar;
                d4c d4cVar2 = c2dVar2.tonconnect_session;
                if (d4cVar2 != null) {
                    Arrays.fill(d4cVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                d01Var.dismiss();
                if (tL_error == null) {
                    a68.b(z2, iArr[0], z8dVar, urlAuthResult, str3, tL_urlAuthResultRequest, null, c2dVar2.share_phone_number, hy0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    a68.a().g0(tL_error, false);
                    return;
                }
                w51 a = a68.a();
                String M0 = oo6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? oo6.M0(2131753084, null) : an.Q2(fqd.u0(fqd.pj, bqdVar), oo6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
