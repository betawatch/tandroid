// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wu0 implements m28 {
    public final /* synthetic */ long a;
    public final /* synthetic */ m28[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ su0 d;

    public wu0(long j, m28[] m28VarArr, int i, su0 su0Var) {
        this.a = j;
        this.b = m28VarArr;
        this.c = i;
        this.d = su0Var;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dv6 dv6Var;
        int i3 = q28.y0;
        if (i != i3 || (dv6Var = (dv6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (dv6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) dv6Var.f(j);
            m28[] m28VarArr = this.b;
            if (m28VarArr[0] != null) {
                q28.f(this.c).n(m28VarArr[0], i3);
                m28VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}
