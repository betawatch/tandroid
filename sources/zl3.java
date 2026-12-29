// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zl3 implements oj5 {
    public final /* synthetic */ ze a;
    public final /* synthetic */ an3 b;

    public zl3(an3 an3Var, ze zeVar) {
        this.b = an3Var;
        this.a = zeVar;
    }

    @Override // oj5
    public final void d(pj5 pj5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {pj5Var, null};
        final byte b3 = 0;
        ubf ubfVar = new ubf(this) { // from class: xl3
            public final /* synthetic */ zl3 b;

            {
                this.b = this;
            }

            @Override // ubf
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zl3 zl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        an3 an3Var = zl3Var.b;
                        Boolean bool = an3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", an3Var.K.has_username.booleanValue());
                            vj1 vj1Var = new vj1(bundle);
                            vj1Var.x0 = new ga2(runnable, (byte) 18);
                            an3Var.presentFragment(vj1Var);
                            eVarArr2[1] = vj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        an3 an3Var2 = zl3Var.b;
                        an3Var2.u5(an3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new ah3(zl3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        ubf ubfVar2 = new ubf(this) { // from class: xl3
            public final /* synthetic */ zl3 b;

            {
                this.b = this;
            }

            @Override // ubf
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zl3 zl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        an3 an3Var = zl3Var.b;
                        Boolean bool = an3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", an3Var.K.has_username.booleanValue());
                            vj1 vj1Var = new vj1(bundle);
                            vj1Var.x0 = new ga2(runnable, (byte) 18);
                            an3Var.presentFragment(vj1Var);
                            eVarArr2[1] = vj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        an3 an3Var2 = zl3Var.b;
                        an3Var2.u5(an3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new ah3(zl3Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        ze zeVar = this.a;
        Utilities.v(0, ubfVar, ubfVar2, new i3f((Object) this, (Object) zeVar, j, (byte) 2), new ubf(this) { // from class: yl3
            public final /* synthetic */ zl3 b;

            {
                this.b = this;
            }

            @Override // ubf
            public final void a(Object obj) {
                byte b5 = b;
                zl3 zl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        an3 an3Var = zl3Var.b;
                        if (an3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            k2d b22 = an3Var.getMessagesController().b2(Long.valueOf(an3Var.L));
                            mk7 messagesController = an3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = an3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, b22, tL_chatAdminRights, null, false, an3Var, bool == null || !bool.booleanValue(), true, null, runnable, new cg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        an3 an3Var2 = zl3Var.b;
                        if (an3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            mk7 messagesController2 = an3Var2.getMessagesController();
                            long j2 = j;
                            an3Var2.getMessagesController().i5(j2, t9f.h(an3Var2.getAccountInstance().a).f(), mf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, an3Var2.K.user_admin_rights), null, false, an3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new ubf(this) { // from class: yl3
            public final /* synthetic */ zl3 b;

            {
                this.b = this;
            }

            @Override // ubf
            public final void a(Object obj) {
                byte b5 = b2;
                zl3 zl3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        an3 an3Var = zl3Var.b;
                        if (an3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            k2d b22 = an3Var.getMessagesController().b2(Long.valueOf(an3Var.L));
                            mk7 messagesController = an3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = an3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.i5(j, b22, tL_chatAdminRights, null, false, an3Var, bool == null || !bool.booleanValue(), true, null, runnable, new cg(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        an3 an3Var2 = zl3Var.b;
                        if (an3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            mk7 messagesController2 = an3Var2.getMessagesController();
                            long j2 = j;
                            an3Var2.getMessagesController().i5(j2, t9f.h(an3Var2.getAccountInstance().a).f(), mf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, an3Var2.K.user_admin_rights), null, false, an3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new k3f((Object) this, (Object) zeVar, j, (Object) eVarArr, (byte) 3));
    }
}
