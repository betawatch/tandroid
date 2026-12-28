// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vse extends c6 {
    public final /* synthetic */ zse a;

    public vse(zse zseVar) {
        this.a = zseVar;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        zse zseVar = this.a;
        if (i == -1) {
            zseVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = zseVar.e.getText() == null ? null : zseVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) zseVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                nm.E3(zseVar.e);
                return;
            }
            if (zseVar.r) {
                return;
            }
            ze zeVar = new ze(3, null, zseVar.getParentActivity());
            zeVar.r(500L);
            zseVar.r = true;
            awd awdVar = new awd();
            awdVar.peer = zseVar.getMessagesController().n1(zseVar.a);
            awdVar.title = obj;
            long j = zseVar.b;
            if (j != 0) {
                awdVar.icon_emoji_id = j;
                awdVar.flags |= 8;
            }
            awdVar.random_id = Utilities.b.nextLong();
            awdVar.icon_color = zseVar.I;
            awdVar.flags |= 1;
            i4 = ((e) zseVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(awdVar, new zv8(this, obj, zeVar, (byte) 27));
            return;
        }
        if (i == 2) {
            String obj2 = zseVar.e.getText() != null ? zseVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) zseVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                nm.E3(zseVar.e);
                return;
            }
            if (!zseVar.x.title.equals(obj2) || zseVar.x.icon_emoji_id != zseVar.b) {
                bxd bxdVar = new bxd();
                bxdVar.peer = zseVar.getMessagesController().n1(zseVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = zseVar.x;
                bxdVar.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    bxdVar.title = obj2;
                    bxdVar.flags |= 1;
                }
                long j2 = zseVar.x.icon_emoji_id;
                long j3 = zseVar.b;
                if (j2 != j3) {
                    bxdVar.icon_emoji_id = j3;
                    bxdVar.flags |= 2;
                }
                i2 = ((e) zseVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(bxdVar, new ag1((byte) 2));
            }
            if (zseVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = zseVar.x;
                if (tL_forumTopic2.id == 1 && (!r11.d.h) != tL_forumTopic2.hidden) {
                    bxd bxdVar2 = new bxd();
                    bxdVar2.peer = zseVar.getMessagesController().n1(zseVar.a);
                    bxdVar2.topic_id = zseVar.x.id;
                    bxdVar2.hidden = !zseVar.d.d.h;
                    bxdVar2.flags |= 8;
                    i3 = ((e) zseVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(bxdVar2, new ag1((byte) 2));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = zseVar.x;
            long j4 = zseVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (zseVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            tte tteVar = zseVar.getMessagesController().m4;
            long j5 = zseVar.a;
            tteVar.getMessagesStorage().m2(j5, zseVar.x, 35);
            tteVar.z(-j5, true);
            zseVar.finishFragment();
        }
    }
}
