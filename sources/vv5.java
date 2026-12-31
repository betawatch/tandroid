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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vv5(Object obj, Object obj2, Object obj3, byte b) {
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
        t8d t8dVar = null;
        switch (this.a) {
            case 0:
                xv5 xv5Var = (xv5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                if (xv5Var.h) {
                    xv5Var.d = arrayList;
                    xv5Var.e = arrayList2;
                    xv5Var.f();
                    xv5Var.n.r.e(false, true);
                    break;
                }
                break;
            case 1:
                qw5 qw5Var = (qw5) this.b;
                s8d s8dVar = (s8d) this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                qw5Var.e2 = true;
                break;
            case 2:
                bn3 bn3Var = (bn3) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                lw5 lw5Var = (lw5) bn3Var.b;
                if (jxbVar == null) {
                    boolean z = tLObject instanceof tmd;
                    qw5 qw5Var2 = lw5Var.c;
                    if (!z) {
                        lqb lqbVar = qw5Var2.m1;
                        if (lqbVar != null) {
                            int i2 = lqbVar.invitesCount - 1;
                            lqbVar.invitesCount = i2;
                            if (i2 < 0) {
                                lqbVar.invitesCount = 0;
                            }
                            wi7.c0(qw5Var2.a).C1(qw5Var2.m1.invitesCount, qw5Var2.Z1);
                        }
                        jt2 jt2Var = qw5Var2.c2;
                        if (jt2Var != null) {
                            kxb kxbVar = qw5Var2.k1;
                            snb snbVar = new snb();
                            vg1 vg1Var = (vg1) jt2Var.b;
                            ArrayList arrayList3 = vg1Var.t0;
                            int size = arrayList3.size();
                            kxbVar.revoked = true;
                            uob uobVar = new uob();
                            uobVar.invite = kxbVar;
                            snbVar.action = uobVar;
                            snbVar.date = (int) (System.currentTimeMillis() / 1000);
                            snbVar.user_id = zhf.h(vg1Var.getAccountInstance().a).n;
                            i = ((e) vg1Var).currentAccount;
                            if (new z77(i, snbVar, vg1Var.s0, vg1Var.r0, vg1Var.f, vg1Var.X, true).U != na2.y) {
                                vg1Var.W0();
                                int size2 = arrayList3.size() - size;
                                if (size2 > 0) {
                                    vg1Var.H0.N = true;
                                    tg1 tg1Var = vg1Var.I;
                                    tg1Var.p(tg1Var.h, size2);
                                    vg1Var.g1();
                                }
                                vg1Var.D0.remove(kxbVar.link);
                                break;
                            }
                        }
                    } else {
                        tmd tmdVar = (tmd) tLObject;
                        lqb lqbVar2 = qw5Var2.m1;
                        if (lqbVar2 != null) {
                            lqbVar2.exported_invite = tmdVar.new_invite;
                        }
                        if (qw5Var2.c2 != null) {
                            kxb kxbVar2 = lqbVar2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 3:
                zw5 zw5Var = (zw5) this.b;
                jxb jxbVar2 = (jxb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (jxbVar2 == null) {
                    zw5Var.s2 = (kxb) tLObject2;
                    lqb P0 = gg7.w1(zw5Var.a).P0(zw5Var.o2);
                    if (P0 != null) {
                        P0.exported_invite = zw5Var.s2;
                    }
                    if (zw5Var.s2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zw5Var.s2.link));
                        j41.j(zw5Var.j2).j();
                        zw5Var.dismiss();
                    }
                }
                zw5Var.r2 = false;
                break;
            case 4:
                b32 b32Var = (b32) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                b32Var.n = null;
                b32Var.d = arrayList4;
                b32Var.e = arrayList5;
                sz9 sz9Var = (sz9) b32Var.h;
                sz9Var.f(arrayList4, null);
                zw5 zw5Var2 = (zw5) b32Var.r;
                zw5Var2.E0(b32Var.f - 1);
                b32Var.f();
                if (!sz9Var.e() && b32Var.b() <= 2) {
                    zw5Var2.s1.e(false, true);
                    break;
                }
                break;
            case 5:
                wx5 wx5Var = (wx5) this.b;
                OverScroller overScroller = (OverScroller) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                if (wx5Var.E != null && overScroller.computeScrollOffset()) {
                    wx5Var.e0 = Math.max(0.0f, Math.min(wx5Var.d0, overScroller.getCurrY()));
                    wx5Var.E.invalidate();
                    wx5Var.E.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                b36 b36Var = (b36) this.c;
                jxb jxbVar3 = (jxb) this.d;
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                    if ("APP_VERSION_OUTDATED".equals(jxbVar3.text)) {
                        sk.u0(launchActivity, rf6.M0(2131743233, null), true);
                    } else {
                        launchActivity.G0(sk.K(launchActivity, null, rf6.M0(2131751028, null) + "\n" + jxbVar3.text));
                    }
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 7:
                jxb jxbVar4 = (jxb) this.b;
                wu1 wu1Var = (wu1) this.c;
                s8d s8dVar2 = (s8d) this.d;
                String str2 = LaunchActivity.I1;
                if (jxbVar4 == null) {
                    if (s8dVar2 != null && !iif.D(s8dVar2)) {
                        c50.w(rf6.a0(null, null, 2131747720, iif.k(s8dVar2, true)), j41.b0(wu1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    j41.b0(wu1Var).f0(jxbVar4, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                s8d s8dVar3 = (s8d) this.c;
                a56 a56Var = (a56) this.d;
                String str3 = LaunchActivity.I1;
                gg7.w1(launchActivity2.S).n4(s8dVar3, true, false);
                a56Var.a(s8dVar3);
                break;
            case 9:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                b36 b36Var2 = (b36) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str4 = LaunchActivity.I1;
                try {
                    b36Var2.run();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (tLObject3 instanceof tjd) {
                    tjd tjdVar = (tjd) tLObject3;
                    sk.u0(launchActivity3, tjdVar.message, tjdVar.update_app);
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
                    ws7.f(launchActivity4.S).k(ws7.E5, new Object[0]);
                    launchActivity4.q0(jArr, false);
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity5 = (LaunchActivity) this.b;
                zue zueVar = (zue) this.c;
                File file = (File) this.d;
                String str6 = LaunchActivity.I1;
                zueVar.b(file, zueVar.c);
                pm.h3(new i36(launchActivity5, b));
                break;
            case 12:
                LaunchActivity launchActivity6 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                zue zueVar2 = (zue) this.d;
                String str7 = LaunchActivity.I1;
                if (!(tLObject4 instanceof mbd)) {
                    launchActivity6.j0();
                    break;
                } else {
                    mbd mbdVar = (mbd) tLObject4;
                    launchActivity6.V0 = zueVar2;
                    launchActivity6.T0 = le4.t(null, mbdVar.document);
                    launchActivity6.U0 = mbdVar;
                    le4.I(zueVar2.I).a0(mbdVar.document, mbdVar, 1, 1);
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
                        if (ave.Q0(string) != null && !ave.Q0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (ave.Q0(string2) != null && ave.Q0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || ave.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        zue Q0 = ave.Q0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(Q0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                ws7.e().k(ws7.C4, Q0, Boolean.FALSE, new int[]{launchActivity7.B0.getMeasuredWidth() / 2, launchActivity7.B0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                ave.K1(Q0, false, -1, null);
                                break;
                            }
                        } else {
                            ws7.e().k(ws7.C4, Q0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = bwe.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(vci.c(intValue));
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
                        qe4.g(e3, true);
                        return;
                    }
                }
                break;
            case 14:
                p96 p96Var = (p96) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.d;
                p96Var.c();
                if (tLObject5 != null) {
                    led ledVar = (led) tLObject5;
                    if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                        sk.u0(p96Var.a, rf6.M0(2131743233, null), true);
                    }
                    j96 j96Var = new j96(p96Var, str13, (byte) 2);
                    if (!ledVar.has_password) {
                        nef nefVar = new nef(TextUtils.isEmpty(ledVar.email_unconfirmed_pattern) ? 6 : 5, ledVar);
                        nefVar.j0 = j96Var;
                        p96Var.v(nefVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.H = ledVar;
                        twoStepVerificationActivity.I = false;
                        p96Var.v(twoStepVerificationActivity, false);
                        j96Var.run();
                        break;
                    }
                }
                break;
            case 15:
                ws7 ws7Var = (ws7) this.b;
                ss7[] ss7VarArr = (ss7[]) this.c;
                b36 b36Var3 = (b36) this.d;
                ws7Var.n(ss7VarArr[0], ws7.k4);
                b36Var3.run();
                break;
            case 16:
                p96 p96Var2 = (p96) this.b;
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                Runnable runnable = (Runnable) this.d;
                if (p96.m == runnableArr2[0]) {
                    p96.m = null;
                    p96Var2.c();
                    runnable.run();
                    break;
                }
                break;
            case 17:
                p96 p96Var3 = (p96) this.b;
                Runnable[] runnableArr3 = (Runnable[]) this.c;
                vv5 vv5Var = (vv5) this.d;
                if (p96.m == runnableArr3[0]) {
                    p96.m = null;
                    pm.r(vv5Var);
                    p96Var3.c();
                    p96Var3.n();
                    break;
                }
                break;
            case 18:
                n96 n96Var = (n96) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                s8d s8dVar4 = (s8d) this.d;
                if (tLObject6 instanceof kud) {
                    kud kudVar = (kud) tLObject6;
                    n96Var.getMessagesController().o4(kudVar.users, false);
                    n96Var.getMessagesController().h4(kudVar.chats, false);
                    t8dVar = kudVar.full_user;
                }
                t8d t8dVar2 = t8dVar;
                pei.m(s8dVar4, false, t8dVar2 != null && t8dVar2.video_calls_available, n96Var.getParentActivity(), t8dVar2, n96Var.getAccountInstance());
                break;
            case 19:
                aa6 aa6Var = (aa6) this.b;
                ba6 ba6Var = (ba6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                z96 z96Var = aa6Var.h;
                if (z96Var != null && aa6Var.e == ba6Var) {
                    z96Var.a(clickableSpan);
                    aa6Var.e = null;
                    aa6Var.b.e(true);
                    break;
                }
                break;
            case 20:
                id6 id6Var = (id6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                jxb jxbVar5 = (jxb) this.d;
                int i4 = id6Var.e;
                if (!id6Var.w) {
                    if (tLObject7 instanceof csd) {
                        csd csdVar = (csd) tLObject7;
                        gg7.w1(i4).o4(csdVar.users, false);
                        gg7.w1(i4).h4(csdVar.chats, false);
                        id6Var.s = csdVar.call;
                        ws7.f(i4).k(ws7.H2, Long.valueOf(id6Var.s.id));
                    } else if (jxbVar5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(jxbVar5.text)) {
                        pm.h3(new gd6(id6Var, (byte) 7));
                    }
                    if (id6Var.L) {
                        Runnable runnable2 = id6Var.N;
                        if (runnable2 != null) {
                            pm.r(runnable2);
                        }
                        gd6 gd6Var = new gd6(id6Var, (byte) 8);
                        id6Var.N = gd6Var;
                        pm.i3(gd6Var, id6Var.o() ? 5000 : 20000);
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
                vg6 vg6Var = (vg6) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.d;
                ImageView imageView = new ImageView(vg6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                pm.i3(new vv5(vg6Var, viewGroup, gLSurfaceView, (byte) 23), 100L);
                break;
            case 23:
                vg6 vg6Var2 = (vg6) this.b;
                try {
                    ((ViewGroup) this.c).removeView((GLSurfaceView) this.d);
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
                vg6Var2.M = true;
                vg6Var2.finishFragment();
                break;
            case 24:
                vg6 vg6Var3 = (vg6) this.b;
                bf[] bfVarArr = (bf[]) this.c;
                mgc mgcVar = (mgc) this.d;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                vg6Var3.P0.c(mgcVar, 4, true, 0, 0L);
                vg6Var3.finishFragment();
                break;
            case 25:
                ih6 ih6Var = (ih6) this.b;
                hh6 hh6Var = (hh6) this.c;
                hh6 hh6Var2 = (hh6) this.d;
                ArrayList arrayList6 = ih6Var.M;
                if (hh6Var != null) {
                    arrayList6.remove(hh6Var);
                }
                arrayList6.add(hh6Var2);
                ih6Var.N.k(hh6Var2.a, hh6Var2);
                ih6.q();
                ws7.e().k(ws7.M4, new Object[0]);
                break;
            case 26:
                ((tl6) this.b).W1((String) this.c, (ngd) this.d);
                break;
            case 27:
                ((tl6) this.b).F1((Bundle) this.c, (ngd) ((TLObject) this.d), true);
                break;
            case 28:
                m00 m00Var = (m00) this.b;
                EditText editText = (EditText) this.c;
                AtomicReference atomicReference = (AtomicReference) this.d;
                editText.removeTextChangedListener(m00Var);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            default:
                ej6 ej6Var = (ej6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                tl6 tl6Var = ej6Var.d0;
                if (!(tLObject8 instanceof ded) || tl6Var.J != 3) {
                    if (!(tLObject8 instanceof eed)) {
                        if (tLObject8 instanceof fgd) {
                            tl6Var.S1((fgd) tLObject8, false);
                            break;
                        }
                    } else {
                        tl6Var.F1(bundle2, ((eed) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    tl6Var.finishFragment();
                    tl6Var.j0.run();
                    break;
                }
                break;
        }
    }
}
