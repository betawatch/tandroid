// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vv8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        by8 by8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        iwb iwbVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((xv8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((bw8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((ysc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        by8 by8Var2 = profileActivity.O;
                        if (by8Var2 == null || !by8Var2.F(true)) {
                            if (!profileActivity.J0 && (by8Var = profileActivity.O) != null && by8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new a89(bundle));
                                break;
                            }
                        }
                    } else {
                        aVar = ((e) profileActivity).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) profileActivity).actionBar;
                            d6Var = aVar2.getActionBarMenuOnItemClick();
                        }
                        if (d6Var != null) {
                            d6Var.b(i);
                            break;
                        }
                    }
                } else {
                    by8 by8Var3 = profileActivity.O;
                    if (by8Var3 != null) {
                        goa goaVar = by8Var3.b0;
                        if (goaVar != null && goaVar.h()) {
                            goaVar.j();
                        }
                        koa koaVar = by8Var3.c0;
                        if (koaVar != null && koaVar.f) {
                            by8Var3.v1(true);
                            break;
                        }
                    }
                }
                break;
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                z59 z59Var = (z59) obj;
                boolean z2 = z59Var.J;
                ana anaVar = z59Var.K;
                if (i != -1) {
                    if (i == 1 && z59Var.getParentActivity() != null) {
                        fc6 a = u59.a();
                        a.o(z59Var.w);
                        String obj2 = z59Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = z59Var.w == 3 ? 0 : Utilities.z(z59Var.a[1].getText().toString()).intValue();
                        String obj3 = z59Var.w == 1 ? z59Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = z59Var.w == 1 ? z59Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = z59Var.w != 1 ? z59Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        anaVar.a = a.c();
                        SharedPreferences e1 = xi7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            bna.a(anaVar);
                            bna.w1 = anaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            bna.y();
                        }
                        if (z2 || bna.w1 == anaVar) {
                            anaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, anaVar.a);
                        }
                        edit.commit();
                        dv7.e().k(dv7.F4, new Object[0]);
                        z59Var.finishFragment();
                        break;
                    }
                } else {
                    z59Var.finishFragment();
                    break;
                }
                break;
            case 6:
                e99 e99Var = (e99) obj;
                ArrayList arrayList = e99Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e99Var.getResourceProvider(), e99Var.getParentActivity());
                            String G = kh6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = kh6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(kh6.M0(2131745987, null), new p68((Object) this, (byte) 24));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            e99Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) e99Var).currentAccount;
                        h99 c = i99.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = e99Var.getParentActivity();
                            i3 = ((e) e99Var).currentAccount;
                            iwbVar = ((e) e99Var).resourceProvider;
                            e99.h0(parentActivity, i3, null, c, iwbVar, new rr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    e99Var.e0();
                    break;
                } else {
                    e99Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((sc9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((jl9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((am9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((ix9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 14:
                tja tjaVar = (tja) obj;
                if (i != -1) {
                    if (i == 2) {
                        tjaVar.k0(new rn6(null));
                        break;
                    }
                } else if (!tjaVar.O) {
                    tjaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", tjaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    tjaVar.presentFragment(new a89(bundle2));
                    break;
                }
                break;
            case 15:
                ((nma) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((hab) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.o0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((onb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                mzb mzbVar = (mzb) obj;
                if (i != -1) {
                    if (i == 1) {
                        mzbVar.e0();
                        break;
                    }
                } else {
                    mzbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((k1c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((p5c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((l8c) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y < 0) {
                        twoStepVerificationActivity.finishFragment();
                        break;
                    } else {
                        twoStepVerificationActivity.C0();
                        break;
                    }
                }
                break;
            case 24:
                if (i == -1) {
                    ((dic) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.h0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.c0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                a3d a3dVar = (a3d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            a3dVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = a3dVar.getParentActivity();
                        i4 = ((e) a3dVar).currentAccount;
                        ozc.O0(i4, a3dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    a3dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
