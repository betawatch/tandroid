// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vo3 implements xo5 {
    public final /* synthetic */ df a;
    public final /* synthetic */ yp3 b;

    public vo3(yp3 yp3Var, df dfVar) {
        this.b = yp3Var;
        this.a = dfVar;
    }

    @Override // xo5
    public final void a(yo5 yo5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {yo5Var, null};
        final byte b3 = 0;
        ege egeVar = new ege(this) { // from class: to3
            public final /* synthetic */ vo3 b;

            {
                this.b = this;
            }

            @Override // ege
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vo3 vo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        yp3 yp3Var = vo3Var.b;
                        Boolean bool = yp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yp3Var.K.has_username.booleanValue());
                            el1 el1Var = new el1(bundle);
                            el1Var.x0 = new gc2(runnable, (byte) 18);
                            yp3Var.presentFragment(el1Var);
                            eVarArr2[1] = el1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        yp3 yp3Var2 = vo3Var.b;
                        yp3Var2.u5(yp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new tj3(vo3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        ege egeVar2 = new ege(this) { // from class: to3
            public final /* synthetic */ vo3 b;

            {
                this.b = this;
            }

            @Override // ege
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                vo3 vo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        yp3 yp3Var = vo3Var.b;
                        Boolean bool = yp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", yp3Var.K.has_username.booleanValue());
                            el1 el1Var = new el1(bundle);
                            el1Var.x0 = new gc2(runnable, (byte) 18);
                            yp3Var.presentFragment(el1Var);
                            eVarArr2[1] = el1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        yp3 yp3Var2 = vo3Var.b;
                        yp3Var2.u5(yp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new tj3(vo3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        df dfVar = this.a;
        Utilities.u(0, egeVar, egeVar2, new n7e((Object) this, (Object) dfVar, j, (byte) 2), new ege(this) { // from class: uo3
            public final /* synthetic */ vo3 b;

            {
                this.b = this;
            }

            @Override // ege
            public final void a(Object obj) {
                byte b5 = b;
                vo3 vo3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yp3 yp3Var = vo3Var.b;
                        if (yp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.L));
                            wp7 messagesController = yp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, yp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yp3 yp3Var2 = vo3Var.b;
                        if (yp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            wp7 messagesController2 = yp3Var2.getMessagesController();
                            long j2 = j;
                            yp3Var2.getMessagesController().k5(j2, aee.h(yp3Var2.getAccountInstance().a).f(), th2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, yp3Var2.K.user_admin_rights), null, false, yp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new ege(this) { // from class: uo3
            public final /* synthetic */ vo3 b;

            {
                this.b = this;
            }

            @Override // ege
            public final void a(Object obj) {
                byte b5 = b2;
                vo3 vo3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        yp3 yp3Var = vo3Var.b;
                        if (yp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.L));
                            wp7 messagesController = yp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = yp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, yp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        yp3 yp3Var2 = vo3Var.b;
                        if (yp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            wp7 messagesController2 = yp3Var2.getMessagesController();
                            long j2 = j;
                            yp3Var2.getMessagesController().k5(j2, aee.h(yp3Var2.getAccountInstance().a).f(), th2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, yp3Var2.K.user_admin_rights), null, false, yp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new p7e((Object) this, (Object) dfVar, j, (Object) eVarArr, (byte) 3));
    }
}
