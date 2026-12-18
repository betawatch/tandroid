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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xj2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        z2b z2bVar;
        io3 io3Var;
        a aVar;
        a aVar2;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                zj2 zj2Var = (zj2) obj;
                if (i == -1) {
                    if (zj2Var.onBackPressed(true)) {
                        zj2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    zj2Var.m0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((gr2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((nr2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((yr2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                ns2 ns2Var = ((hs2) obj).n;
                if (i == -1) {
                    if (ns2Var.G1) {
                        ns2Var.dismiss();
                        break;
                    } else {
                        ns2Var.t1.d.k3.O(false);
                        ns2Var.m1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    ns2Var.l1.a(true, true);
                    ns2Var.m0(false);
                    ns2Var.L1 = null;
                    ns2Var.z1.k3.O(true);
                    ns2Var.x1.r.getText().clear();
                    ns2Var.x1.r.requestFocus();
                    cm.H3(ns2Var.x1.r);
                    break;
                }
                break;
            case 5:
                ns2 ns2Var2 = ((is2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", ns2Var2.n1);
                    ns2Var2.s1.presentFragment(new nr2(bundle));
                    ns2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    ns2Var2.k1.a(true, true);
                    ns2Var2.m0(false);
                    TextUtils.isEmpty(ns2Var2.K1);
                    ns2Var2.K1 = null;
                    ns2Var2.y1.h(0L, ns2Var2.n1, 0L, 0L, null, false, null, true);
                    ns2Var2.w1.r.getText().clear();
                    ns2Var2.w1.r.requestFocus();
                    cm.H3(ns2Var2.w1.r);
                    break;
                }
                break;
            case 6:
                ns2 ns2Var3 = ((hs2) obj).n;
                if (i == -1) {
                    ns2Var3.t1.d.k3.O(false);
                    ns2Var3.m1.E(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    z2bVar = ((e) contactsActivity).simpleActionBar;
                    if (z2bVar.K()) {
                        contactsActivity.o0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    cu6 cu6Var = contactsActivity.d0;
                    int m = cu6Var.m();
                    ee eeVar = alertDialog$Builder.a;
                    if (m == 1) {
                        eeVar.V = on6.M0(2131751509, null);
                        eeVar.X = on6.M0(2131751510, null);
                    } else {
                        eeVar.V = on6.G(cu6Var.m(), "DeleteContactsTitle", new Object[0]);
                        eeVar.X = on6.M0(2131751508, null);
                    }
                    alertDialog$Builder.j(on6.M0(2131751557, null), new cy2(contactsActivity));
                    alertDialog$Builder.g(on6.M0(2131752564, null), new dr2((byte) 3));
                    eeVar.show();
                    eeVar.i();
                    break;
                } else if (i == 1) {
                    hwa.H0 = !hwa.H0;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putBoolean("sortContactsByName", hwa.H0);
                    edit.apply();
                    contactsActivity.r = hwa.H0;
                    g3b g3bVar = contactsActivity.n;
                    if (g3bVar != null) {
                        cm.O3(g3bVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(i83.g).withEndAction(new ay2(contactsActivity, b3));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((g23) obj).finishFragment();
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
                    ((bd3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((ll3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                bp3 bp3Var = (bp3) obj;
                ArrayList arrayList = bp3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (io3Var = bp3Var.G0) != null) {
                    HashMap hashMap = io3Var.F0;
                    bp3 bp3Var2 = io3Var.P0;
                    if (i != 202) {
                        if (i == 203) {
                            if (io3Var.O()) {
                                bp3Var2.showDialog(new m09((e) bp3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                io3Var.h((ug7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            bp3 bp3Var3 = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
                            bp3Var3.H2 = new dp9((Object) io3Var, (byte) 24);
                            bp3Var2.presentFragment(bp3Var3);
                            break;
                        }
                    } else if (bp3Var2 != null && bp3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bp3Var2.getParentActivity());
                        String G = on6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) cm.V2(on6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) on6.M0(2131745925, null));
                        eeVar2.X = spannableStringBuilder;
                        alertDialog$Builder2.g(on6.M0(2131752564, null), new xt9((byte) 27));
                        alertDialog$Builder2.j(on6.M0(2131751557, null), new g8a(io3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    tn3 tn3Var = bp3Var.K3;
                    if (tn3Var == null || !tn3Var.c()) {
                        po3 po3Var = bp3Var.D0;
                        if (po3Var == null || !po3Var.n) {
                            aVar = ((e) bp3Var).actionBar;
                            if (aVar.B()) {
                                io3 io3Var2 = bp3Var.G0;
                                if (io3Var2 != null && io3Var2.getVisibility() == 0) {
                                    io3 io3Var3 = bp3Var.G0;
                                    if (io3Var3.E0) {
                                        io3Var3.R(false);
                                        break;
                                    }
                                }
                                bp3Var.H3(true);
                                break;
                            } else if (bp3Var.q2 || bp3Var.b3 != 0 || bp3Var.d3 != 0) {
                                bp3Var.finishFragment();
                                break;
                            }
                        } else {
                            po3Var.setIsEditing(false);
                            bp3Var.l5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) bp3Var).actionBar;
                        if (aVar2.B()) {
                            io3 io3Var4 = bp3Var.G0;
                            if (io3Var4 != null && io3Var4.getVisibility() == 0) {
                                io3 io3Var5 = bp3Var.G0;
                                if (io3Var5.E0) {
                                    io3Var5.R(false);
                                    break;
                                }
                            }
                            bp3Var.H3(true);
                            break;
                        } else {
                            bp3Var.K3.a();
                            io3 io3Var6 = bp3Var.G0;
                            if (io3Var6 != null) {
                                io3Var6.S();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (bp3Var.getParentActivity() != null) {
                        hwa.w = true;
                        hwa.x();
                        int[] iArr = new int[2];
                        bp3Var.j0.getLocationInWindow(iArr);
                        ((LaunchActivity) bp3Var.getParentActivity()).K0(false, true, (bp3Var.j0.getMeasuredWidth() / 2) + iArr[0], (bp3Var.j0.getMeasuredHeight() / 2) + iArr[1], new pi3((Object) this, (byte) 8));
                        bp3Var.getNotificationsController().Y();
                        bp3Var.b3();
                        break;
                    }
                } else if (i == 3) {
                    bp3Var.t5(true, true, true, false);
                    bp3Var.c0.b(true);
                    break;
                } else if (i == 11) {
                    bp3Var.M4(bp3Var.I1);
                    break;
                } else if (i == 109) {
                    so4 so4Var = new so4(bp3Var, arrayList);
                    so4Var.s1 = new lz2(this, (byte) 25);
                    bp3Var.showDialog(so4Var);
                    break;
                } else if (i == 110) {
                    ko7 ko7Var = (ko7) bp3Var.getMessagesController().T0().get(bp3Var.i0[0].h);
                    ArrayList x0 = so4.x0(bp3Var, ko7Var, arrayList, false, false);
                    if (x0.size() + (ko7Var != null ? ko7Var.i.size() : 0) > 100) {
                        bp3Var.showDialog(ek.K(bp3Var.getParentActivity(), on6.M0(2131750769, null), on6.M0(2131750770, null)).a);
                        break;
                    } else {
                        if (!x0.isEmpty()) {
                            ArrayList arrayList3 = ko7Var.i;
                            LongSparseIntArray longSparseIntArray = ko7Var.j;
                            arrayList3.addAll(x0);
                            for (int i3 = 0; i3 < x0.size(); i3++) {
                                Long l = (Long) x0.get(i3);
                                ko7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (ko7Var.c()) {
                                ko7Var.i.clear();
                            }
                            bn4.H0(ko7Var, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, longSparseIntArray, false, false, true, false, false, bp3Var, null);
                        }
                        long longValue = x0.size() == 1 ? ((Long) x0.get(0)).longValue() : 0L;
                        UndoView D3 = bp3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(x0.size()), ko7Var, null, null);
                        }
                        bp3Var.H3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    bp3Var.S4(bp3Var.N2, i, true, false, null);
                    break;
                }
                break;
            case 14:
                h04 h04Var = (h04) obj;
                int i4 = h04Var.x;
                ArrayList arrayList4 = h04Var.e;
                int i5 = h04Var.y;
                if (i == -1) {
                    if (h04Var.H == null) {
                        h04Var.j0();
                        break;
                    } else {
                        h04Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && h04Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(rr7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    sr7 messagesStorage = h04Var.getMessagesStorage();
                    messagesStorage.a.b(new eq7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = h04Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String l2 = le9.l(i5, "account");
                    i2 = ((e) h04Var).currentAccount;
                    edit2.putInt(l2, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(h04Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(h04Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(h04Var.getParentActivity(), appWidgetManager, i5);
                    }
                    d04 d04Var = h04Var.H;
                    if (d04Var != null) {
                        d04Var.e();
                        break;
                    } else {
                        h04Var.j0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((b94) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                zl4 zl4Var = (zl4) obj;
                if (i == -1) {
                    if (zl4Var.g0(true)) {
                        zl4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    zl4Var.o0();
                    break;
                }
                break;
            case 17:
                bn4 bn4Var = (bn4) obj;
                if (i == -1) {
                    if (bn4Var.r0(true)) {
                        bn4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    bn4Var.E0();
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
                e25 e25Var = (e25) obj;
                if (i == -1) {
                    Runnable runnable = e25Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    e25Var.f((f07) e25Var.m0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((y65) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((u75) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((yb5) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                qg5 qg5Var = (qg5) obj;
                if (i == -1) {
                    if (qg5Var.onBackPressed(true)) {
                        qg5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    qg5Var.j0();
                    break;
                }
                break;
            case 24:
                xn5 xn5Var = (xn5) obj;
                if (i == -1) {
                    if (xn5Var.o0(true)) {
                        xn5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    xn5Var.A0();
                    break;
                }
                break;
            case 25:
                co5 co5Var = (co5) obj;
                if (i == -1) {
                    co5Var.finishFragment();
                    break;
                } else if (i == 1 && !co5Var.O) {
                    if (co5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) co5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cm.C3(co5Var.c);
                        break;
                    } else {
                        co5Var.O = true;
                        cm.w1(co5Var.c);
                        co5Var.c.setEnabled(false);
                        c3b c3bVar = co5Var.w;
                        if (c3bVar != null) {
                            c3bVar.b(true);
                        }
                        if (co5Var.P.g()) {
                            co5Var.N = true;
                            break;
                        } else {
                            co5Var.X = co5Var.getMessagesController().S(co5Var.c.getText().toString(), co5Var.M, null, co5Var.R, co5Var.U, co5Var.W, co5Var.V, co5Var.Y, co5Var);
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (i == -1) {
                    ((ho5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ro5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((yp5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((ex5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}
