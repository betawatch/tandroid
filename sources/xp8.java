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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xp8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        kqb kqbVar;
        int i4;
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
                    ((bq8) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((fq8) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ymc) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    mt8 mt8Var = profileActivity.O;
                    if (mt8Var == null || !mt8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new z19(bundle));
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
                break;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                vz8 vz8Var = (vz8) obj;
                boolean z2 = vz8Var.J;
                jha jhaVar = vz8Var.K;
                if (i != -1) {
                    if (i == 1 && vz8Var.getParentActivity() != null) {
                        p76 a = pz8.a();
                        a.o(vz8Var.w);
                        String obj2 = vz8Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = vz8Var.w == 3 ? 0 : Utilities.z(vz8Var.a[1].getText().toString()).intValue();
                        String obj3 = vz8Var.w == 1 ? vz8Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = vz8Var.w == 1 ? vz8Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = vz8Var.w != 1 ? vz8Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        jhaVar.a = a.c();
                        SharedPreferences e1 = ce7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            kha.a(jhaVar);
                            kha.x1 = jhaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            kha.y();
                        }
                        if (z2 || kha.x1 == jhaVar) {
                            jhaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, jhaVar.a);
                        }
                        edit.commit();
                        ep7.e().k(ep7.D4, new Object[0]);
                        vz8Var.finishFragment();
                        break;
                    }
                } else {
                    vz8Var.finishFragment();
                    break;
                }
                break;
            case 7:
                f39 f39Var = (f39) obj;
                ArrayList arrayList = f39Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f39Var.getResourceProvider(), f39Var.getParentActivity());
                            String G = sc6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            hdVar.U = sc6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(sc6.M0(2131746040, null), new t08((Object) this, (byte) 24));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            f39Var.showDialog(hdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) f39Var).currentAccount;
                        i39 c = j39.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = f39Var.getParentActivity();
                            i3 = ((e) f39Var).currentAccount;
                            kqbVar = ((e) f39Var).resourceProvider;
                            f39.f0(parentActivity, i3, null, c, kqbVar, new jq0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    f39Var.c0();
                    break;
                } else {
                    f39Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((v69) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((xf9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((og9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((ur9) obj).finishFragment();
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
                gea geaVar = (gea) obj;
                if (i != -1) {
                    if (i == 2) {
                        geaVar.i0(new yi6(null));
                        break;
                    }
                } else if (!geaVar.O) {
                    geaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", geaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    geaVar.presentFragment(new z19(bundle2));
                    break;
                }
                break;
            case 16:
                ((xga) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((k4b) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.m0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((rhb) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                ntb ntbVar = (ntb) obj;
                if (i != -1) {
                    if (i == 1) {
                        ntbVar.c0();
                        break;
                    }
                } else {
                    ntbVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((mvb) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((rzb) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((q2c) obj).finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y < 0) {
                        twoStepVerificationActivity.finishFragment();
                        break;
                    } else {
                        twoStepVerificationActivity.B0();
                        break;
                    }
                }
                break;
            case 25:
                if (i == -1) {
                    ((ecc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.f0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.a0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                zwc zwcVar = (zwc) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            zwcVar.r0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = zwcVar.getParentActivity();
                        i4 = ((e) zwcVar).currentAccount;
                        otc.K0(i4, zwcVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    zwcVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
