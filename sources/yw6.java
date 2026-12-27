// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yw6 implements ti6 {
    public final /* synthetic */ hx6 a;

    public yw6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override // ti6
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.r0(tL_chatInviteExported);
    }

    @Override // ti6
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        hx6 hx6Var = this.a;
        ArrayList arrayList = hx6Var.m0;
        if (tLObject instanceof kkc) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ((kkc) tLObject).invite;
            hx6Var.n0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (!tL_chatInviteExported2.revoked) {
                        arrayList.set(i, tL_chatInviteExported2);
                        hx6Var.w0(true);
                        return;
                    } else {
                        zw6 t0 = hx6Var.t0();
                        arrayList.remove(i);
                        hx6Var.n0.add(0, tL_chatInviteExported2);
                        hx6Var.v0(t0);
                        return;
                    }
                }
            }
        }
    }

    @Override // ti6
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            an.i3(new bt6((Object) this, (Object) tLObject, (byte) 11), 200L);
        }
    }
}
