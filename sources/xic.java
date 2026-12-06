// default package

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xic extends hw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ UserInfoActivity G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xic(UserInfoActivity userInfoActivity, Context context, String str, int i, nvb nvbVar) {
        super(context, str, true, false, i, nvbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override // hw3
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.f0(true);
                break;
            case 1:
                userInfoActivity.f0(true);
                break;
            default:
                userInfoActivity.f0(true);
                userInfoActivity.j0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xic(UserInfoActivity userInfoActivity, Context context, String str, nvb nvbVar, byte b) {
        super(context, str, false, false, -1, nvbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
