// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ xc5(xf5 xf5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = xf5Var;
        this.b = j;
        this.e = deVarArr;
        this.f = user;
        this.c = z;
        this.g = invitetogroupcall;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLObject tLObject2 = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                xf5 xf5Var = (xf5) qv7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    bm.f3(new du0(xf5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    oj7.s1(xf5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new ug7((Object) xf5Var, j, (Object) deVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                oj7 oj7Var = (oj7) qv7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    bm.f3(new lh7((Object) oj7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new le7(oj7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xc5(oj7 oj7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = oj7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
