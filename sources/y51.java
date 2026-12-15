// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;

    public /* synthetic */ y51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a61 a61Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: x51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        switch (b3) {
                            case 0:
                                int i = a61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    a61Var2.b.add(tL_businessChatLink);
                                    rv7.f(i).k(128, new Object[0]);
                                    rv7.f(i).k(rv7.M1, tL_businessChatLink);
                                    a61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = a61Var2.b;
                                int i2 = a61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    lj7.s1(i2).k4(businesschatlinks.users, false);
                                    lj7.s1(i2).d4(businesschatlinks.chats, false);
                                    zl7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    rv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    bg4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                a61Var2.c = false;
                                a61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: x51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        switch (b32) {
                            case 0:
                                int i = a61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    a61Var2.b.add(tL_businessChatLink);
                                    rv7.f(i).k(128, new Object[0]);
                                    rv7.f(i).k(rv7.M1, tL_businessChatLink);
                                    a61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = a61Var2.b;
                                int i2 = a61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    lj7.s1(i2).k4(businesschatlinks.users, false);
                                    lj7.s1(i2).d4(businesschatlinks.chats, false);
                                    zl7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    rv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    bg4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                a61Var2.c = false;
                                a61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
