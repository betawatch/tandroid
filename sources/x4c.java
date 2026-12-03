// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x4c implements de2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ q5c b;

    public x4c(q5c q5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = q5cVar;
        this.a = tL_forumTopic;
    }

    @Override // de2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // de2
    public final void j() {
        int i;
        int i2;
        q5c q5cVar = this.b;
        q5cVar.finishPreviewFragment();
        yg7 messagesController = q5cVar.getMessagesController();
        long j = q5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        q5cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (b41.a(q5cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            b41.z(q5cVar, i, i2, q5cVar.getResourceProvider()).j();
        }
    }

    @Override // de2
    public final void p() {
        this.b.finishPreviewFragment();
        ol.e3(new heb(this, this.a, (byte) 21), 500L);
    }

    @Override // de2
    public final void q() {
        int i;
        q5c q5cVar = this.b;
        i = ((e) q5cVar).currentAccount;
        SharedPreferences sharedPreferences = yg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = q5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(eu7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + eu7.p(-j, tL_forumTopic.id, false), z2).apply();
        q5cVar.finishPreviewFragment();
        if (b41.a(q5cVar)) {
            b41.S(z ? 1 : 0, q5cVar.getResourceProvider(), q5cVar).j();
        }
    }

    @Override // de2
    public final void s(int i) {
        q5c q5cVar = this.b;
        long j = q5cVar.a;
        q5cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            q5cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (b41.a(q5cVar)) {
                b41.z(q5cVar, 5, i, q5cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (q5cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            q5cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (b41.a(q5cVar)) {
            b41.z(q5cVar, 4, i, q5cVar.getResourceProvider()).j();
        }
    }

    @Override // de2
    public final void i() {
    }
}
