// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yk3 implements ji5 {
    public final /* synthetic */ de a;
    public final /* synthetic */ bm3 b;

    public yk3(bm3 bm3Var, de deVar) {
        this.b = bm3Var;
        this.a = deVar;
    }

    @Override // ji5
    public final void a(ki5 ki5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {ki5Var, null};
        final byte b3 = 0;
        glc glcVar = new glc(this) { // from class: wk3
            public final /* synthetic */ yk3 b;

            {
                this.b = this;
            }

            @Override // glc
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yk3 yk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        bm3 bm3Var = yk3Var.b;
                        Boolean bool = bm3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bm3Var.H.has_username.booleanValue());
                            rj1 rj1Var = new rj1(bundle);
                            rj1Var.v0 = new ka2(runnable, (byte) 18);
                            bm3Var.presentFragment(rj1Var);
                            eVarArr2[1] = rj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        bm3 bm3Var2 = yk3Var.b;
                        bm3Var2.m5(bm3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gg3(yk3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        final byte b4 = 1;
        glc glcVar2 = new glc(this) { // from class: wk3
            public final /* synthetic */ yk3 b;

            {
                this.b = this;
            }

            @Override // glc
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yk3 yk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        bm3 bm3Var = yk3Var.b;
                        Boolean bool = bm3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bm3Var.H.has_username.booleanValue());
                            rj1 rj1Var = new rj1(bundle);
                            rj1Var.v0 = new ka2(runnable, (byte) 18);
                            bm3Var.presentFragment(rj1Var);
                            eVarArr2[1] = rj1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        bm3 bm3Var2 = yk3Var.b;
                        bm3Var2.m5(bm3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gg3(yk3Var, eVarArr2, (byte) 5));
                        break;
                }
            }
        };
        de deVar = this.a;
        Utilities.u(0, glcVar, glcVar2, new bdc((Object) this, (Object) deVar, j, (byte) 2), new glc(this) { // from class: xk3
            public final /* synthetic */ yk3 b;

            {
                this.b = this;
            }

            @Override // glc
            public final void a(Object obj) {
                byte b5 = b;
                yk3 yk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bm3 bm3Var = yk3Var.b;
                        if (bm3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I));
                            xi7 messagesController = bm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bm3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bm3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bm3 bm3Var2 = yk3Var.b;
                        if (bm3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            xi7 messagesController2 = bm3Var2.getMessagesController();
                            long j2 = j;
                            bm3Var2.getMessagesController().e5(j2, njc.h(bm3Var2.getAccountInstance().a).f(), pf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bm3Var2.H.user_admin_rights), null, false, bm3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new glc(this) { // from class: xk3
            public final /* synthetic */ yk3 b;

            {
                this.b = this;
            }

            @Override // glc
            public final void a(Object obj) {
                byte b5 = b2;
                yk3 yk3Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bm3 bm3Var = yk3Var.b;
                        if (bm3Var.H.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            TLRPC.User X1 = bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I));
                            xi7 messagesController = bm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bm3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bm3Var, bool == null || !bool.booleanValue(), true, null, runnable, new oe(runnable, (byte) 14));
                            break;
                        }
                        break;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bm3 bm3Var2 = yk3Var.b;
                        if (bm3Var2.H.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            xi7 messagesController2 = bm3Var2.getMessagesController();
                            long j2 = j;
                            bm3Var2.getMessagesController().e5(j2, njc.h(bm3Var2.getAccountInstance().a).f(), pf2.p0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bm3Var2.H.user_admin_rights), null, false, bm3Var2, false, true, null, runnable2, new oe(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new ddc((Object) this, (Object) deVar, j, (Object) eVarArr, (byte) 3));
    }
}
