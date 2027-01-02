// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x95(k76 k76Var, TLObject tLObject, HashSet hashSet, bvb bvbVar) {
        this.a = (byte) 12;
        this.b = k76Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = bvbVar;
    }

    private final void a() {
        ut6 ut6Var = (ut6) this.b;
        bvb bvbVar = (bvb) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = ut6Var.K1;
        if (bvbVar == null && (tLObject instanceof kod)) {
            kod kodVar = (kod) tLObject;
            arrayList.clear();
            arrayList.addAll(kodVar.reactions);
            ut6.X1(sharedPreferences, kodVar.hash, kodVar.reactions);
            ut6Var.getNotificationCenter().k(jq7.n3, 0L);
        }
        ut6Var.N1 = false;
    }

    private final void b() {
        ((ut6) this.b).e1(5, true, false, false, new rq6(this.c, this.d, this.e, (byte) 1));
    }

    private final void c() {
        ut6 ut6Var = (ut6) this.b;
        String[] strArr = (String[]) this.c;
        rt6 rt6Var = (rt6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (ut6Var.F1.get(str) != null) {
                return;
            }
        }
        rt6Var.c(null, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:338:0x0964, code lost:
    
        if (hif.z(r11) != false) goto L284;
     */
    /* JADX WARN: Type inference failed for: r5v24, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        xj6 xj6Var;
        ArrayList arrayList;
        boolean z;
        xj6 xj6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 3;
        byte b3 = 8;
        byte b4 = 10;
        byte b5 = 9;
        byte b6 = 2;
        boolean z2 = true;
        z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        switch (this.a) {
            case 0:
                vb5 vb5Var = (vb5) this.b;
                HashSet hashSet = (HashSet) this.c;
                jc2 jc2Var = (jc2) this.d;
                String str = (String) this.e;
                vb5Var.getClass();
                une uneVar = new une();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (jc2Var != null) {
                        jc2Var.u(longValue);
                    }
                    arrayList2.add(rd7.w1(vb5Var.a).b2(l));
                    ArrayList<g6c> arrayList5 = uneVar.id;
                    rd7 w1 = rd7.w1(vb5Var.a);
                    arrayList5.add(w1.u1(w1.b2(l)));
                }
                xy4 xy4Var = new xy4((Object) vb5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (yhf.h(vb5Var.a).p()) {
                    xy4Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(uneVar, new y95(arrayList2, arrayList3, xy4Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                xy4 xy4Var2 = (xy4) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof mrc) {
                            arrayList7.add(Long.valueOf(((w8d) arrayList6.get(i4)).id));
                        }
                    }
                }
                xy4Var2.run();
                break;
            case 2:
                gb5 gb5Var = (gb5) this.b;
                bvb bvbVar = (bvb) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                vb5 vb5Var2 = gb5Var.f;
                l5 l5Var = vb5Var2.m1;
                ja5 ja5Var = vb5Var2.k1;
                vo5 vo5Var = gb5Var.d;
                if (vo5Var != null) {
                    ja5Var.O0 = vo5Var;
                    ja5Var.u1 = null;
                    ja5Var.v1 = null;
                    gb5Var.d = null;
                }
                if (bvbVar == null) {
                    rd7 w12 = rd7.w1(l5Var.a);
                    int i5 = l5Var.a;
                    int i6 = l5Var.a;
                    w8d b22 = w12.b2(Long.valueOf(yhf.h(i5).e()));
                    if (b22 == null) {
                        b22 = yhf.h(i6).f();
                        if (b22 != null) {
                            rd7.w1(i6).n4(b22, false, false);
                        }
                    } else {
                        yhf.h(i6).v(b22);
                    }
                    psd psdVar = (psd) tLObject2;
                    ArrayList<qnc> arrayList8 = psdVar.photo.sizes;
                    qnc y = sc4.y(arrayList8, jq7.f2, false, null, false);
                    qnc y2 = sc4.y(arrayList8, 800, false, null, false);
                    hbd hbdVar = psdVar.photo.video_sizes.isEmpty() ? null : psdVar.photo.video_sizes.get(0);
                    v9d v9dVar = new v9d();
                    b22.photo = v9dVar;
                    v9dVar.photo_id = psdVar.photo.id;
                    if (y != null) {
                        v9dVar.photo_small = y.location;
                    }
                    if (y2 != null) {
                        v9dVar.photo_big = y2.location;
                    }
                    if (y != null && gb5Var.c != null) {
                        sc4.I(vb5Var2.a);
                        File M = sc4.M(y, null, true, true);
                        sc4.I(vb5Var2.a);
                        sc4.M(gb5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(gb5Var.c.volume_id);
                        sb.append("_");
                        String k = dja.k(sb, gb5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        uo5.z().P(k, dja.k(sb2, y.location.local_id, "@50_50"), vo5.l(vb5Var2.a, 1, b22));
                    }
                    if (y2 != null && gb5Var.b != null) {
                        sc4.I(vb5Var2.a);
                        File M2 = sc4.M(y2, null, z2, z2);
                        sc4.I(vb5Var2.a);
                        sc4.M(gb5Var.b, null, z2, z2).renameTo(M2);
                    }
                    if (hbdVar != null && str2 != null) {
                        sc4.I(vb5Var2.a);
                        new File(str2).renameTo(sc4.M(hbdVar, "mp4", z2, z2));
                    }
                    rd7.w1(i6).W0(b22.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(b22);
                    hg7.c0(i6).s1(arrayList9, null, false, true);
                    w8d b23 = rd7.w1(i6).b2(Long.valueOf(gb5Var.e));
                    vo5 l2 = vo5.l(i6, 0, b23);
                    vo5 l3 = vo5.l(i6, 1, b23);
                    if (vo5.e(gb5Var.b) == null) {
                        l3 = vo5.e(gb5Var.c);
                    }
                    ja5Var.setCreateThumbFromParent(false);
                    ja5Var.H(null, l2, l3, true);
                    gb5Var.c = null;
                    gb5Var.b = null;
                    pm.a4(vb5Var2.I1);
                    gb5Var.a(1.0f);
                }
                jq7 f = jq7.f(l5Var.a);
                int i7 = rd7.A5;
                f.k(2, Integer.valueOf(rd7.A5));
                jq7.f(l5Var.a).k(49, new Object[0]);
                yhf.h(l5Var.a).u(true);
                break;
            case 3:
                ((ue5) this.b).j0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                ff5 ff5Var = (ff5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                ff5Var.d = arrayList10;
                ff5Var.e = arrayList11;
                ff5Var.f();
                gf5 gf5Var = ff5Var.r;
                gf5Var.b.d.setVisibility(8);
                gf5Var.b.e.setText(md6.a0(null, null, 2131752040, str3));
                gf5Var.b.e(false, true);
                break;
            case 5:
                kf5 kf5Var = (kf5) this.b;
                bvb bvbVar2 = (bvb) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                b3e b3eVar = (b3e) this.e;
                r0b r0bVar = kf5Var.s1;
                xj6 xj6Var3 = kf5Var.T1;
                xj6 xj6Var4 = kf5Var.U1;
                ArrayList arrayList12 = kf5Var.Q1;
                if (bvbVar2 == null) {
                    mhd mhdVar = (mhd) tLObject3;
                    rd7.w1(kf5Var.a).o4(mhdVar.users, false);
                    rd7.w1(kf5Var.a).h4(mhdVar.chats, false);
                    long e = yhf.h(kf5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < mhdVar.participants.size()) {
                            if (n57.G1(mhdVar.participants.get(i8).peer) == e) {
                                mhdVar.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    kf5Var.N1--;
                    if (b3eVar.filter instanceof glb) {
                        arrayList = kf5Var.R1;
                        xj6Var = xj6Var4;
                    } else {
                        xj6Var = xj6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(mhdVar.participants);
                    int size = mhdVar.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = mhdVar.participants.get(i9);
                        xj6Var.k(n57.G1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long G1 = n57.G1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z8 = xj6Var4.f(G1) != null || ((xj6Var2 = kf5Var.X1) != null && xj6Var2.h(G1) >= 0);
                        w8d b24 = rd7.w1(kf5Var.a).b2(Long.valueOf(G1));
                        if (b24 == null || !b24.bot) {
                            z = z8;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            xj6Var3.l(G1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (kf5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new te2(kf5Var, ConnectionsManager.getInstance(kf5Var.a).getCurrentTime(), z2 ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
                if (kf5Var.N1 <= 0) {
                    kf5Var.V1 = false;
                    kf5Var.W1 = true;
                    if (kf5Var.j2 == 1) {
                        b = 1;
                    } else {
                        z79 z79Var = kf5Var.o1;
                        b = z79Var != null ? z79Var.b() - 1 : 0;
                    }
                    kf5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        kf5Var.a2 = true;
                        kf5Var.I0();
                    }
                }
                kf5Var.K0();
                z79 z79Var2 = kf5Var.o1;
                if (z79Var2 != null) {
                    z79Var2.f();
                    if (r0bVar != null && kf5Var.o1.b() == 0 && kf5Var.W1) {
                        r0bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((uo5) this.b).P((String) this.e, (String) this.c, (vo5) this.d);
                break;
            case 7:
                ux5 ux5Var = (ux5) this.b;
                bvb bvbVar3 = (bvb) this.c;
                k8d k8dVar = (k8d) this.d;
                zce zceVar = (zce) this.e;
                e eVar = ux5Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (bvbVar3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(bvbVar3.text);
                        sk.c0(ux5Var.a, bvbVar3, eVar, zceVar, new Object[0]);
                        break;
                    } else if (k8dVar != null && !k8dVar.chats.isEmpty()) {
                        jlb jlbVar = k8dVar.chats.get(0);
                        jlbVar.left = false;
                        jlbVar.kicked = false;
                        rd7.w1(ux5Var.a).o4(k8dVar.users, false);
                        rd7.w1(ux5Var.a).h4(k8dVar.chats, false);
                        long j = jlbVar.id;
                        boolean z9 = !lc2.V(jlbVar);
                        Bundle i11 = s98.i(j, "chat_id");
                        rd7 w13 = rd7.w1(ux5Var.a);
                        e eVar2 = ux5Var.m1;
                        if (w13.C(i11, eVar2, null, null)) {
                            eVar2.presentFragment(new tx5(ux5Var, i11, z9, j), eVar2 instanceof ku1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                y06 y06Var = (y06) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                bvb bvbVar4 = (bvb) this.e;
                String str4 = LaunchActivity.I1;
                try {
                    y06Var.run();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                if (tLObject4 instanceof f8c) {
                    f8c f8cVar = (f8c) tLObject4;
                    Pattern pattern = sk.a;
                    f8cVar.lang_code = f8cVar.lang_code.replace('-', '_').toLowerCase();
                    f8cVar.plural_code = f8cVar.plural_code.replace('-', '_').toLowerCase();
                    String str5 = f8cVar.base_lang_code;
                    if (str5 != null) {
                        f8cVar.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (md6.D0().B.c.equals(f8cVar.lang_code)) {
                        alertDialog$Builder.a.V = md6.M0(2131748696, null);
                        a0 = md6.a0("LanguageSame", null, 2131748687, f8cVar.name);
                        alertDialog$Builder.g(md6.M0(2131747363, null), null);
                        alertDialog$Builder.h(md6.M0(2131745512, null), new jf(launchActivity, b6));
                    } else if (f8cVar.strings_count == 0) {
                        alertDialog$Builder.a.V = md6.M0(2131748682, null);
                        a0 = md6.a0("LanguageUnknownCustomAlert", null, 2131748683, f8cVar.name);
                        alertDialog$Builder.g(md6.M0(2131747363, null), null);
                    } else {
                        alertDialog$Builder.a.V = md6.M0(2131748684, null);
                        boolean z10 = f8cVar.official;
                        String str6 = f8cVar.name;
                        int i12 = f8cVar.translated_count;
                        int i13 = f8cVar.strings_count;
                        a0 = z10 ? md6.a0("LanguageAlert", null, 2131748695, str6, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f))) : md6.a0("LanguageCustomAlert", null, 2131748692, str6, Integer.valueOf((int) Math.ceil((i12 / i13) * 100.0f)));
                        alertDialog$Builder.j(md6.M0(2131752495, null), new n(f8cVar, launchActivity, b5));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i14 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i14);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i14);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new lj(f8cVar.translations_url, (Object) alertDialog$Builder, (byte) (z3 ? 1 : 0)), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    fwe.G(textView, eve.e5, null);
                    fwe.C(textView, eve.f5, null);
                    textView.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                    textView.setMovementMethod(new lm((byte) 0));
                    fwe.X(textView, eve.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (bvbVar4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(bvbVar4.text)) {
                        launchActivity.G0(sk.K(launchActivity, null, md6.M0(2131748681, null)));
                        break;
                    } else {
                        launchActivity.G0(sk.K(launchActivity, null, md6.M0(2131751028, null) + "\n" + bvbVar4.text));
                        break;
                    }
                }
                break;
            case 9:
                bf bfVar = (bf) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                bvb bvbVar5 = (bvb) this.e;
                String str7 = LaunchActivity.I1;
                try {
                    bfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof qfb)) {
                    pm.h3(new y06(x8Var, bvbVar5, b2));
                    break;
                }
                break;
            case 10:
                s66 s66Var = (s66) this.b;
                cvb cvbVar = (cvb) this.c;
                bvb bvbVar6 = (bvb) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                s66Var.H = false;
                s66Var.P = cvbVar.link;
                if (bvbVar6 == null) {
                    vld vldVar = (vld) tLObject6;
                    ArrayList<w8d> arrayList13 = cvbVar.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        cvbVar.importers = arrayList13;
                    }
                    arrayList13.clear();
                    for (int i15 = 0; i15 < vldVar.users.size(); i15++) {
                        cvbVar.importers.addAll(vldVar.users);
                    }
                    s66Var.e(cvbVar.usage, cvbVar.importers, true);
                    break;
                }
                break;
            case 11:
                m76 m76Var = (m76) this.b;
                e eVar3 = (e) this.c;
                w8d[] w8dVarArr = (w8d[]) this.d;
                brh.e(eVar3.getContext(), m76Var.b, w8dVarArr[0], (hrc) this.e, true, new m55(m76Var, w8dVarArr, b5), eVar3.getResourceProvider(), m76.d());
                break;
            case 12:
                ((k76) this.b).H0((TLObject) this.d, (HashSet) this.c, (bvb) this.e);
                break;
            case 13:
                xc6.k((String) this.e, (ConcurrentHashMap) this.b, (ConcurrentHashMap) this.c, (boolean[]) this.d);
                break;
            case 14:
                df6 df6Var = (df6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                df6Var.getMessagesController().o4(arrayList14, true);
                df6Var.getMessagesController().h4(arrayList15, true);
                Utilities.d.b(new ze6(df6Var, arrayList16, z4 ? 1 : 0));
                break;
            case 15:
                wx7 wx7Var = (wx7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                l00 l00Var = (l00) this.e;
                wx7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new y06(editText, l00Var, (byte) 27));
                    break;
                }
                break;
            case 16:
                eh6 eh6Var = (eh6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                v0e v0eVar = (v0e) this.d;
                byte[] k1 = str8 != null ? pm.k1(str8) : null;
                dh6 dh6Var = new dh6(eh6Var, str8, str9, z5 ? 1 : 0);
                rlc rlcVar = eh6Var.s.new_algo;
                if (rlcVar instanceof slc) {
                    if (str8 != null) {
                        v0eVar.new_settings.new_password_hash = x8i.b(k1, (slc) rlcVar);
                        if (v0eVar.new_settings.new_password_hash == null) {
                            bvb bvbVar7 = new bvb();
                            bvbVar7.text = "ALGO_INVALID";
                            dh6Var.run(null, bvbVar7);
                        }
                    }
                    i2 = ((e) eh6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(v0eVar, dh6Var, 10);
                    break;
                } else {
                    bvb bvbVar8 = new bvb();
                    bvbVar8.text = "PASSWORD_HASH_INVALID";
                    dh6Var.run(null, bvbVar8);
                    break;
                }
            case 17:
                th6 th6Var = (th6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                bvb bvbVar9 = (bvb) this.d;
                pj6 pj6Var = th6Var.H;
                pj6Var.O1(false, true);
                th6Var.n = false;
                if (dja.b(xfb.b, tLObject7)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", th6Var.h);
                    pj6Var.a2(9, true, bundle, false);
                    break;
                } else if (bvbVar9 != null && !bvbVar9.text.startsWith("CODE_INVALID")) {
                    if (bvbVar9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(bvbVar9.text).intValue();
                        pj6Var.P1(md6.M0(2131745599, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        pj6Var.P1(md6.M0(2131745599, null), bvbVar9.text);
                        break;
                    }
                } else {
                    th6Var.n(true);
                    break;
                }
                break;
            case 18:
                ui6 ui6Var = (ui6) this.b;
                bvb bvbVar10 = (bvb) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                pj6 pj6Var2 = ui6Var.y0;
                ui6Var.j0 = false;
                if (bvbVar10 == null) {
                    ui6Var.u0 = bundle2;
                    if (tLObject8 instanceof dhd) {
                        dhd dhdVar = (dhd) tLObject8;
                        ui6Var.v0 = dhdVar;
                        rgd rgdVar = dhdVar.type;
                        if (rgdVar instanceof bhd) {
                            ui6Var.m0 = 17;
                        } else if (rgdVar instanceof chd) {
                            ui6Var.m0 = 16;
                        }
                        pj6Var2.F1(bundle2, dhdVar, true);
                    } else if (tLObject8 instanceof ehd) {
                        ehd ehdVar = (ehd) tLObject8;
                        bundle2.putString("product", ehdVar.store_product);
                        bundle2.putString("phoneHash", ehdVar.phone_code_hash);
                        bundle2.putString("support_email_address", ehdVar.support_email_address);
                        bundle2.putString("support_email_subject", ehdVar.support_email_subject);
                        bundle2.putString("currency", ehdVar.currency);
                        bundle2.putInt("premium_days", ehdVar.premium_days);
                        bundle2.putLong("amount", ehdVar.amount);
                        pj6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = bvbVar10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131748821, null));
                        } else if (bvbVar10.text.contains("PHONE_CODE_EMPTY") || bvbVar10.text.contains("PHONE_CODE_INVALID")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131748825, null));
                        } else if (bvbVar10.text.contains("PHONE_CODE_EXPIRED")) {
                            ui6Var.c(true);
                            pj6Var2.a2(0, true, null, true);
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                        } else if (bvbVar10.text.startsWith("FLOOD_WAIT")) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131750605, null));
                        } else if (bvbVar10.code != -1000) {
                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751028, null) + "\n" + bvbVar10.text);
                        }
                    }
                }
                ui6Var.y(false);
                break;
            case 19:
                ((zi6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 20:
                zi6 zi6Var = (zi6) this.b;
                wq8 wq8Var = (wq8) this.c;
                ik3 ik3Var = (ik3) this.d;
                s5c s5cVar = (s5c) this.e;
                pj6 pj6Var3 = zi6Var.w;
                pj6Var3.e = true;
                vj0.h().c(wq8Var.c, new lx(ik3Var, b4));
                vj0.h().h = new yi6(ik3Var, z7 ? 1 : 0);
                vj0 h = vj0.h();
                Activity parentActivity = pj6Var3.getParentActivity();
                i3 = ((e) pj6Var3).currentAccount;
                l5 a = l5.a(i3);
                yg2 yg2Var = new yg2(b3, z6 ? 1 : 0);
                yg2Var.f0(wq8Var);
                h.k(parentActivity, a, s5cVar, Collections.singletonList(yg2Var.e()));
                break;
            case 21:
                oj6 oj6Var = (oj6) this.b;
                bvb bvbVar11 = (bvb) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                oj6Var.Q = false;
                pj6 pj6Var4 = oj6Var.n0;
                pj6Var4.b2(false, true);
                if (bvbVar11 == null) {
                    oed oedVar = (oed) tLObject9;
                    if (TwoStepVerificationActivity.h0(oedVar, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                        oedVar.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        pj6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        sk.u0(pj6Var4.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    pj6Var4.P1(md6.M0(2131745599, null), bvbVar11.text);
                    break;
                }
            case 22:
                do6 do6Var = (do6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                pm.r(do6Var.U);
                for (int i16 = 0; i16 < arrayList17.size(); i16++) {
                    ((i0d) arrayList17.get(i16)).pinned = zArr2[i16];
                }
                do6Var.getMessagesController().S1().q0(do6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    pm.h3(new x95(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 24));
                    break;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                n57 n57Var = (n57) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                n57 n57Var2 = (n57) mediaController.g0.remove(str13);
                if (n57Var2 != null) {
                    int i17 = n57Var2.K1;
                    if (bArr != null && n57Var2.I0() != null) {
                        int i18 = 0;
                        while (true) {
                            if (i18 < n57Var2.I0().attributes.size()) {
                                esb esbVar = n57Var2.I0().attributes.get(i18);
                                if (esbVar instanceof gsb) {
                                    esbVar.waveform = bArr;
                                    esbVar.flags |= 4;
                                } else {
                                    i18++;
                                }
                            }
                        }
                        wnd wndVar = new wnd();
                        wndVar.messages.add(n57Var2.k);
                        hg7.c0(i17).n1(-1, 0, n57Var.r1 ? 1 : 0, n57.E0(n57Var2.k), 0L, wndVar, false);
                        jq7.f(i17).k(52, Long.valueOf(n57.E0(n57Var2.k)), tm6.u(n57Var2));
                        break;
                    }
                }
                break;
            case 25:
                boolean[] zArr3 = (boolean[]) this.b;
                bf bfVar2 = (bf) this.c;
                Uri uri = (Uri) this.d;
                sl1 sl1Var = (sl1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (bfVar2.isShowing()) {
                        bfVar2.dismiss();
                    }
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
                if (uri != null) {
                    sl1Var.a(uri);
                    break;
                }
                break;
            case 26:
                a();
                break;
            case 27:
                b();
                break;
            case 28:
                c();
                break;
            default:
                String str14 = (String) this.e;
                ArrayList arrayList18 = (ArrayList) this.b;
                ArrayList arrayList19 = (ArrayList) this.c;
                pz9 pz9Var = (pz9) this.d;
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                String lowerCase = str14.toLowerCase();
                for (int i19 = 0; i19 < arrayList18.size(); i19++) {
                    if (((jpd) arrayList18.get(i19)).keywords != null) {
                        ArrayList<szc> arrayList22 = ((jpd) arrayList18.get(i19)).keywords;
                        for (int i20 = 0; i20 < arrayList22.size(); i20++) {
                            for (int i21 = 0; i21 < arrayList22.get(i20).keyword.size(); i21++) {
                                String str15 = arrayList22.get(i20).keyword.get(i21);
                                if (lowerCase.equals(str15)) {
                                    arrayList20.add(Long.valueOf(arrayList22.get(i20).document_id));
                                } else if (lowerCase.contains(str15) || str15.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList22.get(i20).document_id));
                                }
                            }
                        }
                    }
                }
                for (int i22 = 0; i22 < arrayList19.size(); i22++) {
                    if ((arrayList19.get(i22) instanceof xzc) && ((xzc) arrayList19.get(i22)).keywords != null) {
                        ArrayList<szc> arrayList23 = ((xzc) arrayList19.get(i22)).keywords;
                        for (int i23 = 0; i23 < arrayList23.size(); i23++) {
                            for (int i24 = 0; i24 < arrayList23.get(i23).keyword.size(); i24++) {
                                String str16 = arrayList23.get(i23).keyword.get(i24);
                                if (lowerCase.equals(str16)) {
                                    arrayList20.add(Long.valueOf(arrayList23.get(i23).document_id));
                                } else if (lowerCase.contains(str16) || str16.contains(lowerCase)) {
                                    arrayList21.add(Long.valueOf(arrayList23.get(i23).document_id));
                                }
                            }
                        }
                    }
                }
                arrayList20.addAll(arrayList21);
                pz9Var.a(arrayList20);
                break;
        }
    }

    public /* synthetic */ x95(th6 th6Var, TLObject tLObject, String str, bvb bvbVar) {
        this.a = (byte) 17;
        this.b = th6Var;
        this.c = tLObject;
        this.e = str;
        this.d = bvbVar;
    }

    public /* synthetic */ x95(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ x95(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ x95(String str, Serializable serializable, Serializable serializable2, Object obj, byte b) {
        this.a = b;
        this.e = str;
        this.b = serializable;
        this.c = serializable2;
        this.d = obj;
    }
}
