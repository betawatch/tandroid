// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                e00 e00Var = (e00) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!rlc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == dlc.h(e00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = e00Var.e2;
                if (runnable != null) {
                    runnable.run();
                }
                e00Var.dismiss();
                break;
            case 1:
                om3 om3Var = (om3) obj;
                lj7 messagesController = om3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    om3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    om3Var.getNotificationsController().T(j2, 3, 0L);
                }
                m41.A(om3Var, !p2, null).j();
                om3Var.finishPreviewFragment();
                break;
            case 2:
                p35 p35Var = (p35) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    p35Var.dismiss();
                    S2.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 3:
                v26 v26Var = (v26) obj;
                v26Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = v26Var.i1;
                ConnectionsManager.getInstance(v26Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new yz4((Object) v26Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                ef8 ef8Var = (ef8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                ef8Var.k0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((re9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
