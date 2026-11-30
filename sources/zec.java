// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zec extends nu3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zec(UserInfoActivity userInfoActivity, Context context, String str, int i, trb trbVar) {
        super(context, str, true, false, i, trbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // nu3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.e0(true);
                break;
            case 1:
                userInfoActivity.e0(true);
                break;
            default:
                userInfoActivity.e0(true);
                userInfoActivity.i0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zec(UserInfoActivity userInfoActivity, Context context, String str, trb trbVar, byte b) {
        super(context, str, false, false, -1, trbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
