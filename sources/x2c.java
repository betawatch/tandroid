// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x2c extends d6 {
    public final /* synthetic */ b3c a;

    public x2c(b3c b3cVar) {
        this.a = b3cVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        b3c b3cVar = this.a;
        if (i == -1) {
            b3cVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = b3cVar.e.getText() == null ? null : b3cVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) b3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                gl.A3(b3cVar.e);
                return;
            }
            if (b3cVar.r) {
                return;
            }
            hd hdVar = new hd(3, null, b3cVar.getParentActivity());
            hdVar.q(500L);
            b3cVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = b3cVar.getMessagesController().j1(b3cVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = b3cVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = b3cVar.F;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) b3cVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new cs8(this, obj, hdVar, (byte) 26));
            return;
        }
        if (i == 2) {
            String obj2 = b3cVar.e.getText() != null ? b3cVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) b3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                gl.A3(b3cVar.e);
                return;
            }
            if (!b3cVar.x.title.equals(obj2) || b3cVar.x.icon_emoji_id != b3cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = b3cVar.getMessagesController().j1(b3cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = b3cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = b3cVar.x.icon_emoji_id;
                long j3 = b3cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) b3cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ag2((byte) 0));
            }
            if (b3cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = b3cVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = b3cVar.getMessagesController().j1(b3cVar.a);
                    tL_messages_editForumTopic2.topic_id = b3cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !b3cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) b3cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ag2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = b3cVar.x;
            long j4 = b3cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (b3cVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            v3c v3cVar = b3cVar.getMessagesController().h4;
            long j5 = b3cVar.a;
            v3cVar.getMessagesStorage().h2(j5, b3cVar.x, 35);
            v3cVar.y(-j5, true);
            b3cVar.finishFragment();
        }
    }
}
