// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yy8 implements lf2 {
    public final /* synthetic */ am3 a;
    public final /* synthetic */ zy8 b;

    public yy8(zy8 zy8Var, am3 am3Var) {
        this.b = zy8Var;
        this.a = am3Var;
    }

    @Override // lf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        ru7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ru7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override // lf2
    public final void a(TLRPC.User user) {
    }
}
