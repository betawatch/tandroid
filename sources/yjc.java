// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yjc implements xg2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ qkc b;

    public yjc(qkc qkcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = qkcVar;
        this.a = tL_forumTopic;
    }

    @Override // xg2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // xg2
    public final void q() {
        int i;
        int i2;
        qkc qkcVar = this.b;
        qkcVar.finishPreviewFragment();
        pq7 messagesController = qkcVar.getMessagesController();
        long j = qkcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean s2 = messagesController.s2(-j, tL_forumTopic.id, null);
        qkcVar.getNotificationsController().G(-j, tL_forumTopic.id, !s2);
        if (d61.a(qkcVar)) {
            if (s2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            d61.z(qkcVar, i, i2, qkcVar.getResourceProvider()).j();
        }
    }

    @Override // xg2
    public final void r() {
        this.b.finishPreviewFragment();
        cn.h3(new y9c(this, this.a, (byte) 8), 500L);
    }

    @Override // xg2
    public final void w() {
        int i;
        qkc qkcVar = this.b;
        i = ((e) qkcVar).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = qkcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(h58.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + h58.p(-j, tL_forumTopic.id, false), z2).apply();
        qkcVar.finishPreviewFragment();
        if (d61.a(qkcVar)) {
            d61.S(z ? 1 : 0, qkcVar.getResourceProvider(), qkcVar).j();
        }
    }

    @Override // xg2
    public final void x(int i) {
        qkc qkcVar = this.b;
        long j = qkcVar.a;
        qkcVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            qkcVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (d61.a(qkcVar)) {
                d61.z(qkcVar, 5, i, qkcVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (qkcVar.getMessagesController().s2(-j, tL_forumTopic.id, null)) {
            qkcVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (d61.a(qkcVar)) {
            d61.z(qkcVar, 4, i, qkcVar.getResourceProvider()).j();
        }
    }

    @Override // xg2
    public final void a() {
    }
}
