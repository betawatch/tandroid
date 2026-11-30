// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x2c implements wc2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ r3c b;

    public x2c(r3c r3cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = r3cVar;
        this.a = tL_forumTopic;
    }

    @Override // wc2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // wc2
    public final void m() {
        int i;
        int i2;
        r3c r3cVar = this.b;
        r3cVar.finishPreviewFragment();
        ef7 messagesController = r3cVar.getMessagesController();
        long j = r3cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        r3cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (e31.a(r3cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            e31.z(r3cVar, i, i2, r3cVar.getResourceProvider()).j();
        }
    }

    @Override // wc2
    public final void n() {
        this.b.finishPreviewFragment();
        hl.e3(new pcb(this, this.a, (byte) 20), 500L);
    }

    @Override // wc2
    public final void q() {
        int i;
        r3c r3cVar = this.b;
        i = ((e) r3cVar).currentAccount;
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = r3cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(ls7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + ls7.p(-j, tL_forumTopic.id, false), z2).apply();
        r3cVar.finishPreviewFragment();
        if (e31.a(r3cVar)) {
            e31.S(z ? 1 : 0, r3cVar.getResourceProvider(), r3cVar).j();
        }
    }

    @Override // wc2
    public final void r(int i) {
        r3c r3cVar = this.b;
        long j = r3cVar.a;
        r3cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            r3cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (e31.a(r3cVar)) {
                e31.z(r3cVar, 5, i, r3cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (r3cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            r3cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (e31.a(r3cVar)) {
            e31.z(r3cVar, 4, i, r3cVar.getResourceProvider()).j();
        }
    }

    @Override // wc2
    public final void l() {
    }
}
