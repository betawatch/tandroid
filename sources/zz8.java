// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zz8 extends cva {
    public final /* synthetic */ ProfileActivity Q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz8(ProfileActivity profileActivity, Context context, ayb aybVar) {
        super(context, aybVar);
        this.Q0 = profileActivity;
    }

    @Override // cva, qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        super.u(i, f, f2, rb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
