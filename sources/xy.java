// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xy(Object obj, long j, byte b) {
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
                fz fzVar = (fz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!ogc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == bgc.h(fzVar.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = fzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                fzVar.dismiss();
                break;
            case 1:
                yk3 yk3Var = (yk3) obj;
                fg7 messagesController = yk3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (p2) {
                    yk3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    yk3Var.getNotificationsController().T(j2, 3, 0L);
                }
                p31.A(yk3Var, !p2, null).j();
                yk3Var.finishPreviewFragment();
                break;
            case 2:
                n05 n05Var = (n05) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    n05Var.dismiss();
                    S2.presentFragment(ProfileActivity.P2(j));
                    break;
                }
                break;
            case 3:
                mz5 mz5Var = (mz5) obj;
                mz5Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = mz5Var.i1;
                ConnectionsManager.getInstance(mz5Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new xx4((Object) mz5Var, this.b, (Object) tL_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                xa8 xa8Var = (xa8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                xa8Var.z0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((ha9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
