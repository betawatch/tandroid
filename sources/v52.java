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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v52 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v52(jnb jnbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = jnbVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // yvc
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
                ((j62) obj3).i0.o((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                xl8 xl8Var = ((uk8) obj3).a;
                TLRPC.User user = xl8Var.H2.getAdapter().A0;
                long j = user != null ? user.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = xl8Var.H2.getAdapter().A0;
                hashMap.put("bot_name", user2 != null ? user2.username : "");
                e eVar = xl8Var.n0.f;
                accountInstance = xl8Var.getAccountInstance();
                long j2 = j;
                noa.R(this.c, xl8Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, xl8Var.s1.a, eVar, this.b);
                xl8Var.F1.setFieldText("");
                xl8Var.U(l.longValue() <= 0);
                l47.d0(xl8Var.g2).w0(j2, false);
                break;
            case 2:
                jnb jnbVar = (jnb) obj3;
                List list = (List) obj2;
                lnb lnbVar = jnbVar.q;
                TLObject c2 = ep7.s1(jnbVar.c).c2(jnbVar.D);
                jnbVar.G = false;
                if (c2 == null) {
                    jnbVar.J = 0;
                    jnbVar.H = "";
                    cm.r(lnbVar);
                    cm.f3(lnbVar);
                    break;
                } else {
                    jnbVar.q(i, list, z);
                    break;
                }
            default:
                final rrc rrcVar = (rrc) obj2;
                final l81 l81Var = new l81(obj3, i, obj, (byte) 7);
                if (!z) {
                    src srcVar = rrcVar.i;
                    if (!rrcVar.a) {
                        TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                        resetauthorization.hash = rrcVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(srcVar.a);
                        final char c3 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(resetauthorization, new RequestDelegate() { // from class: prc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (c3) {
                                    case 0:
                                        rrc rrcVar2 = rrcVar;
                                        rrcVar2.getClass();
                                        cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                        break;
                                    case 1:
                                        rrc rrcVar3 = rrcVar;
                                        rrcVar3.getClass();
                                        cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rrc rrcVar4 = rrcVar;
                                        rrcVar4.getClass();
                                        cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                        updateconnectedbot.deleted = true;
                        updateconnectedbot.bot = ep7.s1(srcVar.a).o1(rrcVar.c);
                        updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                        ConnectionsManager.getInstance(srcVar.a).sendRequest(updateconnectedbot, new RequestDelegate() { // from class: prc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b2) {
                                    case 0:
                                        rrc rrcVar2 = rrcVar;
                                        rrcVar2.getClass();
                                        cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                        break;
                                    case 1:
                                        rrc rrcVar3 = rrcVar;
                                        rrcVar3.getClass();
                                        cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rrc rrcVar4 = rrcVar;
                                        rrcVar4.getClass();
                                        cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    src srcVar2 = rrcVar.i;
                    if (!rrcVar.a) {
                        TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                        changeauthorizationsettings.hash = rrcVar.b;
                        changeauthorizationsettings.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(srcVar2.a).sendRequest(changeauthorizationsettings, new RequestDelegate() { // from class: prc
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                switch (b3) {
                                    case 0:
                                        rrc rrcVar2 = rrcVar;
                                        rrcVar2.getClass();
                                        cm.f3(new qrc(rrcVar2, tLObject, l81Var, tL_error));
                                        break;
                                    case 1:
                                        rrc rrcVar3 = rrcVar;
                                        rrcVar3.getClass();
                                        cm.f3(new qrc(rrcVar3, l81Var, tLObject, tL_error, (byte) 2));
                                        break;
                                    default:
                                        rrc rrcVar4 = rrcVar;
                                        rrcVar4.getClass();
                                        cm.f3(new qrc(rrcVar4, l81Var, tLObject, tL_error, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ep7.s1(srcVar2.a).o1(rrcVar.c);
                        ConnectionsManager.getInstance(srcVar2.a).sendRequestTyped(confirmbotconnection, new tm7(rrcVar, l81Var, (byte) 17));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ v52(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ v52(boolean[] zArr, int i, boolean z, rrc rrcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = rrcVar;
    }
}
