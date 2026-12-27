// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wo3 implements zo5 {
    public final /* synthetic */ df a;
    public final /* synthetic */ zp3 b;

    public wo3(zp3 zp3Var, df dfVar) {
        this.b = zp3Var;
        this.a = dfVar;
    }

    @Override // zo5
    public final void a(ap5 ap5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {ap5Var, null};
        final byte b3 = 0;
        qhe qheVar = new qhe(this) { // from class: uo3
            public final /* synthetic */ wo3 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                wo3 wo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        zp3 zp3Var = wo3Var.b;
                        Boolean bool = zp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zp3Var.K.has_username.booleanValue());
                            fl1 fl1Var = new fl1(bundle);
                            fl1Var.x0 = new hc2(runnable, (byte) 18);
                            zp3Var.presentFragment(fl1Var);
                            eVarArr2[1] = fl1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        zp3 zp3Var2 = wo3Var.b;
                        zp3Var2.u5(zp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new uj3(wo3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        qhe qheVar2 = new qhe(this) { // from class: uo3
            public final /* synthetic */ wo3 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                wo3 wo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        zp3 zp3Var = wo3Var.b;
                        Boolean bool = zp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zp3Var.K.has_username.booleanValue());
                            fl1 fl1Var = new fl1(bundle);
                            fl1Var.x0 = new hc2(runnable, (byte) 18);
                            zp3Var.presentFragment(fl1Var);
                            eVarArr2[1] = fl1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        zp3 zp3Var2 = wo3Var.b;
                        zp3Var2.u5(zp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new uj3(wo3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        df dfVar = this.a;
        Utilities.u(0, qheVar, qheVar2, new z8e((Object) this, (Object) dfVar, j, (byte) 2), new qhe(this) { // from class: vo3
            public final /* synthetic */ wo3 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b5 = b;
                wo3 wo3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zp3 zp3Var = wo3Var.b;
                        if (zp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L));
                            kq7 messagesController = zp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, zp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zp3 zp3Var2 = wo3Var.b;
                        if (zp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            kq7 messagesController2 = zp3Var2.getMessagesController();
                            long j2 = j;
                            zp3Var2.getMessagesController().k5(j2, mfe.h(zp3Var2.getAccountInstance().a).f(), uh2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zp3Var2.K.user_admin_rights), null, false, zp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new qhe(this) { // from class: vo3
            public final /* synthetic */ wo3 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b5 = b2;
                wo3 wo3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zp3 zp3Var = wo3Var.b;
                        if (zp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User b22 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L));
                            kq7 messagesController = zp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, zp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pf(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zp3 zp3Var2 = wo3Var.b;
                        if (zp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            kq7 messagesController2 = zp3Var2.getMessagesController();
                            long j2 = j;
                            zp3Var2.getMessagesController().k5(j2, mfe.h(zp3Var2.getAccountInstance().a).f(), uh2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zp3Var2.K.user_admin_rights), null, false, zp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new b9e((Object) this, (Object) dfVar, j, (Object) eVarArr, (byte) 3));
    }
}
