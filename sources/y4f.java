// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y4f extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y4f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ((a5f) obj).dismiss();
                    break;
                }
                break;
            case 1:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.p0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((e7f) obj).dismiss();
                    break;
                }
                break;
            case 3:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.k0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                nrf nrfVar = (nrf) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            nrfVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity = nrfVar.getParentActivity();
                        i2 = ((e) nrfVar).currentAccount;
                        cof.Y0(i2, nrfVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    nrfVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
