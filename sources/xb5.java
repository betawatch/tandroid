// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ xb5(xe5 xe5Var, long j, ce[] ceVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = xe5Var;
        this.b = j;
        this.e = ceVarArr;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                xe5 xe5Var = (xe5) nu7Var;
                ce[] ceVarArr = (ce[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    am.f3(new du0(xe5Var, ceVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    li7.s1(xe5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new rf7((Object) xe5Var, j, (Object) ceVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                li7 li7Var = (li7) nu7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    am.f3(new ig7((Object) li7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.g3(new id7(li7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        am.f3(i41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xb5(li7 li7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = li7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
