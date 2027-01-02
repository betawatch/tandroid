// default package

import android.appwidget.AppWidgetManager;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yf2 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        int i3;
        sja sjaVar;
        mj3 mj3Var;
        a aVar;
        a aVar2;
        int i4;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ag2 ag2Var = (ag2) obj;
                if (i == -1) {
                    if (ag2Var.onBackPressed(true)) {
                        ag2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ag2Var.l0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((dn2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((kn2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((vn2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                jo2 jo2Var = ((do2) obj).n;
                if (i == -1) {
                    if (jo2Var.G1) {
                        jo2Var.dismiss();
                        break;
                    } else {
                        jo2Var.t1.d.j3.O(false);
                        jo2Var.m1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    jo2Var.l1.a(true, true);
                    jo2Var.o0(false);
                    jo2Var.L1 = null;
                    jo2Var.z1.j3.O(true);
                    jo2Var.x1.r.getText().clear();
                    jo2Var.x1.r.requestFocus();
                    pm.J3(jo2Var.x1.r);
                    break;
                }
                break;
            case 5:
                jo2 jo2Var2 = ((eo2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", jo2Var2.n1);
                    jo2Var2.s1.presentFragment(new kn2(bundle));
                    jo2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    jo2Var2.k1.a(true, true);
                    jo2Var2.o0(false);
                    TextUtils.isEmpty(jo2Var2.K1);
                    jo2Var2.K1 = null;
                    jo2Var2.y1.h(0L, jo2Var2.n1, 0L, 0L, null, false, null, true);
                    jo2Var2.w1.r.getText().clear();
                    jo2Var2.w1.r.requestFocus();
                    pm.J3(jo2Var2.w1.r);
                    break;
                }
                break;
            case 6:
                jo2 jo2Var3 = ((do2) obj).n;
                if (i == -1) {
                    jo2Var3.t1.d.j3.O(false);
                    jo2Var3.m1.E(0);
                    break;
                }
                break;
            case 7:
                pt2 pt2Var = (pt2) obj;
                if (i == -1) {
                    pt2Var.finishFragment();
                    break;
                } else if (i == 1 && pt2Var.b.getText().length() != 0) {
                    w8d b22 = pt2Var.getMessagesController().b2(Long.valueOf(pt2Var.L));
                    x8d c2 = pt2Var.getMessagesController().c2(pt2Var.L);
                    b22.first_name = pt2Var.b.getText().toString();
                    b22.last_name = pt2Var.c.getText().toString();
                    b22.contact = true;
                    h1d textWithEntities = pt2Var.d.getTextWithEntities();
                    pt2Var.getMessagesController().n4(b22, false, false);
                    wu2 contactsController = pt2Var.getContactsController();
                    boolean z = pt2Var.O && pt2Var.b0;
                    contactsController.getClass();
                    b5e b5eVar = new b5e();
                    b5eVar.id = contactsController.getMessagesController().u1(b22);
                    b5eVar.first_name = b22.first_name;
                    b5eVar.last_name = b22.last_name;
                    String str = b22.phone;
                    b5eVar.phone = str;
                    b5eVar.add_phone_privacy_exception = z;
                    if (str == null) {
                        b5eVar.phone = "";
                    } else if (str.length() > 0 && !b5eVar.phone.startsWith("+")) {
                        b5eVar.phone = "+" + b5eVar.phone;
                    }
                    if (textWithEntities != null) {
                        b5eVar.note = textWithEntities;
                    }
                    contactsController.getConnectionsManager().sendRequest(b5eVar, new ym(contactsController, b22, (byte) 27), 6);
                    i2 = ((e) pt2Var).currentAccount;
                    rd7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + pt2Var.L, 3).commit();
                    pt2Var.getNotificationCenter().k(2, 1);
                    pt2Var.getNotificationCenter().k(82, Long.valueOf(pt2Var.L));
                    if (c2 != null) {
                        if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                            c2.flags2 &= -4194305;
                            c2.note = null;
                        } else {
                            c2.flags2 |= TLObject.FLAG_22;
                            c2.note = textWithEntities;
                        }
                        i3 = ((e) pt2Var).currentAccount;
                        hg7.c0(i3).r2(c2, true);
                        pt2Var.getNotificationCenter().k(70, Long.valueOf(c2.id), c2);
                    }
                    pt2Var.finishFragment();
                    ot2 ot2Var = pt2Var.S;
                    if (ot2Var != null) {
                        ot2Var.c();
                        break;
                    }
                }
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    sjaVar = ((e) contactsActivity).simpleActionBar;
                    if (sjaVar.N()) {
                        contactsActivity.n0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    xj6 xj6Var = contactsActivity.d0;
                    int m = xj6Var.m();
                    bf bfVar = alertDialog$Builder.a;
                    if (m == 1) {
                        bfVar.V = md6.M0(2131751473, null);
                        bfVar.X = md6.M0(2131751474, null);
                    } else {
                        bfVar.V = md6.G(xj6Var.m(), "DeleteContactsTitle", new Object[0]);
                        bfVar.X = md6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(md6.M0(2131751521, null), new tt2(contactsActivity));
                    alertDialog$Builder.g(md6.M0(2131752532, null), new an2((byte) 3));
                    bfVar.show();
                    bfVar.i();
                    break;
                } else if (i == 1) {
                    yda.H0 = !yda.H0;
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putBoolean("sortContactsByName", yda.H0);
                    edit.apply();
                    contactsActivity.r = yda.H0;
                    zja zjaVar = contactsActivity.n;
                    if (zjaVar != null) {
                        pm.Q3(zjaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(q33.g).withEndAction(new rt2(contactsActivity, b3));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((sx2) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((i83) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((rg3) obj).finishFragment();
                    break;
                }
                break;
            case 14:
                dk3 dk3Var = (dk3) obj;
                ArrayList arrayList = dk3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (mj3Var = dk3Var.G0) != null) {
                    HashMap hashMap = mj3Var.F0;
                    dk3 dk3Var2 = mj3Var.P0;
                    if (i != 202) {
                        if (i == 203) {
                            if (mj3Var.O()) {
                                dk3Var2.showDialog(new gn8((e) dk3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                mj3Var.l((n57) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            dk3 dk3Var3 = new dk3(vd4.l(3, "onlySelect", "dialogsType", true));
                            dk3Var3.H2 = new mr9(mj3Var, b2);
                            dk3Var2.presentFragment(dk3Var3);
                            break;
                        }
                    } else if (dk3Var2 != null && dk3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk3Var2.getParentActivity());
                        String G = md6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) pm.X2(md6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) md6.M0(2131745850, null));
                        bfVar2.X = spannableStringBuilder;
                        alertDialog$Builder2.g(md6.M0(2131752532, null), new bl9((byte) 26));
                        alertDialog$Builder2.j(md6.M0(2131751521, null), new qo9((Object) mj3Var, (Object) arrayList2, (byte) 4));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            fwe.X(textView, eve.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    aj3 aj3Var = dk3Var.K3;
                    if (aj3Var == null || !aj3Var.c()) {
                        sj3 sj3Var = dk3Var.D0;
                        if (sj3Var == null || !sj3Var.n) {
                            aVar = ((e) dk3Var).actionBar;
                            if (aVar.D()) {
                                mj3 mj3Var2 = dk3Var.G0;
                                if (mj3Var2 != null && mj3Var2.getVisibility() == 0) {
                                    mj3 mj3Var3 = dk3Var.G0;
                                    if (mj3Var3.E0) {
                                        mj3Var3.R(false);
                                        break;
                                    }
                                }
                                dk3Var.H3(true);
                                break;
                            } else if (dk3Var.q2 || dk3Var.b3 != 0 || dk3Var.d3 != 0) {
                                dk3Var.finishFragment();
                                break;
                            }
                        } else {
                            sj3Var.setIsEditing(false);
                            dk3Var.m5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) dk3Var).actionBar;
                        if (aVar2.D()) {
                            mj3 mj3Var4 = dk3Var.G0;
                            if (mj3Var4 != null && mj3Var4.getVisibility() == 0) {
                                mj3 mj3Var5 = dk3Var.G0;
                                if (mj3Var5.E0) {
                                    mj3Var5.R(false);
                                    break;
                                }
                            }
                            dk3Var.H3(true);
                            break;
                        } else {
                            dk3Var.K3.a();
                            mj3 mj3Var6 = dk3Var.G0;
                            if (mj3Var6 != null) {
                                mj3Var6.S();
                                break;
                            }
                        }
                    }
                } else {
                    byte b4 = 11;
                    if (i == 1) {
                        if (dk3Var.getParentActivity() != null) {
                            yda.v = true;
                            yda.z();
                            int[] iArr = new int[2];
                            dk3Var.j0.getLocationInWindow(iArr);
                            ((LaunchActivity) dk3Var.getParentActivity()).L0(false, true, (dk3Var.j0.getMeasuredWidth() / 2) + iArr[0], (dk3Var.j0.getMeasuredHeight() / 2) + iArr[1], new la3(this, b4));
                            dk3Var.getNotificationsController().d0();
                            dk3Var.b3();
                            break;
                        }
                    } else if (i == 3) {
                        dk3Var.u5(true, true, true, false);
                        dk3Var.c0.b(true);
                        break;
                    } else if (i == 11) {
                        dk3Var.M4(dk3Var.I1);
                        break;
                    } else if (i == 109) {
                        qh4 qh4Var = new qh4(dk3Var, arrayList);
                        qh4Var.s1 = new ql2(this, (byte) 28);
                        dk3Var.showDialog(qh4Var);
                        break;
                    } else if (i == 110) {
                        xc7 xc7Var = (xc7) dk3Var.getMessagesController().V0().get(dk3Var.i0[0].h);
                        ArrayList z0 = qh4.z0(dk3Var, xc7Var, arrayList, false, false);
                        if (z0.size() + (xc7Var != null ? xc7Var.i.size() : 0) > 100) {
                            dk3Var.showDialog(sk.K(dk3Var.getParentActivity(), md6.M0(2131750733, null), md6.M0(2131750734, null)).a);
                            break;
                        } else {
                            if (!z0.isEmpty()) {
                                ArrayList arrayList3 = xc7Var.i;
                                LongSparseIntArray longSparseIntArray = xc7Var.j;
                                arrayList3.addAll(z0);
                                for (int i5 = 0; i5 < z0.size(); i5++) {
                                    Long l = (Long) z0.get(i5);
                                    xc7Var.h.remove(l);
                                    longSparseIntArray.delete(l.longValue());
                                }
                                if (xc7Var.c()) {
                                    xc7Var.i.clear();
                                }
                                fg4.H0(xc7Var, xc7Var.g, xc7Var.b, xc7Var.c, xc7Var.n, xc7Var.m, xc7Var.h, xc7Var.i, longSparseIntArray, false, false, true, false, false, dk3Var, null);
                            }
                            long longValue = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                            UndoView D3 = dk3Var.D3();
                            if (D3 != null) {
                                D3.k(longValue, 21, Integer.valueOf(z0.size()), xc7Var, null, null);
                            }
                            dk3Var.H3(false);
                            break;
                        }
                    } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                        dk3Var.S4(dk3Var.N2, i, true, false, null);
                        break;
                    }
                }
                break;
            case 15:
                gv3 gv3Var = (gv3) obj;
                int i6 = gv3Var.x;
                ArrayList arrayList4 = gv3Var.e;
                int i7 = gv3Var.y;
                if (i == -1) {
                    if (gv3Var.H == null) {
                        gv3Var.i0();
                        break;
                    } else {
                        gv3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && gv3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        arrayList5.add(gg7.a(((Long) arrayList4.get(i8)).longValue(), 0L));
                    }
                    hg7 messagesStorage = gv3Var.getMessagesStorage();
                    messagesStorage.a.b(new qe7(messagesStorage, i7, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = gv3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j = dja.j(i7, "account");
                    i4 = ((e) gv3Var).currentAccount;
                    edit2.putInt(j, i4);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i7, i6);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(gv3Var.getParentActivity());
                    if (i6 == 0) {
                        ChatsWidgetProvider.a(gv3Var.getParentActivity(), appWidgetManager, i7);
                    } else {
                        ContactsWidgetProvider.a(gv3Var.getParentActivity(), appWidgetManager, i7);
                    }
                    dv3 dv3Var = gv3Var.H;
                    if (dv3Var != null) {
                        dv3Var.e();
                        break;
                    } else {
                        gv3Var.i0();
                        break;
                    }
                }
                break;
            case 16:
                if (i == -1) {
                    ((x24) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                gf4 gf4Var = (gf4) obj;
                if (i == -1) {
                    if (gf4Var.e0(true)) {
                        gf4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    gf4Var.n0();
                    break;
                }
                break;
            case 18:
                fg4 fg4Var = (fg4) obj;
                if (i == -1) {
                    if (fg4Var.s0(true)) {
                        fg4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    fg4Var.E0();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                tu4 tu4Var = (tu4) obj;
                if (i == -1) {
                    Runnable runnable = tu4Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    tu4Var.f((mp6) tu4Var.m0.get(i - 10), false);
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((mz4) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((h05) obj).dismiss();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((i45) obj).finishFragment();
                    break;
                }
                break;
            case 24:
                w85 w85Var = (w85) obj;
                if (i == -1) {
                    if (w85Var.onBackPressed(true)) {
                        w85Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    w85Var.i0();
                    break;
                }
                break;
            case 25:
                qe5 qe5Var = (qe5) obj;
                if (i == -1) {
                    if (qe5Var.n0(true)) {
                        qe5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    qe5Var.A0();
                    break;
                }
                break;
            case 26:
                ue5 ue5Var = (ue5) obj;
                if (i == -1) {
                    ue5Var.finishFragment();
                    break;
                } else if (i == 1 && !ue5Var.O) {
                    if (ue5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) ue5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pm.E3(ue5Var.c);
                        break;
                    } else {
                        ue5Var.O = true;
                        pm.x1(ue5Var.c);
                        ue5Var.c.setEnabled(false);
                        vja vjaVar = ue5Var.w;
                        if (vjaVar != null) {
                            vjaVar.b(true);
                        }
                        if (ue5Var.P.g()) {
                            ue5Var.N = true;
                            break;
                        } else {
                            ue5Var.X = ue5Var.getMessagesController().S(ue5Var.c.getText().toString(), ue5Var.M, null, ue5Var.R, ue5Var.U, ue5Var.W, ue5Var.V, ue5Var.Y, ue5Var);
                            break;
                        }
                    }
                }
                break;
            case 27:
                if (i == -1) {
                    ((ye5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((gf5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((lg5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}
