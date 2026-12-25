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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y39 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        g69 g69Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        z6c z6cVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((a49) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((e49) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((b6d) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        g69 g69Var2 = profileActivity.R;
                        if (g69Var2 == null || !g69Var2.E(true)) {
                            if (!profileActivity.M0 && (g69Var = profileActivity.R) != null && g69Var.u0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new ng9(bundle));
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
                    g69 g69Var3 = profileActivity.R;
                    if (g69Var3 != null) {
                        dya dyaVar = g69Var3.O;
                        if (dyaVar != null && dyaVar.h()) {
                            dyaVar.j();
                        }
                        gya gyaVar = g69Var3.P;
                        if (gyaVar != null && gyaVar.f) {
                            g69Var3.w1(true);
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
                he9 he9Var = (he9) obj;
                boolean z2 = he9Var.M;
                wwa wwaVar = he9Var.N;
                if (i != -1) {
                    if (i == 1 && he9Var.getParentActivity() != null) {
                        qj6 a = ce9.a();
                        a.o(he9Var.w);
                        String obj2 = he9Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = he9Var.w == 3 ? 0 : Utilities.z(he9Var.a[1].getText().toString()).intValue();
                        String obj3 = he9Var.w == 1 ? he9Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = he9Var.w == 1 ? he9Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = he9Var.w != 1 ? he9Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        wwaVar.a = a.c();
                        SharedPreferences g1 = cq7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            xwa.a(wwaVar);
                            xwa.x1 = wwaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            xwa.A();
                        }
                        if (z2 || xwa.x1 == wwaVar) {
                            wwaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, wwaVar.a);
                        }
                        edit.commit();
                        v28.e().k(v28.J4, new Object[0]);
                        he9Var.finishFragment();
                        break;
                    }
                } else {
                    he9Var.finishFragment();
                    break;
                }
                break;
            case 6:
                rh9 rh9Var = (rh9) obj;
                ArrayList arrayList = rh9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rh9Var.getResourceProvider(), rh9Var.getParentActivity());
                            String G = uo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = G;
                            efVar.X = uo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(uo6.M0(2131745885, null), new dc8(this, (byte) 27));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            rh9Var.showDialog(efVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) rh9Var).currentAccount;
                        uh9 c = vh9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = rh9Var.getParentActivity();
                            i3 = ((e) rh9Var).currentAccount;
                            z6cVar = ((e) rh9Var).resourceProvider;
                            rh9.o0(parentActivity, i3, null, c, z6cVar, new ht0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    rh9Var.l0();
                    break;
                } else {
                    rh9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((gl9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((zt9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((ru9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((g6a) obj).finishFragment();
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
                rta rtaVar = (rta) obj;
                if (i != -1) {
                    if (i == 2) {
                        rtaVar.r0(new ev6(null));
                        break;
                    }
                } else if (!rtaVar.R) {
                    rtaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", rtaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    rtaVar.presentFragment(new ng9(bundle2));
                    break;
                }
                break;
            case 15:
                ((jwa) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((mkb) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((dyb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                hac hacVar = (hac) obj;
                if (i != -1) {
                    if (i == 1) {
                        hacVar.l0();
                        break;
                    }
                } else {
                    hacVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((lcc) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((qgc) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((mjc) obj).finishFragment();
                    break;
                }
                break;
            case 23:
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
            case 24:
                if (i == -1) {
                    ((ltc) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == 1) {
                    ((vtc) obj).dismiss();
                    break;
                }
                break;
            case 26:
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
            case 27:
                if (i == -1) {
                    ((ewc) obj).dismiss();
                    break;
                }
                break;
            case 28:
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
            default:
                kgd kgdVar = (kgd) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            kgdVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = kgdVar.getParentActivity();
                        i4 = ((e) kgdVar).currentAccount;
                        ycd.Y0(i4, kgdVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    kgdVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
