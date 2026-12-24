// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xz(Object obj, long j, byte b) {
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
                f00 f00Var = (f00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!moc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == znc.h(f00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    }
                }
                Runnable runnable = f00Var.e2;
                if (runnable != null) {
                    runnable.run();
                }
                f00Var.dismiss();
                break;
            case 1:
                om3 om3Var = (om3) obj;
                pk7 messagesController = om3Var.getMessagesController();
                long j2 = this.b;
                boolean r2 = messagesController.r2(j2, 0L, null);
                if (r2) {
                    om3Var.getNotificationsController().T(j2, 4, 0L);
                } else {
                    om3Var.getNotificationsController().T(j2, 3, 0L);
                }
                j41.A(om3Var, !r2, null).j();
                om3Var.finishPreviewFragment();
                break;
            case 2:
                a45 a45Var = (a45) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    a45Var.dismiss();
                    T2.presentFragment(ProfileActivity.d3(j));
                    break;
                }
                break;
            case 3:
                j36 j36Var = (j36) obj;
                j36Var.dismiss();
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                tLMethod_messages_importChatInvite.hash = j36Var.i1;
                ConnectionsManager.getInstance(j36Var.a).sendRequestTyped(tLMethod_messages_importChatInvite, null, new f05((Object) j36Var, this.b, (Object) tLMethod_messages_importChatInvite, (byte) 1), 2);
                break;
            case 4:
                vg8 vg8Var = (vg8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                vg8Var.k0.L(new ProfileActivity(bundle2, null));
                break;
            default:
                ((pg9) obj).f.a(Long.valueOf(j));
                break;
        }
    }
}
