// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ww8 implements q7, c80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ ww8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // q7
    public final void Q() {
        RectF rectF = ProfileActivity.s7;
        o1a.d(new hp8(this.a, (byte) 5));
    }

    @Override // c80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // c80
    public final void p(int i, int i2) {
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

    @Override // c80
    public final void x() {
        this.a.presentFragment(new z70());
        dismiss();
    }

    @Override // q7
    public final void n() {
    }
}
