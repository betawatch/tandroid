// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                                    sv7.f(i).k(128, new Object[0]);
                                    sv7.f(i).k(sv7.M1, tL_businessChatLink);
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
                                    mj7.s1(i2).k4(businesschatlinks.users, false);
                                    mj7.s1(i2).d4(businesschatlinks.chats, false);
                                    am7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    sv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    cg4.g(new RuntimeException("Unexpected response from server!"), true);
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
                                    sv7.f(i).k(128, new Object[0]);
                                    sv7.f(i).k(sv7.M1, tL_businessChatLink);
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
                                    mj7.s1(i2).k4(businesschatlinks.users, false);
                                    mj7.s1(i2).d4(businesschatlinks.chats, false);
                                    am7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    sv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    cg4.g(new RuntimeException("Unexpected response from server!"), true);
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
