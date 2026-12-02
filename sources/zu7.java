// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu7 implements vhc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ yx0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ cw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ atb m;

    public /* synthetic */ zu7(int[] iArr, o51 o51Var, o51 o51Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, yx0 yx0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, cw0 cw0Var, String str2, atb atbVar) {
        this.a = iArr;
        this.b = o51Var;
        this.c = o51Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = yx0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = cw0Var;
        this.l = str2;
        this.m = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        int[] iArr = this.a;
        o51 o51Var = this.b;
        o51 o51Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final yx0 yx0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final cw0 cw0Var = this.k;
        final String str2 = this.l;
        final atb atbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || o51Var.R || o51Var2.R) {
            return;
        }
        final hd hdVar = new hd(3, null, a.b);
        hdVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new hc(b), new ohc() { // from class: vu7
            @Override // ohc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                hd.this.dismiss();
                yx0 yx0Var2 = yx0Var;
                if (urlAuthResult2 != null) {
                    yx0Var2.dismiss();
                    cv7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, cw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        zo8.u(yx0Var2.E, yx0Var2.H0, tL_error, false);
                        return;
                    }
                    yx0Var2.dismiss();
                    p31 a = cv7.a();
                    String M0 = ue6.M0(2131753113, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? ue6.M0(2131753114, null) : gl.M2(etb.v0(etb.xj, atbVar), ue6.a0(null, null, 2131753115, str3))).j();
                }
            }
        });
    }
}
