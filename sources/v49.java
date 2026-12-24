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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v49 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        f79 f79Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        h8c h8cVar;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((z49) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((d59) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((l7d) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        f79 f79Var2 = profileActivity.R;
                        if (f79Var2 == null || !f79Var2.E(true)) {
                            if (!profileActivity.M0 && (f79Var = profileActivity.R) != null && f79Var.u0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new mh9(bundle));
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
                    f79 f79Var3 = profileActivity.R;
                    if (f79Var3 != null) {
                        dza dzaVar = f79Var3.O;
                        if (dzaVar != null && dzaVar.h()) {
                            dzaVar.j();
                        }
                        gza gzaVar = f79Var3.P;
                        if (gzaVar != null && gzaVar.f) {
                            f79Var3.w1(true);
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                gf9 gf9Var = (gf9) obj;
                boolean z2 = gf9Var.M;
                xxa xxaVar = gf9Var.N;
                if (i != -1) {
                    if (i == 1 && gf9Var.getParentActivity() != null) {
                        sj6 a = bf9.a();
                        a.o(gf9Var.w);
                        String obj2 = gf9Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = gf9Var.w == 3 ? 0 : Utilities.z(gf9Var.a[1].getText().toString()).intValue();
                        String obj3 = gf9Var.w == 1 ? gf9Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = gf9Var.w == 1 ? gf9Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = gf9Var.w != 1 ? gf9Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        xxaVar.a = a.c();
                        SharedPreferences f1 = pq7.f1();
                        SharedPreferences.Editor edit = f1.edit();
                        if (z2) {
                            yxa.a(xxaVar);
                            yxa.x1 = xxaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = f1.getBoolean("proxy_enabled", false);
                            yxa.A();
                        }
                        if (z2 || yxa.x1 == xxaVar) {
                            xxaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, xxaVar.a);
                        }
                        edit.commit();
                        j38.e().k(j38.J4, new Object[0]);
                        gf9Var.finishFragment();
                        break;
                    }
                } else {
                    gf9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                ri9 ri9Var = (ri9) obj;
                ArrayList arrayList = ri9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ri9Var.getResourceProvider(), ri9Var.getParentActivity());
                            String G = xo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = G;
                            efVar.X = xo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(xo6.M0(2131745882, null), new xc8(this, (byte) 28));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            ri9Var.showDialog(efVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) ri9Var).currentAccount;
                        ui9 c = vi9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = ri9Var.getParentActivity();
                            i3 = ((e) ri9Var).currentAccount;
                            h8cVar = ((e) ri9Var).resourceProvider;
                            ri9.o0(parentActivity, i3, null, c, h8cVar, new it0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    ri9Var.l0();
                    break;
                } else {
                    ri9Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((gm9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zu9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((rv9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((g7a) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                rua ruaVar = (rua) obj;
                if (i != -1) {
                    if (i == 2) {
                        ruaVar.r0(new hv6(null));
                        break;
                    }
                } else if (!ruaVar.R) {
                    ruaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ruaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    ruaVar.presentFragment(new mh9(bundle2));
                    break;
                }
                break;
            case 16:
                ((jxa) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((llb) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((kzb) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                qbc qbcVar = (qbc) obj;
                if (i != -1) {
                    if (i == 1) {
                        qbcVar.l0();
                        break;
                    }
                } else {
                    qbcVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((vdc) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((aic) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((wkc) obj).finishFragment();
                    break;
                }
                break;
            case 24:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        twoStepVerificationActivity.G0();
                        break;
                    }
                } else if (twoStepVerificationActivity.b0 < 0) {
                    twoStepVerificationActivity.finishFragment();
                    break;
                } else {
                    twoStepVerificationActivity.K0();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((uuc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == 1) {
                    ((evc) obj).dismiss();
                    break;
                }
                break;
            case 27:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.o0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((mxc) obj).dismiss();
                    break;
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.j0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
        }
    }
}
