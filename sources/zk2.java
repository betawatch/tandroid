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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zk2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        v3b v3bVar;
        lp3 lp3Var;
        a aVar;
        a aVar2;
        int i2;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bl2 bl2Var = (bl2) obj;
                if (i == -1) {
                    if (bl2Var.onBackPressed(true)) {
                        bl2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    bl2Var.m0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((hs2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((os2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((at2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                ot2 ot2Var = ((it2) obj).n;
                if (i == -1) {
                    if (ot2Var.G1) {
                        ot2Var.dismiss();
                        break;
                    } else {
                        ot2Var.t1.d.j3.O(false);
                        ot2Var.m1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    ot2Var.l1.a(true, true);
                    ot2Var.n0(false);
                    ot2Var.L1 = null;
                    ot2Var.z1.j3.O(true);
                    ot2Var.x1.r.getText().clear();
                    ot2Var.x1.r.requestFocus();
                    cn.I3(ot2Var.x1.r);
                    break;
                }
                break;
            case 5:
                ot2 ot2Var2 = ((jt2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", ot2Var2.n1);
                    ot2Var2.s1.presentFragment(new os2(bundle));
                    ot2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    ot2Var2.k1.a(true, true);
                    ot2Var2.n0(false);
                    TextUtils.isEmpty(ot2Var2.K1);
                    ot2Var2.K1 = null;
                    ot2Var2.y1.h(0L, ot2Var2.n1, 0L, 0L, null, false, null, true);
                    ot2Var2.w1.r.getText().clear();
                    ot2Var2.w1.r.requestFocus();
                    cn.I3(ot2Var2.w1.r);
                    break;
                }
                break;
            case 6:
                ot2 ot2Var3 = ((it2) obj).n;
                if (i == -1) {
                    ot2Var3.t1.d.j3.O(false);
                    ot2Var3.m1.E(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    v3bVar = ((e) contactsActivity).simpleActionBar;
                    if (v3bVar.N()) {
                        contactsActivity.o0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    jv6 jv6Var = contactsActivity.d0;
                    int m = jv6Var.m();
                    ef efVar = alertDialog$Builder.a;
                    if (m == 1) {
                        efVar.V = uo6.M0(2131751473, null);
                        efVar.X = uo6.M0(2131751474, null);
                    } else {
                        efVar.V = uo6.G(jv6Var.m(), "DeleteContactsTitle", new Object[0]);
                        efVar.X = uo6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(uo6.M0(2131751521, null), new dz2(contactsActivity));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new es2((byte) 3));
                    efVar.show();
                    efVar.i();
                    break;
                } else if (i == 1) {
                    xwa.H0 = !xwa.H0;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putBoolean("sortContactsByName", xwa.H0);
                    edit.apply();
                    contactsActivity.r = xwa.H0;
                    c4b c4bVar = contactsActivity.n;
                    if (c4bVar != null) {
                        cn.P3(c4bVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(k93.g).withEndAction(new bz2(contactsActivity, b3));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((g33) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((de3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((nm3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                eq3 eq3Var = (eq3) obj;
                ArrayList arrayList = eq3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (lp3Var = eq3Var.G0) != null) {
                    HashMap hashMap = lp3Var.F0;
                    eq3 eq3Var2 = lp3Var.P0;
                    if (i != 202) {
                        if (i == 203) {
                            if (lp3Var.O()) {
                                eq3Var2.showDialog(new a19((e) eq3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                lp3Var.k((qh7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            eq3 eq3Var3 = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                            eq3Var3.H2 = new zj9((Object) lp3Var, (byte) 26);
                            eq3Var2.presentFragment(eq3Var3);
                            break;
                        }
                    } else if (eq3Var2 != null && eq3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eq3Var2.getParentActivity());
                        String G = uo6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) cn.W2(uo6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) uo6.M0(2131745883, null));
                        efVar2.X = spannableStringBuilder;
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), new ou9((byte) 27));
                        alertDialog$Builder2.j(uo6.M0(2131751521, null), new l8a(lp3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            f8c.X(textView, d7c.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    wo3 wo3Var = eq3Var.K3;
                    if (wo3Var == null || !wo3Var.c()) {
                        sp3 sp3Var = eq3Var.D0;
                        if (sp3Var == null || !sp3Var.n) {
                            aVar = ((e) eq3Var).actionBar;
                            if (aVar.E()) {
                                lp3 lp3Var2 = eq3Var.G0;
                                if (lp3Var2 != null && lp3Var2.getVisibility() == 0) {
                                    lp3 lp3Var3 = eq3Var.G0;
                                    if (lp3Var3.E0) {
                                        lp3Var3.R(false);
                                        break;
                                    }
                                }
                                eq3Var.H3(true);
                                break;
                            } else if (eq3Var.q2 || eq3Var.b3 != 0 || eq3Var.d3 != 0) {
                                eq3Var.finishFragment();
                                break;
                            }
                        } else {
                            sp3Var.setIsEditing(false);
                            eq3Var.l5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) eq3Var).actionBar;
                        if (aVar2.E()) {
                            lp3 lp3Var4 = eq3Var.G0;
                            if (lp3Var4 != null && lp3Var4.getVisibility() == 0) {
                                lp3 lp3Var5 = eq3Var.G0;
                                if (lp3Var5.E0) {
                                    lp3Var5.R(false);
                                    break;
                                }
                            }
                            eq3Var.H3(true);
                            break;
                        } else {
                            eq3Var.K3.a();
                            lp3 lp3Var6 = eq3Var.G0;
                            if (lp3Var6 != null) {
                                lp3Var6.S();
                                break;
                            }
                        }
                    }
                } else {
                    byte b4 = 11;
                    if (i == 1) {
                        if (eq3Var.getParentActivity() != null) {
                            xwa.v = true;
                            xwa.z();
                            int[] iArr = new int[2];
                            eq3Var.j0.getLocationInWindow(iArr);
                            ((LaunchActivity) eq3Var.getParentActivity()).L0(false, true, (eq3Var.j0.getMeasuredWidth() / 2) + iArr[0], (eq3Var.j0.getMeasuredHeight() / 2) + iArr[1], new hg3(this, b4));
                            eq3Var.getNotificationsController().Y();
                            eq3Var.b3();
                            break;
                        }
                    } else if (i == 3) {
                        eq3Var.s5(true, true, true, false);
                        eq3Var.c0.b(true);
                        break;
                    } else if (i == 11) {
                        eq3Var.M4(eq3Var.I1);
                        break;
                    } else if (i == 109) {
                        xp4 xp4Var = new xp4(eq3Var, arrayList);
                        xp4Var.s1 = new uq2(this, (byte) 28);
                        eq3Var.showDialog(xp4Var);
                        break;
                    } else if (i == 110) {
                        ip7 ip7Var = (ip7) eq3Var.getMessagesController().V0().get(eq3Var.i0[0].h);
                        ArrayList z0 = xp4.z0(eq3Var, ip7Var, arrayList, false, false);
                        if (z0.size() + (ip7Var != null ? ip7Var.i.size() : 0) > 100) {
                            eq3Var.showDialog(el.K(eq3Var.getParentActivity(), uo6.M0(2131750733, null), uo6.M0(2131750734, null)).a);
                            break;
                        } else {
                            if (!z0.isEmpty()) {
                                ArrayList arrayList3 = ip7Var.i;
                                LongSparseIntArray longSparseIntArray = ip7Var.j;
                                arrayList3.addAll(z0);
                                for (int i3 = 0; i3 < z0.size(); i3++) {
                                    Long l = (Long) z0.get(i3);
                                    ip7Var.h.remove(l);
                                    longSparseIntArray.delete(l.longValue());
                                }
                                if (ip7Var.c()) {
                                    ip7Var.i.clear();
                                }
                                eo4.H0(ip7Var, ip7Var.g, ip7Var.b, ip7Var.c, ip7Var.n, ip7Var.m, ip7Var.h, ip7Var.i, longSparseIntArray, false, false, true, false, false, eq3Var, null);
                            }
                            long longValue = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                            UndoView D3 = eq3Var.D3();
                            if (D3 != null) {
                                D3.k(longValue, 21, Integer.valueOf(z0.size()), ip7Var, null, null);
                            }
                            eq3Var.H3(false);
                            break;
                        }
                    } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                        eq3Var.S4(eq3Var.N2, i, true, false, null);
                        break;
                    }
                }
                break;
            case 14:
                m14 m14Var = (m14) obj;
                int i4 = m14Var.x;
                ArrayList arrayList4 = m14Var.e;
                int i5 = m14Var.y;
                if (i == -1) {
                    if (m14Var.H == null) {
                        m14Var.j0();
                        break;
                    } else {
                        m14Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && m14Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(ps7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    qs7 messagesStorage = m14Var.getMessagesStorage();
                    messagesStorage.a.b(new br7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = m14Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String i7 = bxb.i(i5, "account");
                    i2 = ((e) m14Var).currentAccount;
                    edit2.putInt(i7, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(m14Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(m14Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(m14Var.getParentActivity(), appWidgetManager, i5);
                    }
                    i14 i14Var = m14Var.H;
                    if (i14Var != null) {
                        i14Var.e();
                        break;
                    } else {
                        m14Var.j0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((ga4) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                bn4 bn4Var = (bn4) obj;
                if (i == -1) {
                    if (bn4Var.g0(true)) {
                        bn4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    bn4Var.o0();
                    break;
                }
                break;
            case 17:
                eo4 eo4Var = (eo4) obj;
                if (i == -1) {
                    if (eo4Var.r0(true)) {
                        eo4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    eo4Var.E0();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                g35 g35Var = (g35) obj;
                if (i == -1) {
                    Runnable runnable = g35Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    g35Var.f((b17) g35Var.m0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((e85) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((b95) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((ed5) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                th5 th5Var = (th5) obj;
                if (i == -1) {
                    if (th5Var.onBackPressed(true)) {
                        th5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    th5Var.j0();
                    break;
                }
                break;
            case 24:
                ap5 ap5Var = (ap5) obj;
                if (i == -1) {
                    if (ap5Var.o0(true)) {
                        ap5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ap5Var.A0();
                    break;
                }
                break;
            case 25:
                fp5 fp5Var = (fp5) obj;
                if (i == -1) {
                    fp5Var.finishFragment();
                    break;
                } else if (i == 1 && !fp5Var.O) {
                    if (fp5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) fp5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cn.D3(fp5Var.c);
                        break;
                    } else {
                        fp5Var.O = true;
                        cn.x1(fp5Var.c);
                        fp5Var.c.setEnabled(false);
                        y3b y3bVar = fp5Var.w;
                        if (y3bVar != null) {
                            y3bVar.b(true);
                        }
                        if (fp5Var.P.g()) {
                            fp5Var.N = true;
                            break;
                        } else {
                            fp5Var.X = fp5Var.getMessagesController().S(fp5Var.c.getText().toString(), fp5Var.M, null, fp5Var.R, fp5Var.U, fp5Var.W, fp5Var.V, fp5Var.Y, fp5Var);
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (i == -1) {
                    ((kp5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((up5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((br5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((hy5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}
