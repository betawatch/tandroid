// default package

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs9 implements s01, NativeLifecycleLock.NativePointerRunnable, aw9, te, zv6, QuickAckDelegate, ni7, gb9, zt2, ea7, hb9, en8, c09, mb6, ib9, ujb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zs9(w6b w6bVar, e94 e94Var, b94 b94Var) {
        this.a = (byte) 22;
        this.b = w6bVar;
        this.c = b94Var;
    }

    @Override // en8
    public final void a(mfc mfcVar) {
        l0f l0fVar = (l0f) this.b;
        wu1 wu1Var = (wu1) this.c;
        if (mfcVar instanceof kgc) {
            mfc mfcVar2 = l0fVar.K.k.media;
            if (mfcVar2 instanceof kgc) {
                ((kgc) mfcVar).completions = ((kgc) mfcVar2).completions;
            }
        }
        l0fVar.K.k.media = mfcVar;
        wu1Var.getSendMessagesHelper().s(l0fVar.K, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // zt2
    public final void accept(Object obj) {
        phb phbVar = (phb) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        y43 y43Var = (y43) obj;
        ohb ohbVar = new ohb(y43Var.b, fk7.T(y43Var.a, y43Var.c));
        phbVar.c.add(ohbVar);
        long j = y43Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = phbVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            phbVar.g(ohbVar);
        }
    }

    @Override // aw9
    public final Object apply(Object obj) {
        cw9 cw9Var = (cw9) this.b;
        qc0 qc0Var = (qc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        pb0 pb0Var = cw9Var.d;
        ArrayList e = cw9Var.e(sQLiteDatabase, qc0Var, pb0Var.b);
        for (xr8 xr8Var : xr8.values()) {
            if (xr8Var != qc0Var.c) {
                int size = pb0Var.b - e.size();
                if (size <= 0) {
                    break;
                }
                e.addAll(cw9Var.e(sQLiteDatabase, qc0Var.b(xr8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < e.size(); i++) {
            sb.append(((dc0) e.get(i)).a);
            if (i < e.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new bw9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = e.listIterator();
        while (listIterator.hasNext()) {
            dc0 dc0Var = (dc0) listIterator.next();
            long j2 = dc0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                nb0 c = dc0Var.c.c();
                for (bw9 bw9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(bw9Var.a, bw9Var.b);
                }
                listIterator.set(new dc0(j2, dc0Var.b, c.b()));
            }
        }
        return e;
    }

    @Override // zv6
    public final void c(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((yv6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = wx3.c(((yv6) arrayList.get(i)).a);
                    if (wx3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // s01
    public final void cancel() {
        qv9 qv9Var = (qv9) this.b;
        qv9Var.b.removeCallbacks((jv9) this.c);
    }

    @Override // c09
    public final void d(iv7 iv7Var) {
        qf1 qf1Var = (qf1) this.b;
        fyb fybVar = (fyb) this.c;
        o6f o6fVar = (o6f) qf1Var.b;
        o6fVar.e.add(Integer.valueOf(fybVar.id));
        o6fVar.f0();
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        rsb rsbVar;
        ArrayList<ksb> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 11:
                ncb ncbVar = (ncb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = ncbVar.P;
                bm6 bm6Var = ncbVar.b;
                hcb hcbVar = ncbVar.y;
                HashMap hashMap = ncbVar.d;
                ArrayList arrayList3 = ncbVar.c;
                tcb tcbVar = ncbVar.d0;
                jy0 jy0Var = tcbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    dcb dcbVar = (dcb) arrayList2.get(i);
                    int i2 = dcbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            byte b2 = 9;
                            if (i2 == 9) {
                                byte b3 = dcbVar.q;
                                if (b3 != 0) {
                                    if (b3 != 1) {
                                        if (b3 != 5) {
                                            if (b3 == 6) {
                                                tcbVar.z1 = false;
                                                ncbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = ncbVar.getContext();
                                            int i4 = tcb.W1;
                                            bf bfVar = new bf(3, tcbVar.K0, context2);
                                            bfVar.r(500L);
                                            bke bkeVar = new bke();
                                            bkeVar.live_story = true;
                                            h4c h4cVar = tcbVar.l1;
                                            if (h4cVar == null) {
                                                h4cVar = new q4c();
                                            }
                                            bkeVar.peer = h4cVar;
                                            ConnectionsManager.getInstance(tcbVar.a).sendRequest(bkeVar, new z78((Object) ncbVar, (Object) bfVar, (Object) bkeVar, (byte) 27));
                                            break;
                                        }
                                    } else {
                                        h4c h4cVar2 = tcbVar.l1;
                                        long m = h4cVar2 != null ? nth.m(h4cVar2) : zhf.h(tcbVar.a).e();
                                        int i5 = tcb.W1;
                                        wx5 I = wx5.I(ncbVar, tcbVar.K0, view);
                                        I.b(R.drawable.msg_addfolder, rf6.M0(2131744203, null), new ys9(ncbVar, m, b2), false);
                                        I.k();
                                        wx5.e(I, gg7.w1(tcbVar.a).S1().A(m, true), tcbVar.t1, false, null, new li9(ncbVar, I, (byte) 21));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    xcb xcbVar = tcbVar.V1;
                                    if (xcbVar != null) {
                                        xcbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof rre) {
                            rre rreVar = (rre) view;
                            rreVar.setChecked(!rreVar.d());
                            dcbVar.k = rreVar.d();
                            byte b4 = dcbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        tcbVar.u1 = rreVar.d();
                                        ncbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = rreVar.d();
                                    tcbVar.w1 = d;
                                    boolean z = tcbVar.l1 instanceof j4c;
                                    wue wueVar = tcbVar.K0;
                                    if (d) {
                                        c41 G = new j41(jy0Var, wueVar).G(R.raw.msg_story_keep, 4, rf6.M0(z ? 2131744121 : 2131744085, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        c41 G2 = new j41(jy0Var, wueVar).G(R.raw.fire_on, 4, rf6.M0(z ? 2131744122 : 2131744099, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    ncbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = rreVar.d();
                                tcbVar.v1 = d2;
                                r11 = tcbVar.G1 == 4 ? (byte) 1 : (byte) 0;
                                wue wueVar2 = tcbVar.K0;
                                if (!d2) {
                                    c41 G3 = new j41(jy0Var, wueVar2).G(R.raw.passcode_lock_close, 4, rf6.M0(r11 != 0 ? 2131744097 : 2131744098, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    c41 G4 = new j41(jy0Var, wueVar2).G(R.raw.ic_save_to_gallery, 4, rf6.M0(r11 != 0 ? 2131744083 : 2131744084, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!dcbVar.n || !tcbVar.y1) {
                        byte b5 = dcbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            tcbVar.G1 = dcbVar.i;
                                            hcbVar.d.a();
                                        } else {
                                            iqb iqbVar = dcbVar.h;
                                            if (iqbVar != null) {
                                                long j = iqbVar.id;
                                                int i6 = tcb.W1;
                                                if (tcbVar.E0(iqbVar) > 200) {
                                                    try {
                                                        ncbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tcbVar.K0, ncbVar.getContext());
                                                    String M0 = rf6.M0(2131749036, null);
                                                    bf bfVar2 = alertDialog$Builder.a;
                                                    bfVar2.V = M0;
                                                    bfVar2.X = rf6.M0(2131749035, null);
                                                    c50.v(null, 2131747363, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            bm6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    ncbVar.j(true);
                                                } else {
                                                    iqb O0 = gg7.w1(tcbVar.a).O0(Long.valueOf(j));
                                                    lqb P0 = gg7.w1(tcbVar.a).P0(j);
                                                    if (P0 == null || (rsbVar = P0.participants) == null || (arrayList = rsbVar.participants) == null || arrayList.isEmpty() || P0.participants.participants.size() < P0.participants_count - 1) {
                                                        bf bfVar3 = ncbVar.K;
                                                        if (bfVar3 != null) {
                                                            bfVar3.dismiss();
                                                            ncbVar.K = null;
                                                        }
                                                        ncbVar.L = j;
                                                        bf bfVar4 = new bf(3, tcbVar.K0, ncbVar.getContext());
                                                        ncbVar.K = bfVar4;
                                                        bfVar4.r(50L);
                                                        wi7 c0 = wi7.c0(tcbVar.a);
                                                        c0.a.b(new a69(ncbVar, O0, c0, j));
                                                    } else {
                                                        ncbVar.e(j, P0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(ncbVar.M)) {
                                                        hcbVar.setText("");
                                                        ncbVar.M = null;
                                                        ncbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                s8d s8dVar = dcbVar.g;
                                                if (s8dVar != null) {
                                                    if (ncbVar.a == 0) {
                                                        tcbVar.G1 = 0;
                                                    }
                                                    long j2 = s8dVar.id;
                                                    HashSet hashSet = new HashSet(arrayList3);
                                                    if (arrayList3.contains(Long.valueOf(j2))) {
                                                        Iterator it = hashMap.entrySet().iterator();
                                                        while (it.hasNext()) {
                                                            Map.Entry entry = (Map.Entry) it.next();
                                                            if (((ArrayList) entry.getValue()).contains(Long.valueOf(j2))) {
                                                                it.remove();
                                                                hashSet.addAll((Collection) entry.getValue());
                                                            }
                                                        }
                                                        hashSet.remove(Long.valueOf(j2));
                                                        bm6Var.k(j2, Boolean.FALSE);
                                                    } else {
                                                        Iterator it2 = hashMap.entrySet().iterator();
                                                        while (it2.hasNext()) {
                                                            Map.Entry entry2 = (Map.Entry) it2.next();
                                                            if (((ArrayList) entry2.getValue()).contains(Long.valueOf(j2))) {
                                                                it2.remove();
                                                                hashSet.addAll((Collection) entry2.getValue());
                                                            }
                                                        }
                                                        hashSet.add(Long.valueOf(j2));
                                                        if (!TextUtils.isEmpty(ncbVar.M)) {
                                                            hcbVar.setText("");
                                                            ncbVar.M = null;
                                                            ncbVar.h(false);
                                                        }
                                                        bm6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    ncbVar.j(true);
                                                }
                                            }
                                        }
                                        ncbVar.g(true);
                                        ncbVar.f(true);
                                        hcbVar.P = true;
                                        break;
                                    } else {
                                        if (tcbVar.G1 == 4) {
                                            tcbVar.F1 = 4;
                                            tcbVar.k1.C(1);
                                        }
                                        tcbVar.G1 = 4;
                                        ncbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (tcbVar.G1 == 2) {
                                        tcbVar.F1 = 2;
                                        tcbVar.k1.C(1);
                                    }
                                    tcbVar.G1 = 2;
                                    ncbVar.g(true);
                                    break;
                                }
                            } else {
                                if (tcbVar.G1 == 3 || (tcbVar.q1.isEmpty() && tcbVar.r1.isEmpty())) {
                                    tcbVar.F1 = 3;
                                    tcbVar.k1.C(1);
                                }
                                tcbVar.G1 = 3;
                                ncbVar.g(true);
                                break;
                            }
                        } else {
                            if (tcbVar.G1 == 1 || tcbVar.C0().isEmpty()) {
                                tcbVar.F1 = 1;
                                tcbVar.k1.C(1);
                            }
                            tcbVar.G1 = 1;
                            ncbVar.g(true);
                            break;
                        }
                    } else {
                        new zbb(context, tcbVar.a, tcbVar.D1, tcbVar.l1, new fcb(ncbVar, r11), tcbVar.K0).show();
                        break;
                    }
                }
                break;
            case 14:
                ((ThemeActivity) obj2).H0((Context) obj, view, i, f);
                break;
            default:
                wjf wjfVar = (wjf) obj;
                aff G5 = ((pgf) obj2).j3.G(i);
                if (G5 != null) {
                    wjfVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        z7f z7fVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 16:
                c0 c0Var = (c0) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (i >= 0 && i < d0Var.e.size()) {
                    yue yueVar = (yue) d0Var.e.get(i);
                    if (yueVar.a >= 100 && !yueVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = rf6.M0(2131747329, "OpenInEditor");
                        String M02 = rf6.M0(2131744949, "ShareTheme");
                        c1d c1dVar = yueVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (c1dVar == null || !c1dVar.creator) ? null : rf6.M0(2131743558, "ThemeSetUrl"), rf6.M0(2131751409, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        dr5 dr5Var = new dr5(c0Var, yueVar, d0Var, b2);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.T = charSequenceArr;
                        bfVar.U = iArr;
                        bfVar.Q = dr5Var;
                        themeActivity.showDialog(bfVar);
                        bfVar.m(bfVar.O0.size() - 1, ave.v0(null, ave.k7, false), ave.v0(null, ave.j7, false));
                        break;
                    }
                }
                break;
            default:
                gr1 gr1Var = (gr1) obj;
                fyb fybVar = ((x6f) ((ArrayList) ((b7f) obj2).s.d).get(i)).a;
                if (fybVar != null && (z7fVar = gr1Var.a.k2) != null && z7fVar.l(fybVar, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        w6b w6bVar = (w6b) this.b;
        b94 b94Var = (b94) this.c;
        sr9 sr9Var = (sr9) obj;
        ((r9f) w6bVar.b).p.getClass();
        sr9Var.getClass();
        qe4.g(b94Var, true);
        sr9Var.b.countDown();
    }

    @Override // ujb
    public final Object l() {
        byte b = this.a;
        Object obj = this.c;
        yb0 yb0Var = (yb0) this.b;
        switch (b) {
            case 26:
                Iterable iterable = (Iterable) obj;
                cw9 cw9Var = (cw9) yb0Var.c;
                cw9Var.getClass();
                if (iterable.iterator().hasNext()) {
                    cw9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(cw9.j(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((cw9) yb0Var.i).f(((Integer) r2.getValue()).intValue(), ci6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        boolean z;
        fo5 fo5Var;
        byte b = this.a;
        byte b2 = 11;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                sk3 sk3Var = (sk3) obj2;
                sk3Var.getClass();
                bfVar.dismiss();
                sk3Var.P0.getDownloadController().j((ArrayList) obj);
                sk3Var.Q(false);
                break;
            case 7:
                y5a y5aVar = (y5a) obj2;
                s8d s8dVar = (s8d) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    y5aVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    da8 da8Var = new da8(y5aVar, s8dVar, twoStepVerificationActivity, b2);
                    twoStepVerificationActivity.c0 = (byte) 0;
                    twoStepVerificationActivity.e0 = da8Var;
                    T.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 10:
                ((Runnable) obj2).run();
                sle sleVar = new sle();
                sleVar.stickerset = cw6.c0((rzc) obj);
                ConnectionsManager.getInstance(zhf.w0).sendRequest(sleVar, new mf1(b2));
                break;
            case 13:
                ((ThemeActivity) obj2).F0((q8b) obj);
                break;
            case 17:
                c0 c0Var = (c0) obj2;
                zue zueVar = (zue) obj;
                c0Var.getClass();
                gg7.w1(zueVar.I).N4(zueVar, null, zueVar == ave.J, true);
                HashMap hashMap = ave.H;
                if (zueVar.b == null) {
                    z = false;
                } else {
                    if (ave.I == zueVar) {
                        ave.q(ave.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zueVar == ave.J) {
                        ave.J = (zue) hashMap.get("Dark Blue");
                    }
                    zueVar.s();
                    ave.G.remove(zueVar);
                    hashMap.remove(zueVar.a);
                    vue vueVar = zueVar.m0;
                    if (vueVar != null) {
                        vueVar.a();
                    }
                    ave.F.remove(zueVar);
                    new File(zueVar.b).delete();
                    ave.x1(true, false);
                }
                if (z) {
                    fo5Var = ((e) c0Var.e).parentLayout;
                    ((ActionBarLayout) fo5Var).W(true, true);
                }
                ws7.e().k(ws7.x4, new Object[0]);
                break;
            case 23:
                ((nef) obj2).z0((byte[]) obj);
                break;
            case 28:
                Runnable runnable = (Runnable) obj;
                nif nifVar = ((zif) obj2).n;
                if (nifVar != null) {
                    nifVar.run();
                }
                runnable.run();
                break;
            default:
                mtf mtfVar = (mtf) obj2;
                ((boolean[]) obj)[0] = true;
                mtfVar.s0 = 17;
                Intent intent = new Intent(mtfVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", mtfVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", mtfVar.a);
                try {
                    mtfVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        hba hbaVar = (hba) this.b;
        fac facVar = (fac) this.c;
        pm.h3(new l9a(hbaVar, facVar, facVar.id, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ni7
    public final void s(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                tla tlaVar = (tla) obj2;
                e eVar = tlaVar.k1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((ss7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(ws7.L2, Long.valueOf(tlaVar.c1), (s8d) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().g5(false);
                break;
            default:
                iqb iqbVar = (iqb) obj;
                l6f l6fVar = (l6f) ((aa2) obj2).c;
                l6fVar.getNotificationCenter().n(l6fVar, 4);
                l6fVar.getNotificationCenter().k(4, new Object[0]);
                l6fVar.finishFragment();
                l6fVar.getNotificationCenter().k(ws7.L2, Long.valueOf(-iqbVar.id), null, iqbVar, Boolean.valueOf(z));
                break;
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ zs9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        ((RtpReceiver) this.b).lambda$SetObserver$4((RtpReceiver.Observer) this.c, j);
    }

    @Override // ib9
    public final void g() {
    }

    @Override // c09
    public final void k() {
    }

    @Override // ib9
    public final void h(float f) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void i(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        pgf pgfVar = (pgf) this.b;
        xjf xjfVar = (xjf) this.c;
        aff G = pgfVar.j3.G(i);
        if (G == null) {
            return false;
        }
        return xjfVar.f(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
