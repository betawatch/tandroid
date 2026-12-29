// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zq2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr2 b;

    public /* synthetic */ zq2(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cr2Var.q.dismiss();
                cr2Var.q = null;
                cr2Var.r = 0;
                if (tL_error == null) {
                    br2 br2Var = cr2Var.h;
                    if (br2Var != null) {
                        br2Var.close();
                        break;
                    }
                } else {
                    cr2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                v9d v9dVar = (v9d) obj;
                cr2Var.m = false;
                if (v9dVar != null) {
                    cr2Var.j.addAll(v9dVar.requests);
                    String str = v9dVar.next_offset;
                    cr2Var.k = str;
                    cr2Var.l = v9dVar.total_count;
                    cr2Var.n = str == null;
                    cr2Var.a();
                    br2 br2Var2 = cr2Var.h;
                    if (br2Var2 != null) {
                        br2Var2.O();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    cr2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
