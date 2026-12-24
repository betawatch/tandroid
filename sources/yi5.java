// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ f38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ yi5(yl5 yl5Var, long j, ef[] efVarArr, TLRPC.User user, boolean z, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.d = yl5Var;
        this.b = j;
        this.e = efVarArr;
        this.f = user;
        this.c = z;
        this.g = tLMethod_phone_inviteToGroupCall;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                yl5 yl5Var = (yl5) f38Var;
                ef[] efVarArr = (ef[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    cn.g3(new rv0(yl5Var, efVarArr, this.c, tL_error, j, tLMethod_phone_inviteToGroupCall));
                    break;
                } else {
                    pq7.v1(yl5Var.m1.a).d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new qn7((Object) yl5Var, j, (Object) efVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                pq7 pq7Var = (pq7) f38Var;
                h31 h31Var = (h31) obj2;
                e eVar = (e) obj;
                TLMethod_channels_editBanned tLMethod_channels_editBanned = (TLMethod_channels_editBanned) tLMethod;
                if (tL_error != null) {
                    cn.g3(new oo7((Object) pq7Var, (Object) tL_error, (Object) eVar, (Object) tLMethod_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.h3(new nl7(pq7Var, this.b, (byte) 17), 1000L);
                    if (h31Var != null) {
                        cn.g3(h31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yi5(pq7 pq7Var, long j, h31 h31Var, e eVar, TLMethod_channels_editBanned tLMethod_channels_editBanned, boolean z) {
        this.d = pq7Var;
        this.b = j;
        this.e = h31Var;
        this.f = eVar;
        this.g = tLMethod_channels_editBanned;
        this.c = z;
    }
}
