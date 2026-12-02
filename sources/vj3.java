// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vj3 implements wf5 {
    public final /* synthetic */ hd a;
    public final /* synthetic */ yk3 b;

    public vj3(yk3 yk3Var, hd hdVar) {
        this.b = yk3Var;
        this.a = hdVar;
    }

    @Override // wf5
    public final void a(xf5 xf5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {xf5Var, null};
        final byte b3 = 0;
        vhc vhcVar = new vhc(this) { // from class: tj3
            public final /* synthetic */ vj3 b;

            {
                this.b = this;
            }

            @Override // vhc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vj3 vj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        yk3 yk3Var = vj3Var.b;
                        Boolean bool = yk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yk3Var.H.has_username.booleanValue());
                            ui1 ui1Var = new ui1(bundle);
                            ui1Var.v0 = new o92(runnable, (byte) 18);
                            yk3Var.presentFragment(ui1Var);
                            eVarArr2[1] = ui1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        yk3 yk3Var2 = vj3Var.b;
                        yk3Var2.m5(yk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new bi3(vj3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        final byte b4 = 1;
        vhc vhcVar2 = new vhc(this) { // from class: tj3
            public final /* synthetic */ vj3 b;

            {
                this.b = this;
            }

            @Override // vhc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vj3 vj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        yk3 yk3Var = vj3Var.b;
                        Boolean bool = yk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yk3Var.H.has_username.booleanValue());
                            ui1 ui1Var = new ui1(bundle);
                            ui1Var.v0 = new o92(runnable, (byte) 18);
                            yk3Var.presentFragment(ui1Var);
                            eVarArr2[1] = ui1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        yk3 yk3Var2 = vj3Var.b;
                        yk3Var2.m5(yk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new bi3(vj3Var, eVarArr2, (byte) 4));
                        break;
                }
            }
        };
        hd hdVar = this.a;
        Utilities.u(0, vhcVar, vhcVar2, new v9c((Object) this, (Object) hdVar, j, (byte) 2), new vhc(this) { // from class: uj3
            public final /* synthetic */ vj3 b;

            {
                this.b = this;
            }

            @Override // vhc
            public final void a(Object obj) {
                byte b5 = b;
                vj3 vj3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yk3 yk3Var = vj3Var.b;
                        if (yk3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I));
                            fg7 messagesController = yk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, yk3Var, bool == null || !bool.booleanValue(), true, null, runnable, new sd(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yk3 yk3Var2 = vj3Var.b;
                        if (yk3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            fg7 messagesController2 = yk3Var2.getMessagesController();
                            long j2 = j;
                            yk3Var2.getMessagesController().d5(j2, dgc.h(yk3Var2.getAccountInstance().a).f(), te2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, yk3Var2.H.user_admin_rights), null, false, yk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new vhc(this) { // from class: uj3
            public final /* synthetic */ vj3 b;

            {
                this.b = this;
            }

            @Override // vhc
            public final void a(Object obj) {
                byte b5 = b2;
                vj3 vj3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yk3 yk3Var = vj3Var.b;
                        if (yk3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I));
                            fg7 messagesController = yk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, yk3Var, bool == null || !bool.booleanValue(), true, null, runnable, new sd(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yk3 yk3Var2 = vj3Var.b;
                        if (yk3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            fg7 messagesController2 = yk3Var2.getMessagesController();
                            long j2 = j;
                            yk3Var2.getMessagesController().d5(j2, dgc.h(yk3Var2.getAccountInstance().a).f(), te2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, yk3Var2.H.user_admin_rights), null, false, yk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new x9c((Object) this, (Object) hdVar, j, (Object) eVarArr, (byte) 3));
    }
}
