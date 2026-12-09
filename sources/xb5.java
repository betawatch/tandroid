// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ xb5(xe5 xe5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = xe5Var;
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
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xe5 xe5Var = (xe5) zu7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    bm.f3(new du0(xe5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    xi7.s1(xe5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new eg7((Object) xe5Var, j, (Object) deVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                xi7 xi7Var = (xi7) zu7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    bm.f3(new vg7((Object) xi7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ud7(xi7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xb5(xi7 xi7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = xi7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
