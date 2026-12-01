// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx4 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xx4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((mg) obj3).a(((dy4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                mz5 mz5Var = (mz5) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    fg7.s1(mz5Var.a).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    gl.d3(new hz5(mz5Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                gl.d3(new f95(mz5Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                fg7 fg7Var = (fg7) obj4;
                fq2 fq2Var = (fq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    fg7Var.e3(0, j, true);
                }
                fq2Var.a(bool, tL_error2);
                break;
            case 3:
                fg7 fg7Var2 = (fg7) obj4;
                fq2 fq2Var2 = (fq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    fg7Var2.e3(0, j, true);
                }
                fq2Var2.a(bool2, tL_error3);
                break;
            case 4:
                qk6 qk6Var = (qk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error4 == null) {
                    qk6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    qk6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                hi9 hi9Var = (hi9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                zya zyaVar = (zya) obj;
                x01 x01Var = (x01) obj2;
                x01Var.d();
                i2b.u(hi9Var.a, zyaVar.a).f(zyaVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) hi9Var, (Object) x01Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((x3b) obj4).T0((fdc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ xx4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
