// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yz8 extends bva {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(ProfileActivity profileActivity, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.Q0 = profileActivity;
    }

    @Override // bva, pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        super.u(i, f, f2, qb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
