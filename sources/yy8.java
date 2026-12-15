// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yy8 implements q7, i80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ yy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // q7
    public final void B() {
        RectF rectF = ProfileActivity.s7;
        k3a.d(new gr8(this.a, (byte) 5));
    }

    @Override // i80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // i80
    public final void v(int i, int i2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // i80
    public final void w() {
        this.a.presentFragment(new f80());
        dismiss();
    }

    @Override // q7
    public final void m() {
    }
}
