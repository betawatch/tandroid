// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz1 implements bk, vd {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yz1(b02 b02Var, View view, Object obj, String str, Object obj2, hu6 hu6Var, boolean z) {
        this.c = b02Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = hu6Var;
        this.b = z;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        ((b02) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (hu6) this.h, this.b);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ai2 ai2Var = (ai2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ai2Var.getClass();
        ai2Var.x0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, ai2Var.e1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ yz1(ai2 ai2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ai2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
