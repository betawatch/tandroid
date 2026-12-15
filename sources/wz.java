// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    if (!tlc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == glc.h(e00Var.a).e()) {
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
                mj7 messagesController = om3Var.getMessagesController();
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
                q35 q35Var = (q35) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    q35Var.dismiss();
                    S2.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 3:
                w26 w26Var = (w26) obj;
                w26Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = w26Var.i1;
                ConnectionsManager.getInstance(w26Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new zz4((Object) w26Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                ff8 ff8Var = (ff8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                ff8Var.k0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((se9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
