// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w75 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w75(e85 e85Var, b85 b85Var, m55 m55Var, boolean z, z55 z55Var) {
        this.c = e85Var;
        this.d = b85Var;
        this.e = m55Var;
        this.b = z;
        this.f = z55Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                e85 e85Var = (e85) obj5;
                b85 b85Var = (b85) obj4;
                m55 m55Var = (m55) obj3;
                z55 z55Var = (z55) obj2;
                byte[] bArr = (byte[]) obj;
                if (!e85Var.i(b85Var) && e85Var.A(b85Var)) {
                    moe moeVar = new moe();
                    moeVar.session_id = b85Var.a.id;
                    moeVar.msg_id = b85Var.b;
                    moeVar.app_request_id = b85Var.d;
                    boolean z = this.b;
                    moeVar.declined = z;
                    moeVar.challenge_answer = bArr;
                    e85Var.f.sendRequestTyped(moeVar, new mc((byte) 0), new v75(e85Var, bArr, b85Var, m55Var, z, z55Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    m55Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                bta btaVar = (bta) obj5;
                o11 o11Var = (o11) obj4;
                Runnable runnable = (Runnable) obj3;
                bf bfVar = (bf) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    o11Var.c(false);
                    bfVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    yhf h = yhf.h(btaVar.a);
                    h.y = null;
                    h.u(false);
                    btaVar.a2(this.b, o11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ w75(bta btaVar, boolean z, o11 o11Var, Runnable runnable, bf bfVar) {
        this.c = btaVar;
        this.b = z;
        this.d = o11Var;
        this.e = runnable;
        this.f = bfVar;
    }
}
