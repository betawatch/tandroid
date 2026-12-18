// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yn3 implements bo5 {
    public final /* synthetic */ ee a;
    public final /* synthetic */ bp3 b;

    public yn3(bp3 bp3Var, ee eeVar) {
        this.b = bp3Var;
        this.a = eeVar;
    }

    @Override // bo5
    public final void a(co5 co5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {co5Var, null};
        final byte b3 = 0;
        yvc yvcVar = new yvc(this) { // from class: wn3
            public final /* synthetic */ yn3 b;

            {
                this.b = this;
            }

            @Override // yvc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yn3 yn3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        bp3 bp3Var = yn3Var.b;
                        Boolean bool = bp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bp3Var.K.has_username.booleanValue());
                            mk1 mk1Var = new mk1(bundle);
                            mk1Var.x0 = new ob2(runnable, (byte) 18);
                            bp3Var.presentFragment(mk1Var);
                            eVarArr2[1] = mk1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        bp3 bp3Var2 = yn3Var.b;
                        bp3Var2.v5(bp3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gj3(yn3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        final byte b4 = 1;
        yvc yvcVar2 = new yvc(this) { // from class: wn3
            public final /* synthetic */ yn3 b;

            {
                this.b = this;
            }

            @Override // yvc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yn3 yn3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        bp3 bp3Var = yn3Var.b;
                        Boolean bool = bp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bp3Var.K.has_username.booleanValue());
                            mk1 mk1Var = new mk1(bundle);
                            mk1Var.x0 = new ob2(runnable, (byte) 18);
                            bp3Var.presentFragment(mk1Var);
                            eVarArr2[1] = mk1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        bp3 bp3Var2 = yn3Var.b;
                        bp3Var2.v5(bp3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gj3(yn3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        ee eeVar = this.a;
        Utilities.u(0, yvcVar, yvcVar2, new pnc((Object) this, (Object) eeVar, j, (byte) 2), new yvc(this) { // from class: xn3
            public final /* synthetic */ yn3 b;

            {
                this.b = this;
            }

            @Override // yvc
            public final void a(Object obj) {
                byte b5 = b;
                yn3 yn3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bp3 bp3Var = yn3Var.b;
                        if (bp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L));
                            ep7 messagesController = bp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bp3 bp3Var2 = yn3Var.b;
                        if (bp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            ep7 messagesController2 = bp3Var2.getMessagesController();
                            long j2 = j;
                            bp3Var2.getMessagesController().e5(j2, ztc.h(bp3Var2.getAccountInstance().a).f(), ah2.w0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bp3Var2.K.user_admin_rights), null, false, bp3Var2, false, true, null, runnable2, new pe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new yvc(this) { // from class: xn3
            public final /* synthetic */ yn3 b;

            {
                this.b = this;
            }

            @Override // yvc
            public final void a(Object obj) {
                byte b5 = b2;
                yn3 yn3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bp3 bp3Var = yn3Var.b;
                        if (bp3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L));
                            ep7 messagesController = bp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bp3Var, bool == null || !bool.booleanValue(), true, null, runnable, new pe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bp3 bp3Var2 = yn3Var.b;
                        if (bp3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            ep7 messagesController2 = bp3Var2.getMessagesController();
                            long j2 = j;
                            bp3Var2.getMessagesController().e5(j2, ztc.h(bp3Var2.getAccountInstance().a).f(), ah2.w0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bp3Var2.K.user_admin_rights), null, false, bp3Var2, false, true, null, runnable2, new pe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new rnc((Object) this, (Object) eeVar, j, (Object) eVarArr, (byte) 3));
    }
}
