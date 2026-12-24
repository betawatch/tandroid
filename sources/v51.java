// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;

    public /* synthetic */ v51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final x51 x51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                bm.g3(new Runnable() { // from class: u51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        x51 x51Var2 = x51Var;
                        switch (b3) {
                            case 0:
                                int i = x51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    x51Var2.b.add(tL_businessChatLink);
                                    xw7.f(i).k(128, new Object[0]);
                                    xw7.f(i).k(xw7.M1, tL_businessChatLink);
                                    x51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = x51Var2.b;
                                int i2 = x51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    pk7.u1(i2).m4(businesschatlinks.users, false);
                                    pk7.u1(i2).f4(businesschatlinks.chats, false);
                                    en7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    xw7.f(i2).k(128, new Object[0]);
                                    x51Var2.f();
                                } else {
                                    zf4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                x51Var2.c = false;
                                x51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.g3(new Runnable() { // from class: u51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        x51 x51Var2 = x51Var;
                        switch (b32) {
                            case 0:
                                int i = x51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    x51Var2.b.add(tL_businessChatLink);
                                    xw7.f(i).k(128, new Object[0]);
                                    xw7.f(i).k(xw7.M1, tL_businessChatLink);
                                    x51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = x51Var2.b;
                                int i2 = x51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    pk7.u1(i2).m4(businesschatlinks.users, false);
                                    pk7.u1(i2).f4(businesschatlinks.chats, false);
                                    en7.a0(i2).q1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    xw7.f(i2).k(128, new Object[0]);
                                    x51Var2.f();
                                } else {
                                    zf4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                x51Var2.c = false;
                                x51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
