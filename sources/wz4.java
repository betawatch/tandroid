// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz4 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wz4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((hh) obj3).a(((c05) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                t26 t26Var = (t26) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ij7.s1(t26Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new o26(t26Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                bm.f3(new eb5(t26Var, tL_error, updates, tL_messages_importChatInvite, (byte) 9));
                break;
            case 2:
                ij7 ij7Var = (ij7) obj4;
                nr2 nr2Var = (nr2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ij7Var.e3(0, j, true);
                }
                nr2Var.a(bool, tL_error2);
                break;
            case 3:
                ij7 ij7Var2 = (ij7) obj4;
                nr2 nr2Var2 = (nr2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ij7Var2.e3(0, j, true);
                }
                nr2Var2.a(bool2, tL_error3);
                break;
            case 4:
                bo6 bo6Var = (bo6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((de) obj4).dismiss();
                if (tL_error4 == null) {
                    bo6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    bo6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                dm9 dm9Var = (dm9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                r3b r3bVar = (r3b) obj;
                u11 u11Var = (u11) obj2;
                u11Var.d();
                a7b.u(dm9Var.a, r3bVar.a).f(r3bVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) dm9Var, (Object) u11Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((q8b) obj4).T0((zhc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ wz4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
