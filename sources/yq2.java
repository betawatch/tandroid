// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yq2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br2 b;

    public /* synthetic */ yq2(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                br2Var.q.dismiss();
                br2Var.q = null;
                br2Var.r = 0;
                if (tL_error == null) {
                    ar2 ar2Var = br2Var.h;
                    if (ar2Var != null) {
                        ar2Var.close();
                        break;
                    }
                } else {
                    br2Var.c.g0(tL_error, false);
                    break;
                }
                break;
            case 1:
                b7d b7dVar = (b7d) obj;
                br2Var.m = false;
                if (b7dVar != null) {
                    br2Var.j.addAll(b7dVar.requests);
                    String str = b7dVar.next_offset;
                    br2Var.k = str;
                    br2Var.l = b7dVar.total_count;
                    br2Var.n = str == null;
                    br2Var.a();
                    ar2 ar2Var2 = br2Var.h;
                    if (ar2Var2 != null) {
                        ar2Var2.O();
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    br2Var.c.g0(tL_error2, false);
                    break;
                }
                break;
        }
    }
}
