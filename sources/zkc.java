// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zkc extends xw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zkc(UserInfoActivity userInfoActivity, Context context, String str, int i, rxb rxbVar) {
        super(context, str, true, false, i, rxbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // xw3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.g0(true);
                break;
            case 1:
                userInfoActivity.g0(true);
                break;
            default:
                userInfoActivity.g0(true);
                userInfoActivity.k0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zkc(UserInfoActivity userInfoActivity, Context context, String str, rxb rxbVar, byte b) {
        super(context, str, false, false, -1, rxbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
