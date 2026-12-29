// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yve extends c6 {
    public final /* synthetic */ cwe a;

    public yve(cwe cweVar) {
        this.a = cweVar;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        cwe cweVar = this.a;
        if (i == -1) {
            cweVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = cweVar.e.getText() == null ? null : cweVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) cweVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                nm.E3(cweVar.e);
                return;
            }
            if (cweVar.r) {
                return;
            }
            ze zeVar = new ze(3, null, cweVar.getParentActivity());
            zeVar.r(500L);
            cweVar.r = true;
            vyd vydVar = new vyd();
            vydVar.peer = cweVar.getMessagesController().n1(cweVar.a);
            vydVar.title = obj;
            long j = cweVar.b;
            if (j != 0) {
                vydVar.icon_emoji_id = j;
                vydVar.flags |= 8;
            }
            vydVar.random_id = Utilities.b.nextLong();
            vydVar.icon_color = cweVar.I;
            vydVar.flags |= 1;
            i4 = ((e) cweVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(vydVar, new xve(this, obj, zeVar, (byte) 0));
            return;
        }
        if (i == 2) {
            String obj2 = cweVar.e.getText() != null ? cweVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) cweVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                nm.E3(cweVar.e);
                return;
            }
            if (!cweVar.x.title.equals(obj2) || cweVar.x.icon_emoji_id != cweVar.b) {
                wzd wzdVar = new wzd();
                wzdVar.peer = cweVar.getMessagesController().n1(cweVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = cweVar.x;
                wzdVar.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    wzdVar.title = obj2;
                    wzdVar.flags |= 1;
                }
                long j2 = cweVar.x.icon_emoji_id;
                long j3 = cweVar.b;
                if (j2 != j3) {
                    wzdVar.icon_emoji_id = j3;
                    wzdVar.flags |= 2;
                }
                i2 = ((e) cweVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(wzdVar, new bg1((byte) 2));
            }
            if (cweVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = cweVar.x;
                if (tL_forumTopic2.id == 1 && (!r11.d.h) != tL_forumTopic2.hidden) {
                    wzd wzdVar2 = new wzd();
                    wzdVar2.peer = cweVar.getMessagesController().n1(cweVar.a);
                    wzdVar2.topic_id = cweVar.x.id;
                    wzdVar2.hidden = !cweVar.d.d.h;
                    wzdVar2.flags |= 8;
                    i3 = ((e) cweVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(wzdVar2, new bg1((byte) 2));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = cweVar.x;
            long j4 = cweVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (cweVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            wwe wweVar = cweVar.getMessagesController().m4;
            long j5 = cweVar.a;
            wweVar.getMessagesStorage().n2(j5, cweVar.x, 35);
            wweVar.z(-j5, true);
            cweVar.finishFragment();
        }
    }
}
