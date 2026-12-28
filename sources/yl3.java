// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yl3 implements mj5 {
    public final /* synthetic */ ze a;
    public final /* synthetic */ zm3 b;

    public yl3(zm3 zm3Var, ze zeVar) {
        this.b = zm3Var;
        this.a = zeVar;
    }

    @Override // mj5
    public final void d(nj5 nj5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {nj5Var, null};
        final byte b3 = 0;
        d8f d8fVar = new d8f(this) { // from class: wl3
            public final /* synthetic */ yl3 b;

            {
                this.b = this;
            }

            @Override // d8f
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yl3 yl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        zm3 zm3Var = yl3Var.b;
                        Boolean bool = zm3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zm3Var.K.has_username.booleanValue());
                            uj1 uj1Var = new uj1(bundle);
                            uj1Var.x0 = new fa2(runnable, (byte) 18);
                            zm3Var.presentFragment(uj1Var);
                            eVarArr2[1] = uj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        zm3 zm3Var2 = yl3Var.b;
                        zm3Var2.u5(zm3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new zg3(yl3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        d8f d8fVar2 = new d8f(this) { // from class: wl3
            public final /* synthetic */ yl3 b;

            {
                this.b = this;
            }

            @Override // d8f
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yl3 yl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        zm3 zm3Var = yl3Var.b;
                        Boolean bool = zm3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zm3Var.K.has_username.booleanValue());
                            uj1 uj1Var = new uj1(bundle);
                            uj1Var.x0 = new fa2(runnable, (byte) 18);
                            zm3Var.presentFragment(uj1Var);
                            eVarArr2[1] = uj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        zm3 zm3Var2 = yl3Var.b;
                        zm3Var2.u5(zm3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new zg3(yl3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        ze zeVar = this.a;
        Utilities.v(0, d8fVar, d8fVar2, new wze((Object) this, (Object) zeVar, j, (byte) 2), new d8f(this) { // from class: xl3
            public final /* synthetic */ yl3 b;

            {
                this.b = this;
            }

            @Override // d8f
            public final void a(Object obj) {
                byte b5 = b;
                yl3 yl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zm3 zm3Var = yl3Var.b;
                        if (zm3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            qzc b22 = zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L));
                            gj7 messagesController = zm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zm3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, zm3Var, bool == null || !bool.booleanValue(), true, null, runnable, new cg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zm3 zm3Var2 = yl3Var.b;
                        if (zm3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            gj7 messagesController2 = zm3Var2.getMessagesController();
                            long j2 = j;
                            zm3Var2.getMessagesController().k5(j2, b6f.h(zm3Var2.getAccountInstance().a).f(), lf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zm3Var2.K.user_admin_rights), null, false, zm3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new d8f(this) { // from class: xl3
            public final /* synthetic */ yl3 b;

            {
                this.b = this;
            }

            @Override // d8f
            public final void a(Object obj) {
                byte b5 = b2;
                yl3 yl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zm3 zm3Var = yl3Var.b;
                        if (zm3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            qzc b22 = zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L));
                            gj7 messagesController = zm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zm3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.k5(j, b22, tL_chatAdminRights, null, false, zm3Var, bool == null || !bool.booleanValue(), true, null, runnable, new cg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zm3 zm3Var2 = yl3Var.b;
                        if (zm3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            gj7 messagesController2 = zm3Var2.getMessagesController();
                            long j2 = j;
                            zm3Var2.getMessagesController().k5(j2, b6f.h(zm3Var2.getAccountInstance().a).f(), lf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zm3Var2.K.user_admin_rights), null, false, zm3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new yze((Object) this, (Object) zeVar, j, (Object) eVarArr, (byte) 3));
    }
}
