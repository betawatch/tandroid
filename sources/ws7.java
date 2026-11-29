// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws7 implements rfc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ c61 b;
    public final /* synthetic */ c61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ my0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ qw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ wqb m;

    public /* synthetic */ ws7(int[] iArr, c61 c61Var, c61 c61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, my0 my0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, qw0 qw0Var, String str2, wqb wqbVar) {
        this.a = iArr;
        this.b = c61Var;
        this.c = c61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = my0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = qw0Var;
        this.l = str2;
        this.m = wqbVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        int[] iArr = this.a;
        c61 c61Var = this.b;
        c61 c61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final my0 my0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final qw0 qw0Var = this.k;
        final String str2 = this.l;
        final wqb wqbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || c61Var.R || c61Var2.R) {
            return;
        }
        final ie ieVar = new ie(3, null, a.b);
        ieVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new lc(b), new kfc() { // from class: ts7
            @Override // kfc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ie.this.dismiss();
                my0 my0Var2 = my0Var;
                if (urlAuthResult2 != null) {
                    my0Var2.dismiss();
                    zs7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, qw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        um8.u(my0Var2.F, my0Var2.J0, tL_error, false);
                        return;
                    }
                    my0Var2.dismiss();
                    d41 a = zs7.a();
                    String M0 = nd6.M0(2131753089, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? nd6.M0(2131753090, null) : hm.L2(brb.v0(brb.xj, wqbVar), nd6.a0(null, null, 2131753091, str3))).j();
                }
            }
        });
    }
}
