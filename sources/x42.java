// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x42 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x42(feb febVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = febVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // glc
    public final void a(Object obj) {
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((l52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ie8 ie8Var = ((ed8) obj3).a;
                TLRPC.User user = ie8Var.D2.getAdapter().x0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ie8Var.D2.getAdapter().x0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = ie8Var.j0.f;
                accountInstance = ie8Var.getAccountInstance();
                long j2 = j;
                qfa.R(this.c, ie8Var.b1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ie8Var.o1.a, eVar, this.b);
                ie8Var.B1.setFieldText("");
                ie8Var.U(l.longValue() <= 0);
                dy6.d0(ie8Var.c2).w0(j2, false);
                break;
            case 2:
                feb febVar = (feb) obj3;
                List list = (List) obj2;
                heb hebVar = febVar.q;
                TLObject c2 = xi7.s1(febVar.c).c2(febVar.D);
                febVar.G = false;
                if (c2 == null) {
                    febVar.J = 0;
                    febVar.H = "";
                    bm.r(hebVar);
                    bm.f3(hebVar);
                    break;
                } else {
                    febVar.q(i, list, z);
                    break;
                }
            default:
                final khc khcVar = (khc) obj2;
                final r71 r71Var = new r71(obj3, i, obj, (byte) 7);
                if (!z) {
                    lhc lhcVar = khcVar.i;
                    if (!khcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = khcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lhcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: ihc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        khc khcVar2 = khcVar;
                                        khcVar2.getClass();
                                        bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        khc khcVar3 = khcVar;
                                        khcVar3.getClass();
                                        bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        khc khcVar4 = khcVar;
                                        khcVar4.getClass();
                                        bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = xi7.s1(lhcVar.a).o1(khcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(lhcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: ihc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        khc khcVar2 = khcVar;
                                        khcVar2.getClass();
                                        bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        khc khcVar3 = khcVar;
                                        khcVar3.getClass();
                                        bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        khc khcVar4 = khcVar;
                                        khcVar4.getClass();
                                        bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    lhc lhcVar2 = khcVar.i;
                    if (!khcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = khcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(lhcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: ihc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        khc khcVar2 = khcVar;
                                        khcVar2.getClass();
                                        bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                        break;
                                    case 1:
                                        khc khcVar3 = khcVar;
                                        khcVar3.getClass();
                                        bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        khc khcVar4 = khcVar;
                                        khcVar4.getClass();
                                        bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = xi7.s1(lhcVar2.a).o1(khcVar.c);
                        ConnectionsManager.getInstance(lhcVar2.a).sendRequestTyped(confirmbotconnection, new lg7(khcVar, r71Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ x42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ x42(boolean[] zArr, int i, boolean z, khc khcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = khcVar;
    }
}
