// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                    if (!bkc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == njc.h(e00Var.a).e()) {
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
                bm3 bm3Var = (bm3) obj;
                xi7 messagesController = bm3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    bm3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    bm3Var.getNotificationsController().T(j2, 3, 0L);
                }
                m41.A(bm3Var, !p2, null).j();
                bm3Var.finishPreviewFragment();
                break;
            case 2:
                a35 a35Var = (a35) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    a35Var.dismiss();
                    S2.presentFragment(ProfileActivity.a3(j));
                    break;
                }
                break;
            case 3:
                z16 z16Var = (z16) obj;
                z16Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = z16Var.i1;
                ConnectionsManager.getInstance(z16Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new kz4((Object) z16Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                ie8 ie8Var = (ie8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                ie8Var.j0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((vd9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
