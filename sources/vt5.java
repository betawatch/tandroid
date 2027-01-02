// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.OverScroller;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vt5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        byte b = 2;
        x8d x8dVar = null;
        switch (this.a) {
            case 0:
                c40 c40Var = (c40) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                if (c40Var.e) {
                    c40Var.d = arrayList;
                    c40Var.h = arrayList2;
                    c40Var.f();
                    ((zt5) c40Var.r).r.e(false, true);
                    break;
                }
                break;
            case 1:
                ou5 ou5Var = (ou5) this.b;
                w8d w8dVar = (w8d) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                ou5Var.e2 = true;
                break;
            case 2:
                kg4 kg4Var = (kg4) this.b;
                bvb bvbVar = (bvb) this.c;
                TLObject tLObject = (TLObject) this.d;
                ju5 ju5Var = (ju5) kg4Var.a;
                if (bvbVar == null) {
                    boolean z = tLObject instanceof ymd;
                    ou5 ou5Var2 = ju5Var.c;
                    if (!z) {
                        nlb nlbVar = ou5Var2.m1;
                        if (nlbVar != null) {
                            int i2 = nlbVar.invitesCount - 1;
                            nlbVar.invitesCount = i2;
                            if (i2 < 0) {
                                nlbVar.invitesCount = 0;
                            }
                            hg7.c0(ou5Var2.a).C1(ou5Var2.m1.invitesCount, ou5Var2.Z1);
                        }
                        pk6 pk6Var = ou5Var2.c2;
                        if (pk6Var != null) {
                            cvb cvbVar = ou5Var2.k1;
                            rib ribVar = new rib();
                            pg1 pg1Var = (pg1) pk6Var.b;
                            ArrayList arrayList3 = pg1Var.t0;
                            int size = arrayList3.size();
                            cvbVar.revoked = true;
                            tjb tjbVar = new tjb();
                            tjbVar.invite = cvbVar;
                            ribVar.action = tjbVar;
                            ribVar.date = (int) (System.currentTimeMillis() / 1000);
                            ribVar.user_id = yhf.h(pg1Var.getAccountInstance().a).n;
                            i = ((e) pg1Var).currentAccount;
                            if (new n57(i, ribVar, pg1Var.s0, pg1Var.r0, pg1Var.f, pg1Var.X, true).U != s92.y) {
                                pg1Var.W0();
                                int size2 = arrayList3.size() - size;
                                if (size2 > 0) {
                                    pg1Var.H0.N = true;
                                    ng1 ng1Var = pg1Var.I;
                                    ng1Var.p(ng1Var.h, size2);
                                    pg1Var.g1();
                                }
                                pg1Var.D0.remove(cvbVar.link);
                                break;
                            }
                        }
                    } else {
                        ymd ymdVar = (ymd) tLObject;
                        nlb nlbVar2 = ou5Var2.m1;
                        if (nlbVar2 != null) {
                            nlbVar2.exported_invite = ymdVar.new_invite;
                        }
                        if (ou5Var2.c2 != null) {
                            cvb cvbVar2 = nlbVar2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 3:
                xu5 xu5Var = (xu5) this.b;
                bvb bvbVar2 = (bvb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (bvbVar2 == null) {
                    xu5Var.s2 = (cvb) tLObject2;
                    nlb P0 = rd7.w1(xu5Var.a).P0(xu5Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = xu5Var.s2;
                    }
                    if (xu5Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xu5Var.s2.link));
                        d41.j(xu5Var.j2).j();
                        xu5Var.dismiss();
                    }
                }
                xu5Var.r2 = false;
                break;
            case 4:
                o22 o22Var = (o22) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                o22Var.n = null;
                o22Var.d = arrayList4;
                o22Var.e = arrayList5;
                jv9 jv9Var = (jv9) o22Var.h;
                jv9Var.f(arrayList4, null);
                xu5 xu5Var2 = (xu5) o22Var.r;
                xu5Var2.F0(o22Var.f - 1);
                o22Var.f();
                if (!jv9Var.e() && o22Var.b() <= 2) {
                    xu5Var2.s1.e(false, true);
                    break;
                }
                break;
            case 5:
                uv5 uv5Var = (uv5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (uv5Var.E != null && overScroller.computeScrollOffset()) {
                    uv5Var.e0 = Math.max(0.0f, Math.min(uv5Var.d0, overScroller.getCurrY()));
                    uv5Var.E.invalidate();
                    uv5Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                y06 y06Var = (y06) this.c;
                bvb bvbVar3 = (bvb) this.d;
                String str = LaunchActivity.I1;
                try {
                    y06Var.run();
                    if ("APP_VERSION_OUTDATED".equals(bvbVar3.text)) {
                        sk.u0(launchActivity, md6.M0(2131743171, null), true);
                    } else {
                        launchActivity.G0(sk.K(launchActivity, null, md6.M0(2131751028, null) + "\n" + bvbVar3.text));
                    }
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 7:
                bvb bvbVar4 = (bvb) this.b;
                ku1 ku1Var = (ku1) this.c;
                w8d w8dVar2 = (w8d) this.d;
                String str2 = LaunchActivity.I1;
                if (bvbVar4 == null) {
                    if (w8dVar2 != null && !hif.D(w8dVar2)) {
                        b50.w(md6.a0(null, null, 2131747720, hif.k(w8dVar2, true)), d41.b0(ku1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    d41.b0(ku1Var).f0(bvbVar4, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                w8d w8dVar3 = (w8d) this.c;
                w26 w26Var = (w26) this.d;
                String str3 = LaunchActivity.I1;
                rd7.w1(launchActivity2.S).n4(w8dVar3, true, false);
                w26Var.a(w8dVar3);
                break;
            case 9:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                y06 y06Var2 = (y06) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str4 = LaunchActivity.I1;
                try {
                    y06Var2.run();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                if (tLObject3 instanceof xjd) {
                    xjd xjdVar = (xjd) tLObject3;
                    sk.u0(launchActivity3, xjdVar.message, xjdVar.update_app);
                    break;
                }
                break;
            case 10:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                int[] iArr = (int[]) this.c;
                long[] jArr = (long[]) this.d;
                String str5 = LaunchActivity.I1;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    jq7.f(launchActivity4.S).k(jq7.E5, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                dve dveVar = (dve) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.I1;
                dveVar.b(file, dveVar.c);
                pm.h3(new e16(launchActivity5, b));
                break;
            case 12:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                dve dveVar2 = (dve) this.d;
                String str7 = LaunchActivity.I1;
                if (!(tLObject4 instanceof qbd)) {
                    launchActivity6.j0();
                    break;
                } else {
                    qbd qbdVar = (qbd) tLObject4;
                    launchActivity6.V0 = dveVar2;
                    launchActivity6.T0 = sc4.t(null, qbdVar.document);
                    launchActivity6.U0 = qbdVar;
                    sc4.I(dveVar2.I).a0(qbdVar.document, qbdVar, 1, 1);
                    break;
                }
            case 13:
                il ilVar = (il) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                LaunchActivity launchActivity7 = (LaunchActivity) ilVar.b;
                String str10 = LaunchActivity.I1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (eve.Q0(string) != null && !eve.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (eve.Q0(string2) != null && eve.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || eve.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        dve Q0 = eve.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                jq7.e().k(jq7.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                eve.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            jq7.e().k(jq7.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = fwe.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(aei.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.z0(true);
                        if (pm.S1() && (actionBarLayout = launchActivity7.u0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        xc4.g(e3, true);
                        return;
                    }
                }
                break;
            case 14:
                m76 m76Var = (m76) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                m76Var.c();
                if (tLObject5 != null) {
                    oed oedVar = (oed) tLObject5;
                    if (!TwoStepVerificationActivity.h0(oedVar, false)) {
                        sk.u0(m76Var.a, md6.M0(2131743171, null), true);
                    }
                    g76 g76Var = new g76(m76Var, str13, (byte) 2);
                    if (!oedVar.has_password) {
                        mef mefVar = new mef(TextUtils.isEmpty(oedVar.email_unconfirmed_pattern) ? 6 : 5, oedVar);
                        mefVar.j0 = g76Var;
                        m76Var.v(mefVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = oedVar;
                        twoStepVerificationActivity.I = false;
                        m76Var.v(twoStepVerificationActivity, false);
                        g76Var.run();
                        break;
                    }
                }
                break;
            case 15:
                jq7 jq7Var = (jq7) this.b;
                fq7[] fq7VarArr = (fq7[]) this.c;
                y06 y06Var3 = (y06) this.d;
                jq7Var.n(fq7VarArr[0], jq7.k4);
                y06Var3.run();
                break;
            case 16:
                m76 m76Var2 = (m76) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (m76.m == runnableArr2[0]) {
                    m76.m = null;
                    m76Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 17:
                m76 m76Var3 = (m76) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                vt5 vt5Var = (vt5) this.d;
                if (m76.m == runnableArr3[0]) {
                    m76.m = null;
                    pm.r(vt5Var);
                    m76Var3.c();
                    m76Var3.n();
                    break;
                }
                break;
            case 18:
                k76 k76Var = (k76) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                w8d w8dVar4 = (w8d) this.d;
                if (tLObject6 instanceof pud) {
                    pud pudVar = (pud) tLObject6;
                    k76Var.getMessagesController().o4(pudVar.users, false);
                    k76Var.getMessagesController().h4(pudVar.chats, false);
                    x8dVar = pudVar.full_user;
                }
                x8d x8dVar2 = x8dVar;
                efi.m(w8dVar4, false, x8dVar2 != null && x8dVar2.video_calls_available, k76Var.getParentActivity(), x8dVar2, k76Var.getAccountInstance());
                break;
            case 19:
                x76 x76Var = (x76) this.b;
                y76 y76Var = (y76) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                w76 w76Var = x76Var.h;
                if (w76Var != null && x76Var.e == y76Var) {
                    w76Var.a(clickableSpan);
                    x76Var.e = null;
                    x76Var.b.f(true);
                    break;
                }
                break;
            case 20:
                gb6 gb6Var = (gb6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                bvb bvbVar5 = (bvb) this.d;
                int i4 = gb6Var.e;
                if (!gb6Var.w) {
                    if (tLObject7 instanceof hsd) {
                        hsd hsdVar = (hsd) tLObject7;
                        rd7.w1(i4).o4(hsdVar.users, false);
                        rd7.w1(i4).h4(hsdVar.chats, false);
                        gb6Var.s = hsdVar.call;
                        jq7.f(i4).k(jq7.H2, Long.valueOf(gb6Var.s.id));
                    } else if (bvbVar5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(bvbVar5.text)) {
                        pm.h3(new eb6(gb6Var, (byte) 7));
                    }
                    if (gb6Var.L) {
                        Runnable runnable2 = gb6Var.N;
                        if (runnable2 != null) {
                            pm.r(runnable2);
                        }
                        eb6 eb6Var = new eb6(gb6Var, (byte) 8);
                        gb6Var.N = eb6Var;
                        pm.i3(eb6Var, gb6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 21:
                int[] iArr2 = (int[]) this.b;
                int[] iArr3 = (int[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                int i5 = iArr2[0] + 1;
                iArr2[0] = i5;
                if (i5 >= iArr3[0] && runnable3 != null) {
                    runnable3.run();
                    break;
                }
                break;
            case 22:
                qe6 qe6Var = (qe6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(qe6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
                pm.i3(new vt5(qe6Var, viewGroup, gLSurfaceView, (byte) 23), 100L);
                break;
            case 23:
                qe6 qe6Var2 = (qe6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
                qe6Var2.M = true;
                qe6Var2.finishFragment();
                break;
            case 24:
                qe6 qe6Var3 = (qe6) this.b;
                bf[] bfVarArr = (bf[]) this.c;
                gfc gfcVar = (gfc) this.d;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                qe6Var3.P0.d(gfcVar, 4, true, 0, 0L);
                qe6Var3.finishFragment();
                break;
            case 25:
                df6 df6Var = (df6) this.b;
                cf6 cf6Var = (cf6) this.c;
                cf6 cf6Var2 = (cf6) this.d;
                ArrayList arrayList6 = df6Var.M;
                if (cf6Var != null) {
                    arrayList6.remove(cf6Var);
                }
                arrayList6.add(cf6Var2);
                df6Var.N.k(cf6Var2.a, cf6Var2);
                df6.q();
                jq7.e().k(jq7.M4, new Object[0]);
                break;
            case 26:
                ((pj6) this.b).W1((String) this.c, (qgd) this.d);
                break;
            case 27:
                ((pj6) this.b).F1((Bundle) this.c, (qgd) ((TLObject) this.d), true);
                break;
            case 28:
                l00 l00Var = (l00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(l00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            default:
                zg6 zg6Var = (zg6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                pj6 pj6Var = zg6Var.d0;
                if (!(tLObject8 instanceof ged) || pj6Var.J != 3) {
                    if (!(tLObject8 instanceof hed)) {
                        if (tLObject8 instanceof igd) {
                            pj6Var.S1((igd) tLObject8, false);
                            break;
                        }
                    } else {
                        pj6Var.F1(bundle2, ((hed) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    pj6Var.finishFragment();
                    pj6Var.j0.run();
                    break;
                }
                break;
        }
    }
}
