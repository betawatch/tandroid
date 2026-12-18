// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y69 implements xg2 {
    public final /* synthetic */ bp3 a;
    public final /* synthetic */ z69 b;

    public y69(z69 z69Var, bp3 bp3Var) {
        this.b = z69Var;
        this.a = bp3Var;
    }

    @Override // xg2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.Q1 = true;
        this.a.removeSelfFromStack();
        v18 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = v18.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // xg2
    public final void a(TLRPC.User user) {
    }
}
