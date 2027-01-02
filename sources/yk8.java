// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yk8 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03cb  */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        as8 as8Var;
        a aVar;
        e6 e6Var;
        a aVar2;
        int i2;
        int i3;
        ave aveVar;
        File file;
        String b;
        int i4;
        byte b2 = 7;
        byte b3 = 4;
        byte b4 = 3;
        byte b5 = 2;
        final byte b6 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((el8) this.b).dismiss();
                    break;
                }
                break;
            case 1:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i5 = PopupNotificationActivity.f0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i6 = PopupNotificationActivity.f0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 2:
                ql8 ql8Var = (ql8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        ql8Var.j0();
                        break;
                    }
                } else if (ql8Var.onBackPressed(true)) {
                    ql8Var.finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((gn8) this.b).dismiss();
                    break;
                }
                break;
            case 4:
                if (i == -1) {
                    ((PremiumPreviewFragment) this.b).finishFragment();
                    break;
                }
                break;
            case 5:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((PrivacySettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((up8) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((zp8) this.b).a(false, false);
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((gtf) this.b).a(false, false);
                    break;
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                if (i != 1592593678) {
                    if (i == -1) {
                        as8 as8Var2 = profileActivity.R;
                        if (as8Var2 == null || !as8Var2.E(true)) {
                            if (!profileActivity.M0 && (as8Var = profileActivity.R) != null && as8Var.v0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new h19(bundle));
                                break;
                            }
                        }
                    } else {
                        aVar = ((e) profileActivity).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) profileActivity).actionBar;
                            e6Var = aVar2.getActionBarMenuOnItemClick();
                        } else {
                            e6Var = null;
                        }
                        if (e6Var != null) {
                            e6Var.b(i);
                            break;
                        }
                    }
                } else {
                    as8 as8Var3 = profileActivity.R;
                    if (as8Var3 != null) {
                        cfa cfaVar = as8Var3.O;
                        if (cfaVar != null && cfaVar.h()) {
                            cfaVar.j();
                        }
                        efa efaVar = as8Var3.P;
                        if (efaVar != null && efaVar.f) {
                            as8Var3.x1(true);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == -1) {
                    ((ProxyListActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 12:
                ez8 ez8Var = (ez8) this.b;
                boolean z2 = ez8Var.M;
                xda xdaVar = ez8Var.N;
                if (i != -1) {
                    if (i == 1 && ez8Var.getParentActivity() != null) {
                        u76 a = zy8.a();
                        a.p(ez8Var.w);
                        String obj = ez8Var.a[0].getText().toString();
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        a.b = ez8Var.w == 3 ? 0 : Utilities.A(ez8Var.a[1].getText().toString()).intValue();
                        String obj2 = ez8Var.w == 1 ? ez8Var.a[2].getText().toString() : "";
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.d = obj2;
                        String obj3 = ez8Var.w == 1 ? ez8Var.a[3].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.e = obj3;
                        String obj4 = ez8Var.w != 1 ? ez8Var.a[4].getText().toString() : "";
                        a.f = obj4 != null ? obj4 : "";
                        xdaVar.a = a.d();
                        SharedPreferences g1 = rd7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            yda.a(xdaVar);
                            yda.x1 = xdaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            yda.A();
                        }
                        if (z2 || yda.x1 == xdaVar) {
                            xdaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, xdaVar.a);
                        }
                        edit.commit();
                        jq7.e().k(jq7.J4, new Object[0]);
                        ez8Var.finishFragment();
                        break;
                    }
                } else {
                    ez8Var.finishFragment();
                    break;
                }
                break;
            case 13:
                l29 l29Var = (l29) this.b;
                ArrayList arrayList = l29Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l29Var.getResourceProvider(), l29Var.getParentActivity());
                            alertDialog$Builder.a.V = md6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            alertDialog$Builder.a.X = md6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(md6.M0(2131745852, null), new jx8(this, b4));
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            l29Var.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) l29Var).currentAccount;
                        o29 c = p29.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = l29Var.getParentActivity();
                            i3 = ((e) l29Var).currentAccount;
                            aveVar = ((e) l29Var).resourceProvider;
                            l29.n0(parentActivity, i3, null, c, aveVar, new ur0(this, intValue, b3));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    l29Var.k0();
                    break;
                } else {
                    l29Var.finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((r59) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((zd9) this.b).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((re9) this.b).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((cp9) this.b).finishFragment();
                    break;
                }
                break;
            case 18:
                final vq9 vq9Var = (vq9) this.b;
                jc2 jc2Var = vq9Var.c;
                vq9Var.j();
                if (i != -1) {
                    if (i != 1) {
                        if (i != 9) {
                            if (i != 10) {
                                if (i != 11) {
                                    if (i == 12) {
                                        AlertDialog$Builder c2 = vq9Var.c();
                                        bf bfVar = c2.a;
                                        boolean W = lc2.W(vq9Var.d);
                                        bfVar.V = md6.M0(W ? 2131742828 : 2131742727, null);
                                        bfVar.X = md6.M0(W ? 2131742829 : 2131742728, null);
                                        c2.j(md6.M0(2131742729, null), new mq9(vq9Var));
                                        c2.g(md6.M0(2131752532, null), null);
                                        vq9.o(bfVar);
                                        View d = bfVar.d(-1);
                                        if (d instanceof TextView) {
                                            ((TextView) d).setTextColor(eve.v0(null, eve.eh, false));
                                            break;
                                        }
                                    }
                                } else {
                                    AlertDialog$Builder c3 = vq9Var.c();
                                    bf bfVar2 = c3.a;
                                    if (!jc2Var.w) {
                                        bfVar2.V = md6.M0(2131742672, null);
                                        bfVar2.X = md6.M0(2131742674, null);
                                        final EditTextBoldCursor d2 = vq9Var.d(c3, md6.M0(2131742689, null));
                                        c3.j(md6.M0(2131744323, null), new te() { // from class: lq9
                                            @Override // te
                                            public final void r(bf bfVar3, int i7) {
                                                byte b7 = b6;
                                                EditTextBoldCursor editTextBoldCursor = d2;
                                                vq9 vq9Var2 = vq9Var;
                                                switch (b7) {
                                                    case 0:
                                                        pm.x1(editTextBoldCursor);
                                                        vq9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                        vq9Var2.M.j(100, 0L, null);
                                                        if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService.getSharedInstance().playStartRecordSound();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        pm.x1(editTextBoldCursor);
                                                        vq9Var2.c.z(editTextBoldCursor.getText().toString());
                                                        break;
                                                }
                                            }
                                        });
                                        c3.g(md6.M0(2131752532, null), new af4(d2, b4));
                                        bfVar2.setOnShowListener(new cf4(d2, b5));
                                        d2.setOnEditorActionListener(new nq9(bfVar2, b6));
                                        vq9.o(bfVar2);
                                        break;
                                    } else {
                                        boolean z3 = jc2Var.b.record_video_active;
                                        bfVar2.V = md6.M0(2131742667, null);
                                        bfVar2.X = md6.M0(lc2.W(vq9Var.d) ? 2131742800 : 2131742668, null);
                                        c3.j(md6.M0(2131744224, null), new s51(vq9Var, z3, (byte) 13));
                                        c3.g(md6.M0(2131752532, null), null);
                                        vq9.o(bfVar2);
                                        break;
                                    }
                                }
                            } else {
                                AlertDialog$Builder c4 = vq9Var.c();
                                bf bfVar3 = c4.a;
                                bfVar3.V = md6.M0(lc2.W(vq9Var.d) ? 2131742799 : 2131742666, null);
                                jlb jlbVar = vq9Var.d;
                                final EditTextBoldCursor d3 = vq9Var.d(c4, jlbVar != null ? jlbVar.title : "");
                                d3.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                                if (!TextUtils.isEmpty(jc2Var.b.title)) {
                                    d3.setText(jc2Var.b.title);
                                    d3.setSelection(d3.length());
                                }
                                String M0 = md6.M0(2131745475, null);
                                final char c5 = 1 == true ? 1 : 0;
                                c4.j(M0, new te() { // from class: lq9
                                    @Override // te
                                    public final void r(bf bfVar32, int i7) {
                                        byte b7 = c5;
                                        EditTextBoldCursor editTextBoldCursor = d3;
                                        vq9 vq9Var2 = vq9Var;
                                        switch (b7) {
                                            case 0:
                                                pm.x1(editTextBoldCursor);
                                                vq9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                vq9Var2.M.j(100, 0L, null);
                                                if (VoIPService.getSharedInstance() != null) {
                                                    VoIPService.getSharedInstance().playStartRecordSound();
                                                    break;
                                                }
                                                break;
                                            default:
                                                pm.x1(editTextBoldCursor);
                                                vq9Var2.c.z(editTextBoldCursor.getText().toString());
                                                break;
                                        }
                                    }
                                });
                                c4.g(md6.M0(2131752532, null), new af4(d3, b3));
                                bfVar3.setOnShowListener(new cf4(d3, b5));
                                d3.setOnEditorActionListener(new nq9(bfVar3, b6));
                                vq9.o(bfVar3);
                                break;
                            }
                        } else {
                            vq9Var.f();
                            break;
                        }
                    } else {
                        ar9.e(vq9Var.a);
                        break;
                    }
                } else {
                    vq9Var.onBackPressed();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((SecretMediaViewer) this.b).c(true, false);
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((SessionsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 22:
                xaa xaaVar = (xaa) this.b;
                if (i != -1) {
                    if (i == 2) {
                        xaaVar.s0(new sj6(null));
                        break;
                    }
                } else if (!xaaVar.R) {
                    xaaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", xaaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    xaaVar.presentFragment(new h19(bundle2));
                    break;
                }
                break;
            case 23:
                ((lda) this.b).onBackPressed();
                break;
            case 24:
                if (i == -1) {
                    ((tza) this.b).finishFragment();
                    break;
                }
                break;
            case 25:
                StickersActivity stickersActivity = (StickersActivity) this.b;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ucb) this.b).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ThemeActivity) this.b).finishFragment();
                    break;
                } else if (i == 1) {
                    ((ThemeActivity) this.b).D0();
                    break;
                } else if (i == 2) {
                    cve i7 = eve.B0().i(false);
                    i1d i1dVar = i7.r;
                    ThemeActivity themeActivity = (ThemeActivity) this.b;
                    if (i1dVar != null) {
                        String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i7.r.slug;
                        ((ThemeActivity) this.b).showDialog(new lda(((ThemeActivity) this.b).getParentActivity(), null, str, false, str, false, null));
                        break;
                    } else {
                        themeActivity.getMessagesController().O4(i7.b, i7);
                        jq7.e().k(jq7.B4, i7.b, i7);
                        break;
                    }
                } else if (i == 3) {
                    ((ThemeActivity) this.b).E0();
                    break;
                } else if (i == 4) {
                    if (((ThemeActivity) this.b).getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(((ThemeActivity) this.b).getParentActivity());
                        alertDialog$Builder2.a.V = md6.M0(2131743497, "ThemeResetToDefaultsTitle");
                        alertDialog$Builder2.a.X = md6.M0(2131743498, "ThemeResetToDefaultsText");
                        alertDialog$Builder2.j(md6.M0(2131745646, "Reset"), new d4b(this, b2));
                        alertDialog$Builder2.g(md6.M0(2131752532, "Cancel"), null);
                        bf bfVar4 = alertDialog$Builder2.a;
                        ((ThemeActivity) this.b).showDialog(bfVar4);
                        TextView textView = (TextView) bfVar4.d(-1);
                        if (textView != null) {
                            fwe.X(textView, eve.k7, null);
                            break;
                        }
                    }
                } else if (i == 5) {
                    SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0);
                    String str2 = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (eve.Q0(string) == null || eve.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str3 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    dve dveVar = eve.I;
                    if (!string.equals(string2)) {
                        str3 = string2;
                    } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str3 = string2;
                        boolean equals = str2.equals(dveVar.k());
                        dve Q0 = !equals ? eve.Q0(str3) : eve.Q0(str2);
                        int[] iArr = {(((ThemeActivity) this.b).s.getIconView().getMeasuredWidth() / 2) + r4, (((ThemeActivity) this.b).s.getIconView().getMeasuredHeight() / 2) + r4};
                        ((ThemeActivity) this.b).s.getIconView().getLocationInWindow(iArr);
                        int i8 = iArr[0];
                        int i9 = iArr[1];
                        jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(equals), ((ThemeActivity) this.b).s.getIconView());
                        ((ThemeActivity) this.b).O0(true);
                        eve.M1((ThemeActivity) this.b);
                        break;
                    }
                    str2 = string;
                    boolean equals2 = str2.equals(dveVar.k());
                    if (!equals2) {
                    }
                    int[] iArr2 = {(((ThemeActivity) this.b).s.getIconView().getMeasuredWidth() / 2) + i8, (((ThemeActivity) this.b).s.getIconView().getMeasuredHeight() / 2) + i9};
                    ((ThemeActivity) this.b).s.getIconView().getLocationInWindow(iArr2);
                    int i82 = iArr2[0];
                    int i92 = iArr2[1];
                    jq7.e().k(jq7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(equals2), ((ThemeActivity) this.b).s.getIconView());
                    ((ThemeActivity) this.b).O0(true);
                    eve.M1((ThemeActivity) this.b);
                }
                break;
            case 28:
                oxe oxeVar = (oxe) this.b;
                if (i != -1) {
                    if (i >= 1 && i <= 3) {
                        oxeVar.l1(i, true);
                        break;
                    } else if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i == 7) {
                                    Object obj5 = oxeVar.G1;
                                    if ((obj5 instanceof c5g) && (file = ((c5g) obj5).e) != null) {
                                        vp6 vp6Var = new vp6(0, file.getAbsolutePath(), 0, false, 0, 0);
                                        vp6Var.b = false;
                                        vp6Var.c = null;
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(vp6Var);
                                        PhotoViewer.s0().U1(oxeVar.getParentActivity(), null, null);
                                        PhotoViewer.s0().p1(arrayList2, 0, 3, false, new hxe(this, vp6Var), null);
                                        break;
                                    }
                                }
                            } else {
                                if (yda.Q <= 3) {
                                    yda.Q = 10;
                                    SharedPreferences.Editor edit2 = rd7.g1().edit();
                                    int i10 = yda.Q + 1;
                                    yda.Q = i10;
                                    edit2.putInt("dayNightWallpaperSwitchHint", i10);
                                    edit2.apply();
                                }
                                boolean a2 = oxeVar.u1.a();
                                kxe kxeVar = oxeVar.u1;
                                if (kxeVar != null) {
                                    if (!kxeVar.i()) {
                                        oxeVar.u1();
                                        break;
                                    } else {
                                        oxeVar.u1.k(true);
                                        n39 n39Var = oxeVar.S1;
                                        n39Var.h = true;
                                        if (a2) {
                                            n39Var.L(0);
                                        } else {
                                            n39Var.L(36);
                                        }
                                        oxeVar.S1.start();
                                        if (oxeVar.R1) {
                                            kxe kxeVar2 = oxeVar.u1;
                                            if (kxeVar2 == null || !kxeVar2.a()) {
                                                oxeVar.W1.a(0.0f);
                                            } else {
                                                oxeVar.W1.setVisibility(0);
                                                oxeVar.W1.a(oxeVar.s1);
                                            }
                                            ValueAnimator valueAnimator = oxeVar.U1;
                                            if (valueAnimator != null) {
                                                valueAnimator.removeAllListeners();
                                                oxeVar.U1.cancel();
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(oxeVar.t1, oxeVar.u1.a() ? 1.0f : 0.0f);
                                            oxeVar.U1 = ofFloat;
                                            ofFloat.addUpdateListener(new w5b(this, (byte) 8));
                                            oxeVar.U1.addListener(new qna(this, (byte) 15));
                                            oxeVar.U1.setDuration(250L);
                                            oxeVar.U1.setInterpolator(q33.f);
                                            oxeVar.U1.start();
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (oxeVar.getParentActivity() != null) {
                            StringBuilder sb = new StringBuilder();
                            if (oxeVar.K1) {
                                sb.append("blur");
                            }
                            if (oxeVar.J1) {
                                if (sb.length() > 0) {
                                    sb.append("+");
                                }
                                sb.append("motion");
                            }
                            Object obj6 = oxeVar.G1;
                            if (!(obj6 instanceof qbd)) {
                                if (!(obj6 instanceof b5g)) {
                                    boolean z4 = i21.a;
                                    break;
                                } else {
                                    qbd qbdVar = oxeVar.b1;
                                    b5g b5gVar = new b5g(qbdVar != null ? qbdVar.slug : "c", oxeVar.e1, oxeVar.g1, oxeVar.h1, oxeVar.i1, oxeVar.m1, oxeVar.q1, oxeVar.J1);
                                    b5gVar.g = qbdVar;
                                    b = b5gVar.b();
                                }
                            } else {
                                StringBuilder sb2 = new StringBuilder("https://");
                                i4 = ((e) oxeVar).currentAccount;
                                sb2.append(rd7.w1(i4).S2);
                                sb2.append("/bg/");
                                sb2.append(((qbd) obj6).slug);
                                b = sb2.toString();
                                if (sb.length() > 0) {
                                    StringBuilder l = b50.l(b, "?mode=");
                                    l.append(sb.toString());
                                    b = l.toString();
                                }
                            }
                            oxeVar.showDialog(new v((Object) this, oxeVar.getParentActivity(), b, b, (byte) 14));
                            break;
                        }
                    } else {
                        if (oxeVar.x) {
                            eve.u1(false);
                        }
                        cve cveVar = oxeVar.w;
                        qbd qbdVar2 = oxeVar.b1;
                        cveVar.o = qbdVar2 != null ? qbdVar2.slug : "";
                        cveVar.p = oxeVar.q1;
                        cveVar.q = oxeVar.J1;
                        if (((int) cveVar.j) == 0) {
                            cveVar.j = 4294967296L;
                        }
                        if (((int) cveVar.k) == 0) {
                            cveVar.k = 4294967296L;
                        }
                        if (((int) cveVar.l) == 0) {
                            cveVar.l = 4294967296L;
                        }
                        if (((int) cveVar.m) == 0) {
                            cveVar.m = 4294967296L;
                        }
                        oxeVar.j1();
                        jq7.e().n(oxeVar, jq7.n4);
                        eve.y1(oxeVar.j0, true, false, false, true, false);
                        eve.o();
                        jq7.e().k(jq7.C4, oxeVar.j0, Boolean.valueOf(oxeVar.k0), null, -1);
                        oxeVar.finishFragment();
                        break;
                    }
                } else if (oxeVar.Z0(true)) {
                    oxeVar.X0(false);
                    break;
                }
                break;
            default:
                yxe yxeVar = (yxe) this.b;
                if (i != -1) {
                    if (i == 1) {
                        yxeVar.k0();
                        break;
                    }
                } else {
                    yxeVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
