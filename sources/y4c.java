// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y4c implements ee2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ r5c b;

    public y4c(r5c r5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = r5cVar;
        this.a = tL_forumTopic;
    }

    @Override // ee2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // ee2
    public final void j() {
        int i;
        int i2;
        r5c r5cVar = this.b;
        r5cVar.finishPreviewFragment();
        ah7 messagesController = r5cVar.getMessagesController();
        long j = r5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        r5cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (c41.a(r5cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            c41.z(r5cVar, i, i2, r5cVar.getResourceProvider()).j();
        }
    }

    @Override // ee2
    public final void p() {
        this.b.finishPreviewFragment();
        pl.f3(new ieb(this, this.a, (byte) 21), 500L);
    }

    @Override // ee2
    public final void q() {
        int i;
        r5c r5cVar = this.b;
        i = ((e) r5cVar).currentAccount;
        SharedPreferences sharedPreferences = ah7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = r5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(fu7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + fu7.p(-j, tL_forumTopic.id, false), z2).apply();
        r5cVar.finishPreviewFragment();
        if (c41.a(r5cVar)) {
            c41.S(z ? 1 : 0, r5cVar.getResourceProvider(), r5cVar).j();
        }
    }

    @Override // ee2
    public final void s(int i) {
        r5c r5cVar = this.b;
        long j = r5cVar.a;
        r5cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            r5cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (c41.a(r5cVar)) {
                c41.z(r5cVar, 5, i, r5cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (r5cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            r5cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (c41.a(r5cVar)) {
            c41.z(r5cVar, 4, i, r5cVar.getResourceProvider()).j();
        }
    }

    @Override // ee2
    public final void i() {
    }
}
