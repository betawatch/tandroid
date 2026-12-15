// default package

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa5 implements zmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xa5(fb5 fb5Var, bb5 bb5Var, m85 m85Var, boolean z, z85 z85Var) {
        this.c = fb5Var;
        this.d = bb5Var;
        this.e = m85Var;
        this.b = z;
        this.f = z85Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                fb5 fb5Var = (fb5) obj5;
                bb5 bb5Var = (bb5) obj4;
                m85 m85Var = (m85) obj3;
                z85 z85Var = (z85) obj2;
                byte[] bArr = (byte[]) obj;
                if (!fb5Var.i(bb5Var) && fb5Var.A(bb5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = bb5Var.a.id;
                    tonconnectclaimrequest.msg_id = bb5Var.b;
                    tonconnectclaimrequest.app_request_id = bb5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    fb5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new wa5(fb5Var, bArr, bb5Var, m85Var, z, z85Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    m85Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                t4b t4bVar = (t4b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    u11Var.c(false);
                    deVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    glc h = glc.h(t4bVar.a);
                    h.y = null;
                    h.u(false);
                    t4bVar.W1(this.b, u11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ xa5(t4b t4bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = t4bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}
