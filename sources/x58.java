// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x58 implements ege {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ y71 c;
    public final /* synthetic */ z8d d;
    public final /* synthetic */ d01 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ hy0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ bqd m;

    public /* synthetic */ x58(int[] iArr, y71 y71Var, y71 y71Var2, z8d z8dVar, d01 d01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, hy0 hy0Var, String str2, bqd bqdVar) {
        this.a = iArr;
        this.b = y71Var;
        this.c = y71Var2;
        this.d = z8dVar;
        this.e = d01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = hy0Var;
        this.l = str2;
        this.m = bqdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        int[] iArr = this.a;
        y71 y71Var = this.b;
        y71 y71Var2 = this.c;
        final z8d z8dVar = this.d;
        final d01 d01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final hy0 hy0Var = this.k;
        final String str2 = this.l;
        final bqd bqdVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || y71Var.U || y71Var2.U) {
            return;
        }
        final df dfVar = new df(3, null, a.b);
        dfVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(z8dVar, new oc(b), new xfe() { // from class: t58
            @Override // xfe
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                df.this.dismiss();
                d01 d01Var2 = d01Var;
                if (urlAuthResult2 != null) {
                    d01Var2.dismiss();
                    a68.b(z, num.intValue(), z8dVar, urlAuthResult2, str, urlAuthResult, strArr[0], z2, hy0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        g09.v(d01Var2.H, d01Var2.K0, tL_error, false);
                        return;
                    }
                    d01Var2.dismiss();
                    w51 a = a68.a();
                    String M0 = oo6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? oo6.M0(2131753084, null) : an.Q2(fqd.u0(fqd.pj, bqdVar), oo6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
