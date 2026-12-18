// default package

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z49 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ z49(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.v7;
                profileActivity.finishPreviewFragment();
                break;
            case 1:
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.X3();
                break;
            case 2:
                RectF rectF3 = ProfileActivity.v7;
                TLRPC.UserFull userFull = profileActivity.z2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new sb9(profileActivity, profileActivity.g0, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.h1)), profileActivity.z2.wallet_card));
                    break;
                }
                break;
            case 3:
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.L2();
                break;
            case 4:
                RectF rectF5 = ProfileActivity.v7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.i1);
                bundle.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new tf9(bundle));
                break;
            case 5:
                RectF rectF6 = ProfileActivity.v7;
                profileActivity.b3();
                break;
            case 6:
                RectF rectF7 = ProfileActivity.v7;
                profileActivity.W3();
                break;
            case 7:
                RectF rectF8 = ProfileActivity.v7;
                profileActivity.W3();
                break;
            case 8:
                RectF rectF9 = ProfileActivity.v7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof bp3) {
                            bp3 bp3Var = (bp3) eVar;
                            tn3 tn3Var = bp3Var.K3;
                            if (tn3Var != null) {
                                e fragment = tn3Var.getFragment();
                                if ((fragment instanceof lic) && (-((lic) fragment).a) == profileActivity.a()) {
                                    bp3Var.K3.a();
                                }
                            }
                        } else if (eVar instanceof zw1) {
                            if (((zw1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof lic) {
                            if ((-((lic) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.t1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.M1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                HashSet hashSet = lic.v1;
                profileActivity.presentFragment(lic.N0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                break;
            case 9:
                RectF rectF10 = ProfileActivity.v7;
                profileActivity.S2();
                break;
            case 10:
                RectF rectF11 = ProfileActivity.v7;
                profileActivity.V3();
                break;
            case 11:
                RectF rectF12 = ProfileActivity.v7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.q3();
                    break;
                }
                break;
            default:
                RectF rectF13 = ProfileActivity.v7;
                profileActivity.p3(view);
                break;
        }
    }
}
