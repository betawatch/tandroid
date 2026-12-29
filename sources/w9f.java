// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w9f extends qx3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ UserInfoActivity J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9f(UserInfoActivity userInfoActivity, Context context, String str, int i, ule uleVar) {
        super(context, str, true, false, i, uleVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override // qx3
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.n0(true);
                break;
            case 1:
                userInfoActivity.n0(true);
                break;
            default:
                userInfoActivity.n0(true);
                userInfoActivity.r0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w9f(UserInfoActivity userInfoActivity, Context context, String str, ule uleVar, byte b) {
        super(context, str, false, false, -1, uleVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
