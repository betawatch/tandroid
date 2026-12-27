// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w1e extends d6 {
    public final /* synthetic */ a2e a;

    public w1e(a2e a2eVar) {
        this.a = a2eVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        a2e a2eVar = this.a;
        if (i == -1) {
            a2eVar.finishFragment();
            return;
        }
        byte b = 0;
        if (i == 1) {
            String obj = a2eVar.e.getText() == null ? null : a2eVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) a2eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                an.E3(a2eVar.e);
                return;
            }
            if (a2eVar.r) {
                return;
            }
            df dfVar = new df(3, null, a2eVar.getParentActivity());
            dfVar.r(500L);
            a2eVar.r = true;
            y3d y3dVar = new y3d();
            y3dVar.peer = a2eVar.getMessagesController().n1(a2eVar.a);
            y3dVar.title = obj;
            long j = a2eVar.b;
            if (j != 0) {
                y3dVar.icon_emoji_id = j;
                y3dVar.flags |= 8;
            }
            y3dVar.random_id = Utilities.b.nextLong();
            y3dVar.icon_color = a2eVar.I;
            y3dVar.flags |= 1;
            i4 = ((e) a2eVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(y3dVar, new v1e(this, obj, dfVar, b));
            return;
        }
        if (i == 2) {
            String obj2 = a2eVar.e.getText() != null ? a2eVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) a2eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                an.E3(a2eVar.e);
                return;
            }
            if (!a2eVar.x.title.equals(obj2) || a2eVar.x.icon_emoji_id != a2eVar.b) {
                z4d z4dVar = new z4d();
                z4dVar.peer = a2eVar.getMessagesController().n1(a2eVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = a2eVar.x;
                z4dVar.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    z4dVar.title = obj2;
                    z4dVar.flags |= 1;
                }
                long j2 = a2eVar.x.icon_emoji_id;
                long j3 = a2eVar.b;
                if (j2 != j3) {
                    z4dVar.icon_emoji_id = j3;
                    z4dVar.flags |= 2;
                }
                i2 = ((e) a2eVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(z4dVar, new cj2((byte) 0));
            }
            if (a2eVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = a2eVar.x;
                if (tL_forumTopic2.id == 1 && (!r11.d.h) != tL_forumTopic2.hidden) {
                    z4d z4dVar2 = new z4d();
                    z4dVar2.peer = a2eVar.getMessagesController().n1(a2eVar.a);
                    z4dVar2.topic_id = a2eVar.x.id;
                    z4dVar2.hidden = !a2eVar.d.d.h;
                    z4dVar2.flags |= 8;
                    i3 = ((e) a2eVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(z4dVar2, new cj2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = a2eVar.x;
            long j4 = a2eVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (a2eVar.d != null) {
                tL_forumTopic3.hidden = !r12.d.h;
            }
            u2e u2eVar = a2eVar.getMessagesController().m4;
            long j5 = a2eVar.a;
            u2eVar.getMessagesStorage().m2(j5, a2eVar.x, 35);
            u2eVar.z(-j5, true);
            a2eVar.finishFragment();
        }
    }
}
