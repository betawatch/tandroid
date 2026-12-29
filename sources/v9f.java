// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9f implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ v9f(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.N = (osb) obj;
                xa xaVar = userInfoActivity.y;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                userInfoActivity.n0(true);
                break;
            default:
                bxb bxbVar = (bxb) obj;
                if (userInfoActivity.O != bxbVar) {
                    userInfoActivity.O = bxbVar;
                    if (bxbVar != null) {
                        eu2.v(null, 2131751156, v41.b0(userInfoActivity), R.raw.contact_check, 36);
                    }
                    userInfoActivity.n0(true);
                    xa xaVar2 = userInfoActivity.y;
                    if (xaVar2 != null) {
                        xaVar2.j3.O(true);
                        break;
                    }
                }
                break;
        }
    }
}
