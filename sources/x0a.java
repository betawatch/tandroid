// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x0a implements y0a, vd, my6, QuickAckDelegate, vmc, ql7, sf9, ew2, md7, tf9, pq8, d49, uf9, tqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0a(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // pq8
    public final void a(TLRPC.MessageMedia messageMedia) {
        s3c s3cVar = (s3c) this.b;
        gw1 gw1Var = (gw1) this.c;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia2 = s3cVar.H.k.media;
            if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
            }
        }
        s3cVar.H.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(s3cVar.H, null, null, null, null, null, null, null, false, false, null);
    }

    @Override // ew2
    public final void accept(Object obj) {
        oob oobVar = (oob) this.b;
        AtomicLong atomicLong = (AtomicLong) this.c;
        k73 k73Var = (k73) obj;
        nob nobVar = new nob(k73Var.b, yhf.l3(k73Var.a, k73Var.c));
        oobVar.c.add(nobVar);
        long j = k73Var.d;
        if (j != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? j : Math.max(atomicLong.get(), j));
        }
        long j2 = oobVar.l;
        if (j2 == -9223372036854775807L || j >= j2) {
            oobVar.g(nobVar);
        }
    }

    @Override // y0a
    public final Object apply(Object obj) {
        a1a a1aVar = (a1a) this.b;
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        bb0 bb0Var = a1aVar.d;
        ArrayList d = a1aVar.d(sQLiteDatabase, cc0Var, bb0Var.b);
        for (mv8 mv8Var : mv8.values()) {
            if (mv8Var != cc0Var.c) {
                int size = bb0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(a1aVar.d(sQLiteDatabase, cc0Var.b(mv8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((pb0) d.get(i)).a);
            if (i < d.size() - 1) {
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
                set.add(new z0a(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            pb0 pb0Var = (pb0) listIterator.next();
            long j2 = pb0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                za0 c = pb0Var.c.c();
                for (z0a z0aVar : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(z0aVar.a, z0aVar.b);
                }
                listIterator.set(new pb0(j2, pb0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override // d49
    public final void b(cy7 cy7Var) {
        cac cacVar = (cac) this.b;
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
        fac facVar = cacVar.a;
        facVar.e.add(Integer.valueOf(tL_forumTopic.id));
        facVar.b0();
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        rbc rbcVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 14:
                f0 f0Var = (f0) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (i >= 0 && i < g0Var.e.size()) {
                    ayb aybVar = (ayb) g0Var.e.get(i);
                    if (aybVar.a >= 100 && !aybVar.z) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = hi6.M0(2131747439, "OpenInEditor");
                        String M02 = hi6.M0(2131745060, "ShareTheme");
                        TLRPC.TL_theme tL_theme = aybVar.r;
                        CharSequence[] charSequenceArr = {M0, M02, (tL_theme == null || !tL_theme.creator) ? null : hi6.M0(2131743701, "ThemeSetUrl"), hi6.M0(2131751445, "DeleteTheme")};
                        int[] iArr = {R.drawable.msg_edit, R.drawable.msg_share, R.drawable.msg_link, R.drawable.msg_delete};
                        du5 du5Var = new du5(f0Var, aybVar, g0Var, b2);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = du5Var;
                        themeActivity.showDialog(deVar);
                        deVar.m(deVar.L0.size() - 1, cyb.v0(null, cyb.k7, false), cyb.v0(null, cyb.j7, false));
                        break;
                    }
                }
                break;
            default:
                kt1 kt1Var = (kt1) obj;
                TLRPC.TL_forumTopic tL_forumTopic = ((oac) ((sac) obj2).s.c.get(i)).a;
                if (tL_forumTopic != null && (rbcVar = kt1Var.a.g2) != null && rbcVar.l(tL_forumTopic, view, true)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                sjb sjbVar = (sjb) obj2;
                Context context = (Context) obj;
                ArrayList arrayList2 = sjbVar.M;
                to6 to6Var = sjbVar.b;
                mjb mjbVar = sjbVar.y;
                HashMap hashMap = sjbVar.d;
                ArrayList arrayList3 = sjbVar.c;
                yjb yjbVar = sjbVar.a0;
                my0 my0Var = yjbVar.c;
                if (i >= 0 && i < arrayList2.size()) {
                    ijb ijbVar = (ijb) arrayList2.get(i);
                    int i2 = ijbVar.a;
                    int i3 = 0;
                    if (i2 != 3) {
                        if (i2 != 7) {
                            if (i2 == 9) {
                                byte b2 = ijbVar.q;
                                if (b2 != 0) {
                                    byte b3 = 5;
                                    if (b2 != 1) {
                                        if (b2 != 5) {
                                            if (b2 == 6) {
                                                yjbVar.w1 = false;
                                                sjbVar.h(true);
                                                break;
                                            }
                                        } else {
                                            Context context2 = sjbVar.getContext();
                                            int i4 = yjb.T1;
                                            de deVar = new de(3, yjbVar.H0, context2);
                                            deVar.r(500L);
                                            TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                                            getgroupcallstreamrtmpurl.live_story = true;
                                            TLRPC.InputPeer inputPeer = yjbVar.i1;
                                            if (inputPeer == null) {
                                                inputPeer = new TLRPC.TL_inputPeerSelf();
                                            }
                                            getgroupcallstreamrtmpurl.peer = inputPeer;
                                            ConnectionsManager.getInstance(yjbVar.a).sendRequest(getgroupcallstreamrtmpurl, new hw8(sjbVar, deVar, getgroupcallstreamrtmpurl, (byte) 25));
                                            break;
                                        }
                                    } else {
                                        TLRPC.InputPeer inputPeer2 = yjbVar.i1;
                                        long m = inputPeer2 != null ? si3.m(inputPeer2) : dlc.h(yjbVar.a).e();
                                        int i5 = yjb.T1;
                                        s06 I = s06.I(sjbVar, yjbVar.H0, view);
                                        I.b(R.drawable.msg_addfolder, hi6.M0(2131744345, null), new g0b(sjbVar, m, b3), false);
                                        I.k();
                                        s06.e(I, lj7.s1(yjbVar.a).O1().A(m, true), yjbVar.q1, false, null, new to9(sjbVar, I, (byte) 17));
                                        I.c0();
                                        break;
                                    }
                                } else {
                                    dkb dkbVar = yjbVar.S1;
                                    if (dkbVar != null) {
                                        dkbVar.run();
                                        break;
                                    }
                                }
                            }
                        } else if (view instanceof wub) {
                            wub wubVar = (wub) view;
                            wubVar.setChecked(!wubVar.d());
                            ijbVar.k = wubVar.d();
                            byte b4 = ijbVar.c;
                            if (b4 != 0) {
                                if (b4 != 1) {
                                    if (b4 == 2) {
                                        yjbVar.r1 = wubVar.d();
                                        sjbVar.h(true);
                                        break;
                                    }
                                } else {
                                    boolean d = wubVar.d();
                                    yjbVar.t1 = d;
                                    boolean z = yjbVar.i1 instanceof TLRPC.TL_inputPeerChannel;
                                    yxb yxbVar = yjbVar.H0;
                                    if (d) {
                                        e41 G = new m41(my0Var, yxbVar).G(R.raw.msg_story_keep, 4, hi6.M0(z ? 2131744264 : 2131744228, null));
                                        G.j = 5000;
                                        G.k(true);
                                    } else {
                                        e41 G2 = new m41(my0Var, yxbVar).G(R.raw.fire_on, 4, hi6.M0(z ? 2131744265 : 2131744242, null));
                                        G2.j = 5000;
                                        G2.k(true);
                                    }
                                    sjbVar.h(true);
                                    break;
                                }
                            } else {
                                boolean d2 = wubVar.d();
                                yjbVar.s1 = d2;
                                r11 = yjbVar.D1 == 4 ? (byte) 1 : (byte) 0;
                                yxb yxbVar2 = yjbVar.H0;
                                if (!d2) {
                                    e41 G3 = new m41(my0Var, yxbVar2).G(R.raw.passcode_lock_close, 4, hi6.M0(r11 != 0 ? 2131744240 : 2131744241, null));
                                    G3.j = 5000;
                                    G3.k(true);
                                    break;
                                } else {
                                    e41 G4 = new m41(my0Var, yxbVar2).G(R.raw.ic_save_to_gallery, 4, hi6.M0(r11 != 0 ? 2131744226 : 2131744227, null));
                                    G4.j = 5000;
                                    G4.k(true);
                                    break;
                                }
                            }
                        }
                    } else if (!ijbVar.n || !yjbVar.v1) {
                        byte b5 = ijbVar.i;
                        if (b5 != 1) {
                            if (b5 != 3) {
                                if (b5 != 2) {
                                    if (b5 != 4) {
                                        if (b5 > 0) {
                                            arrayList3.clear();
                                            hashMap.clear();
                                            yjbVar.D1 = ijbVar.i;
                                            mjbVar.d.a();
                                        } else {
                                            TLRPC.Chat chat = ijbVar.h;
                                            if (chat != null) {
                                                long j = chat.id;
                                                int i6 = yjb.T1;
                                                if (yjbVar.E0(chat) > 200) {
                                                    try {
                                                        sjbVar.performHapticFeedback(3, 1);
                                                    } catch (Throwable unused) {
                                                    }
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yjbVar.H0, sjbVar.getContext());
                                                    String M0 = hi6.M0(2131749115, null);
                                                    de deVar2 = alertDialog$Builder.a;
                                                    deVar2.S = M0;
                                                    deVar2.U = hi6.M0(2131749114, null);
                                                    o40.v(null, 2131747473, alertDialog$Builder, null);
                                                } else if (hashMap.containsKey(Long.valueOf(j))) {
                                                    ArrayList arrayList4 = (ArrayList) hashMap.get(Long.valueOf(j));
                                                    if (arrayList4 != null) {
                                                        int size = arrayList4.size();
                                                        while (i3 < size) {
                                                            Object obj3 = arrayList4.get(i3);
                                                            i3++;
                                                            to6Var.k(((Long) obj3).longValue(), Boolean.FALSE);
                                                        }
                                                    }
                                                    hashMap.remove(Long.valueOf(j));
                                                    sjbVar.j(true);
                                                } else {
                                                    TLRPC.Chat M02 = lj7.s1(yjbVar.a).M0(Long.valueOf(j));
                                                    TLRPC.ChatFull N0 = lj7.s1(yjbVar.a).N0(j);
                                                    if (N0 == null || (chatParticipants = N0.participants) == null || (arrayList = chatParticipants.participants) == null || arrayList.isEmpty() || N0.participants.participants.size() < N0.participants_count - 1) {
                                                        de deVar3 = sjbVar.H;
                                                        if (deVar3 != null) {
                                                            deVar3.dismiss();
                                                            sjbVar.H = null;
                                                        }
                                                        sjbVar.I = j;
                                                        de deVar4 = new de(3, yjbVar.H0, sjbVar.getContext());
                                                        sjbVar.H = deVar4;
                                                        deVar4.r(50L);
                                                        zl7 a0 = zl7.a0(yjbVar.a);
                                                        a0.a.b(new ba9(sjbVar, M02, a0, j));
                                                    } else {
                                                        sjbVar.e(j, N0.participants);
                                                    }
                                                    if (!TextUtils.isEmpty(sjbVar.J)) {
                                                        mjbVar.setText("");
                                                        sjbVar.J = null;
                                                        sjbVar.h(false);
                                                    }
                                                }
                                            } else {
                                                TLRPC.User user = ijbVar.g;
                                                if (user != null) {
                                                    if (sjbVar.a == 0) {
                                                        yjbVar.D1 = 0;
                                                    }
                                                    long j2 = user.id;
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
                                                        to6Var.k(j2, Boolean.FALSE);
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
                                                        if (!TextUtils.isEmpty(sjbVar.J)) {
                                                            mjbVar.setText("");
                                                            sjbVar.J = null;
                                                            sjbVar.h(false);
                                                        }
                                                        to6Var.k(j2, Boolean.TRUE);
                                                    }
                                                    arrayList3.clear();
                                                    arrayList3.addAll(hashSet);
                                                    sjbVar.j(true);
                                                }
                                            }
                                        }
                                        sjbVar.g(true);
                                        sjbVar.f(true);
                                        mjbVar.M = true;
                                        break;
                                    } else {
                                        if (yjbVar.D1 == 4) {
                                            yjbVar.C1 = 4;
                                            yjbVar.h1.E(1);
                                        }
                                        yjbVar.D1 = 4;
                                        sjbVar.g(true);
                                        break;
                                    }
                                } else {
                                    if (yjbVar.D1 == 2) {
                                        yjbVar.C1 = 2;
                                        yjbVar.h1.E(1);
                                    }
                                    yjbVar.D1 = 2;
                                    sjbVar.g(true);
                                    break;
                                }
                            } else {
                                if (yjbVar.D1 == 3 || (yjbVar.n1.isEmpty() && yjbVar.o1.isEmpty())) {
                                    yjbVar.C1 = 3;
                                    yjbVar.h1.E(1);
                                }
                                yjbVar.D1 = 3;
                                sjbVar.g(true);
                                break;
                            }
                        } else {
                            if (yjbVar.D1 == 1 || yjbVar.C0().isEmpty()) {
                                yjbVar.C1 = 1;
                                yjbVar.h1.E(1);
                            }
                            yjbVar.D1 = 1;
                            sjbVar.g(true);
                            break;
                        }
                    } else {
                        new ejb(context, yjbVar.a, yjbVar.A1, yjbVar.i1, new kjb(sjbVar, r11), yjbVar.H0).show();
                        break;
                    }
                }
                break;
            case 12:
                ((ThemeActivity) obj2).A0((Context) obj, view, i, f);
                break;
            default:
                vmc vmcVar = (vmc) obj;
                gic G5 = ((wjc) obj2).h3.G(i);
                if (G5 != null) {
                    vmcVar.j(G5, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
                    break;
                }
                break;
        }
    }

    @Override // my6
    public final void i(String str, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        Runnable runnable = (Runnable) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (!((ly6) arrayList.get(i)).a.startsWith("animated_")) {
                    String c = qy3.c(((ly6) arrayList.get(i)).a);
                    if (qy3.g(c) != null) {
                        linkedHashSet.add(c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pra praVar = ((qsa) this.b).e2;
        float floatValue = ((Float) number).floatValue();
        float floatValue2 = ((Float) serializable).floatValue();
        float floatValue3 = ((Float) serializable2).floatValue();
        ProfileActivity profileActivity = (ProfileActivity) ((zz8) praVar).b;
        RectF rectF = ProfileActivity.s7;
        profileActivity.X1((Canvas) obj, (tpa) this.c, (RectF) obj2, floatValue, floatValue2, floatValue3);
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // tqb
    public final Object m() {
        byte b = this.a;
        Object obj = this.c;
        kb0 kb0Var = (kb0) this.b;
        switch (b) {
            case 23:
                Iterable iterable = (Iterable) obj;
                a1a a1aVar = (a1a) kb0Var.c;
                a1aVar.getClass();
                if (iterable.iterator().hasNext()) {
                    a1aVar.a().compileStatement("DELETE FROM events WHERE _id in ".concat(a1a.g(iterable))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((a1a) kb0Var.i).e(((Integer) r2.getValue()).intValue(), vk6.h, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ql7
    public final void n(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                qsa qsaVar = (qsa) obj2;
                e eVar = qsaVar.y1;
                eVar.finishFragment();
                eVar.getNotificationCenter().n((nv7) eVar, 4);
                eVar.getNotificationCenter().k(4, new Object[0]);
                eVar.getNotificationCenter().k(rv7.L2, Long.valueOf(qsaVar.m1), (TLRPC.User) obj, null, Boolean.valueOf(z));
                eVar.getMessagesController().c5(false);
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                z9c z9cVar = ((l9c) obj2).b;
                z9cVar.getNotificationCenter().n(z9cVar, 4);
                z9cVar.getNotificationCenter().k(4, new Object[0]);
                z9cVar.finishFragment();
                z9cVar.getNotificationCenter().k(rv7.L2, Long.valueOf(-chat.id), null, chat, Boolean.valueOf(z));
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        boolean z;
        fr5 fr5Var;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                vl3 vl3Var = (vl3) obj2;
                vl3Var.getClass();
                deVar.dismiss();
                vl3Var.M0.getDownloadController().j((ArrayList) obj);
                vl3Var.R(false);
                break;
            case 4:
                aba abaVar = (aba) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    abaVar.dismiss();
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    ed8 ed8Var = new ed8((Object) abaVar, (Object) user, (Object) twoStepVerificationActivity, (byte) 11);
                    twoStepVerificationActivity.Z = (byte) 0;
                    twoStepVerificationActivity.b0 = ed8Var;
                    S.presentFragment(twoStepVerificationActivity);
                    break;
                }
                break;
            case 8:
                ((Runnable) obj2).run();
                TLRPC.TL_stickers_deleteStickerSet tL_stickers_deleteStickerSet = new TLRPC.TL_stickers_deleteStickerSet();
                tL_stickers_deleteStickerSet.stickerset = py6.b0((TLRPC.StickerSet) obj);
                ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_stickers_deleteStickerSet, new eh2((byte) 9));
                break;
            case 11:
                ((ThemeActivity) obj2).z0((gsb) obj);
                break;
            case 15:
                f0 f0Var = (f0) obj2;
                byb bybVar = (byb) obj;
                f0Var.getClass();
                lj7.s1(bybVar.F).J4(bybVar, null, bybVar == cyb.J, true);
                HashMap hashMap = cyb.H;
                if (bybVar.b == null) {
                    z = false;
                } else {
                    if (cyb.I == bybVar) {
                        cyb.q(cyb.L, true, false);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (bybVar == cyb.J) {
                        cyb.J = (byb) hashMap.get("Dark Blue");
                    }
                    bybVar.s();
                    cyb.G.remove(bybVar);
                    hashMap.remove(bybVar.a);
                    xxb xxbVar = bybVar.j0;
                    if (xxbVar != null) {
                        xxbVar.a();
                    }
                    cyb.F.remove(bybVar);
                    new File(bybVar.b).delete();
                    cyb.w1(true, false);
                }
                if (z) {
                    fr5Var = ((e) f0Var.e).parentLayout;
                    ((ActionBarLayout) fr5Var).V(true, true);
                }
                rv7.e().k(rv7.t4, new Object[0]);
                break;
            case 20:
                ((thc) obj2).t0((byte[]) obj);
                break;
            case 25:
                wuc wucVar = (wuc) obj2;
                ((boolean[]) obj)[0] = true;
                wucVar.p0 = 17;
                Intent intent = new Intent(wucVar.b, (Class<?>) VoIPService.class);
                intent.putExtra("user_id", wucVar.d.id);
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", false);
                intent.putExtra("video_call", false);
                intent.putExtra("can_video_call", false);
                intent.putExtra("account", wucVar.a);
                try {
                    wucVar.b.startService(intent);
                    break;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
            case 26:
                Activity activity = (Activity) obj2;
                Intent intent2 = new Intent(activity, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent2);
                break;
            case 27:
                deVar.dismiss();
                r3d r3dVar = new r3d();
                r3dVar.r = !((Boolean) obj).booleanValue();
                ((x3d) obj2).presentFragment(r3dVar);
                break;
            case 28:
                ((xxc) obj2).run();
                ((vy0) obj).dismiss();
                break;
            default:
                c cVar = (c) obj;
                u11 h = deVar.h(i, true, true);
                h.d();
                u3d u3dVar = new u3d((x3d) obj2, h, b2);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new pb1((Object) cVar, (Object) new l85(cVar, u3dVar, b3), true, false, (byte) 3));
                break;
        }
    }

    @Override // org.telegram.tgnet.QuickAckDelegate
    public final void run() {
        qga qgaVar = (qga) this.b;
        TLRPC.Message message = (TLRPC.Message) this.c;
        bm.f3(new uea(qgaVar, message, message.id, (byte) 1));
    }

    @Override // sf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    @Override // uf9
    public final void e() {
    }

    @Override // d49
    public final void f() {
    }

    @Override // uf9
    public final void h(float f) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }

    @Override // uf9
    public final boolean g(float f, float f2, int i, View view) {
        wjc wjcVar = (wjc) this.b;
        wmc wmcVar = (wmc) this.c;
        gic G = wjcVar.h3.G(i);
        if (G == null) {
            return false;
        }
        return wmcVar.i(G, view, Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2)).booleanValue();
    }
}
