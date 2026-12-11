// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx7 implements xkc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ vy0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ zw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ ewb m;

    public /* synthetic */ xx7(int[] iArr, l61 l61Var, l61 l61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, vy0 vy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, zw0 zw0Var, String str2, ewb ewbVar) {
        this.a = iArr;
        this.b = l61Var;
        this.c = l61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = vy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = zw0Var;
        this.l = str2;
        this.m = ewbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        int[] iArr = this.a;
        l61 l61Var = this.b;
        l61 l61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final vy0 vy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final zw0 zw0Var = this.k;
        final String str2 = this.l;
        final ewb ewbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || l61Var.R || l61Var2.R) {
            return;
        }
        final ce ceVar = new ce(3, null, a.b);
        ceVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new sc(b), new qkc() { // from class: ux7
            @Override // qkc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ce.this.dismiss();
                vy0 vy0Var2 = vy0Var;
                if (urlAuthResult2 != null) {
                    vy0Var2.dismiss();
                    ay7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, zw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        zr8.u(vy0Var2.E, vy0Var2.H0, tL_error, false);
                        return;
                    }
                    vy0Var2.dismiss();
                    m41 a = ay7.a();
                    String M0 = jh6.M0(2131753115, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? jh6.M0(2131753116, null) : am.O2(jwb.w0(jwb.vj, ewbVar), jh6.a0(null, null, 2131753117, str3))).j();
                }
            }
        });
    }
}
