// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xna(c3b c3bVar, Runnable runnable, d21 d21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 15;
        this.b = runnable;
        this.c = d21Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        ycb ycbVar = (ycb) this.b;
        r2e r2eVar = (r2e) this.c;
        ccd ccdVar = (ccd) this.d;
        String str = r2eVar.q;
        zcb zcbVar = ycbVar.a;
        String str2 = zcbVar.V;
        ck9 ck9Var = zcbVar.e;
        if (str.equals(str2)) {
            ycbVar.a();
            ((g1f) ck9Var.c).h.getProgressDrawable().e = false;
            zcbVar.R = 0;
            ck9Var.p(true);
            zcbVar.I.addAll(ccdVar.sets);
            zcbVar.f();
        }
    }

    private final void b() {
        deb debVar = (deb) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        int i = debVar.a;
        debVar.R = true;
        boolean d = emb.d(hqb.b, tLObject);
        int i2 = yv7.e3;
        if (d) {
            debVar.S = null;
            yv7.f(i).k(i2, new Object[0]);
        } else if (!(tLObject instanceof rhd)) {
            debVar.m(tL_error);
        } else {
            debVar.S = new iz(1, ((rhd) tLObject).count_remains, -1L);
            yv7.f(i).k(i2, new Object[0]);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(3:241|242|(11:244|108|109|110|111|112|(4:114|115|(2:187|(2:199|(2:203|204))(3:193|194|195))(3:131|132|133)|(4:135|(1:137)(2:179|(1:181))|138|(5:140|(1:142)(1:176)|143|144|(1:175)(4:(2:147|(1:152))(1:174)|(1:166)(1:158)|159|(3:161|162|163)(1:164)))(2:177|178))(1:182))|219|220|213|(0)(0)))|108|109|110|111|112|(0)|219|220|213|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:101|(3:102|103|104)|105|(3:241|242|(11:244|108|109|110|111|112|(4:114|115|(2:187|(2:199|(2:203|204))(3:193|194|195))(3:131|132|133)|(4:135|(1:137)(2:179|(1:181))|138|(5:140|(1:142)(1:176)|143|144|(1:175)(4:(2:147|(1:152))(1:174)|(1:166)(1:158)|159|(3:161|162|163)(1:164)))(2:177|178))(1:182))|219|220|213|(0)(0)))|107|108|109|110|111|112|(0)|219|220|213|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x033a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x033b, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0340, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0341, code lost:
    
        r6 = r23 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0344, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0345, code lost:
    
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        roa roaVar;
        long G1;
        ArrayList arrayList;
        e eVar;
        boolean z;
        String str;
        TLRPC.Message message;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        Throwable th;
        InputStream inputStream;
        boolean z5;
        InputStream inputStream2;
        File file;
        int i;
        byte[] bArr;
        boolean z6;
        xa7 xa7Var;
        int j1;
        int i2 = 12;
        byte b = 23;
        InputStream inputStream3 = null;
        boolean z7 = true;
        int i3 = 6;
        switch (this.a) {
            case 0:
                uqa uqaVar = (uqa) this.b;
                String str2 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new fpa(uqaVar.getContext(), str2, str2, uqaVar.u1, eVar2));
                return;
            case 1:
                uqa uqaVar2 = (uqa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                g16 g16Var = (g16) this.d;
                qk.P(uqaVar2.getContext(), null, uqaVar2.u1, new goa(uqaVar2, storyItem));
                g16Var.v();
                return;
            case 2:
                lpa lpaVar = (lpa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                uqa uqaVar3 = lpaVar.r;
                lpaVar.n = 0;
                int b2 = lpaVar.b();
                if (tL_error == null) {
                    uad uadVar = (uad) tLObject;
                    uqaVar3.k1.getMessagesController().j4(uadVar.chats, false);
                    lpaVar.h = uadVar.chats.isEmpty() || uadVar.chats.size() != 100;
                    lpaVar.d.addAll(uadVar.chats);
                } else {
                    lpaVar.h = true;
                }
                int i4 = 0;
                while (true) {
                    spa[] spaVarArr = uqaVar3.b0;
                    if (i4 >= spaVarArr.length) {
                        lpaVar.e = false;
                        lpaVar.f = true;
                        lpaVar.f();
                        return;
                    }
                    spa spaVar = spaVarArr[i4];
                    int i5 = i3;
                    if (spaVar.y == i5 && (roaVar = spaVar.h) != null && (lpaVar.f || b2 == 0)) {
                        uqaVar3.j(roaVar, 0, null);
                    }
                    i4++;
                    i3 = i5;
                }
                break;
            case 3:
                qpa qpaVar = (qpa) this.b;
                String str3 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = qpaVar.s.k1;
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    nm.h3(new xna((Object) qpaVar, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 4));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i6 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i6];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i7);
                    if (tLObject2 instanceof TLRPC.ChatParticipant) {
                        G1 = ((TLRPC.ChatParticipant) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            G1 = xa7.G1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i7++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    qzc b22 = eVar3.getMessagesController().b2(Long.valueOf(G1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = n6f.r(b22).toLowerCase();
                        String S02 = ki6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i8 = 0;
                        boolean z8 = false;
                        while (i8 < i6) {
                            String str4 = strArr[i8];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str4) || g59.s(" ", str4, lowerCase2) || (S02 != null && (S02.startsWith(str4) || g59.s(" ", str4, S02)))) {
                                z8 = true;
                            } else {
                                String p = n6f.p(b22);
                                if (p != null && p.startsWith(str4)) {
                                    z8 = 2;
                                }
                            }
                            if (z8) {
                                eVar = eVar3;
                                if (z8) {
                                    arrayList3.add(nm.s0(b22.first_name, b22.last_name, str4));
                                } else {
                                    arrayList3.add(nm.s0("@" + n6f.p(b22), null, "@" + str4));
                                }
                                arrayList4.add(tLObject2);
                                i7++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i8++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i7++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                nm.h3(new xna((Object) qpaVar, (Object) arrayList3, (Object) arrayList4, (byte) 4));
                return;
            case 4:
                int i9 = 7;
                qpa qpaVar2 = (qpa) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                uqa uqaVar4 = qpaVar2.s;
                if (uqaVar4.M0) {
                    qpaVar2.d = arrayList5;
                    qpaVar2.r--;
                    if (!pe2.T(qpaVar2.n)) {
                        ArrayList arrayList7 = qpaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (qpaVar2.r == 0) {
                        int i10 = 0;
                        while (true) {
                            spa[] spaVarArr2 = uqaVar4.b0;
                            if (i10 < spaVarArr2.length) {
                                spa spaVar2 = spaVarArr2[i10];
                                int i11 = i9;
                                if (spaVar2.y == i11) {
                                    if (qpaVar2.h == 0) {
                                        spaVar2.r.e(false, true);
                                    } else {
                                        uqaVar4.j(spaVar2.h, 0, null);
                                    }
                                }
                                i10++;
                                i9 = i11;
                            }
                        }
                    }
                    qpaVar2.f();
                    return;
                }
                return;
            case 5:
                byte b3 = 4;
                tpa tpaVar = (tpa) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                tpaVar.getClass();
                String lowerCase3 = str5.trim().toLowerCase();
                byte b4 = 15;
                if (lowerCase3.length() == 0) {
                    nm.h3(new mda(tpaVar, new ArrayList(), b4));
                    return;
                }
                String S03 = ki6.D0().S0(lowerCase3, true, false);
                String str6 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i12 = (str6 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i12];
                strArr2[0] = lowerCase3;
                if (str6 != null) {
                    strArr2[1] = str6;
                }
                ArrayList arrayList9 = new ArrayList();
                int i13 = 0;
                while (i13 < arrayList8.size()) {
                    xa7 xa7Var2 = (xa7) arrayList8.get(i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 < i12) {
                            String str7 = strArr2[i14];
                            String M0 = xa7Var2.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str7)) {
                                    arrayList9.add(xa7Var2);
                                } else if (tpaVar.r == b3) {
                                    int i15 = xa7Var2.D;
                                    TLRPC.Message message2 = xa7Var2.k;
                                    TLRPC.Document document = i15 == 0 ? xa7.s1(message2).webpage.document : xa7.s1(message2).document;
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str8 = documentAttribute.performer;
                                                boolean contains = str8 != null ? str8.toLowerCase().contains(str7) : false;
                                                z = (contains || (str = documentAttribute.title) == null) ? contains : str.toLowerCase().contains(str7);
                                            } else {
                                                i16++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(xa7Var2);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i14++;
                            b3 = 4;
                        }
                    }
                    i13++;
                    b3 = 4;
                }
                nm.h3(new mda(tpaVar, arrayList9, b4));
                return;
            case 6:
                ((p) this.b).a((q7c) this.c, (s7c) this.d);
                return;
            case 7:
                eta etaVar = (eta) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                String str9 = (String) this.c;
                String h = gta.h(tL_error2);
                if (h != null) {
                    etaVar.S = h;
                    etaVar.D();
                }
                if (tL_error2 != null && "SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                    etaVar.X = null;
                }
                etaVar.i(str9, etaVar.U);
                return;
            case 8:
                gta gtaVar = (gta) this.b;
                boolean[] zArr = (boolean[]) this.c;
                d77 d77Var = (d77) this.d;
                gtaVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                gtaVar.g = false;
                gtaVar.b();
                d77Var.run();
                return;
            case 9:
                vxa vxaVar = (vxa) this.b;
                ld6 ld6Var = (ld6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                jd6 jd6Var = vxaVar.K;
                if (jd6Var == null || vxaVar.L != ld6Var) {
                    return;
                }
                jd6Var.a(clickableSpan);
                vxaVar.L = null;
                vxaVar.y.e(true);
                return;
            case 10:
                c3b c3bVar = (c3b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str10 = (String) this.c;
                long j2 = tL_starGiftUnique.gift_id;
                String str11 = tL_starGiftUnique.title;
                String r1 = c3bVar.r1();
                TLRPC.Document document2 = tL_starGiftUnique.getDocument();
                String str12 = tL_starGiftUnique.slug;
                ze zeVar = new ze(3, null, a.b);
                zeVar.r(500L);
                q6e q6eVar = new q6e();
                q6eVar.slug = str12;
                ConnectionsManager.getInstance(c3bVar.a).sendRequest(q6eVar, new fe7(c3bVar, zeVar, document2, str10, str11, r1, j2));
                return;
            case 11:
                c3b c3bVar2 = (c3b) this.b;
                Long l = (Long) this.c;
                c3bVar2.c2(l.longValue(), new bg7((Object) c3bVar2, (Object) l, this.d, (byte) 12));
                return;
            case 12:
                c3b c3bVar3 = (c3b) this.b;
                d21 d21Var = (d21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.d;
                d21Var.c(false);
                tL_starGiftUnique2.flags &= -17;
                tL_starGiftUnique2.resale_ton_only = false;
                tL_starGiftUnique2.resell_amount = null;
                c3bVar3.Z1.setResellPrice(uk.j(0L, vk.a));
                h29 h29Var = c3bVar3.o3;
                if (h29Var != null) {
                    h29Var.run();
                }
                c3bVar3.i().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749900, c3bVar3.r1())).j();
                return;
            case 13:
                c3b c3bVar4 = (c3b) this.b;
                d21 d21Var2 = (d21) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                d21Var2.c(false);
                c3bVar4.i().g0(tL_error3, false);
                return;
            case 14:
                c3b c3bVar5 = (c3b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                xa7 xa7Var3 = (xa7) this.d;
                pcd pcdVar = (pcd) tLObject3;
                gj7.w1(c3bVar5.a).q4(pcdVar.users, false);
                gj7.w1(c3bVar5.a).j4(pcdVar.chats, false);
                c3bVar5.J2 = true;
                c3bVar5.I2 = false;
                if (c3bVar5.q3 != null && (message = xa7Var3.k) != null) {
                    ibc ibcVar = message.action;
                    if (ibcVar instanceof cec) {
                        ((cec) ibcVar).saved = !r2.booleanValue();
                    } else if (ibcVar instanceof gec) {
                        ((gec) ibcVar).saved = !r2.booleanValue();
                    }
                }
                c3bVar5.l2(xa7Var3, null);
                return;
            case 15:
                Runnable runnable = (Runnable) this.b;
                d21 d21Var3 = (d21) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                d21Var3.c(false);
                c3b.h2(twoStepVerificationActivity);
                return;
            case 16:
                Runnable runnable2 = (Runnable) this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                u41 b0 = T != null ? u41.b0(T) : u41.Y();
                n41 q = runnable2 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, ki6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, ki6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 17:
                ((c3b) this.b).K1((ze) this.c, (xa7) this.d);
                return;
            case 18:
                TLObject tLObject4 = (TLObject) this.b;
                e eVar4 = (e) this.d;
                String str13 = (String) this.c;
                if (tLObject4 instanceof jgd) {
                    TL_stars.StarGift starGift = ((jgd) tLObject4).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str14 = tL_starGiftUnique3.title;
                        if (str14 != null) {
                            str13 = str14;
                        }
                        eVar4.a(valueOf, str13);
                        return;
                    }
                }
                eVar4.a(0L, str13);
                return;
            case 19:
                o5b o5bVar = (o5b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = o5bVar.v;
                boolean[] zArr2 = o5bVar.r;
                boolean[] zArr3 = o5bVar.t;
                ArrayList[] arrayListArr = o5bVar.q;
                int i17 = o5bVar.a;
                boolean z9 = !o5bVar.e;
                o5bVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof ggd) {
                    ggd ggdVar = (ggd) tLObject5;
                    boolean z10 = false;
                    gj7.w1(i17).q4(ggdVar.users, false);
                    gj7.w1(i17).j4(ggdVar.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList11 = ggdVar.history;
                        int size2 = arrayList11.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList11.get(i18);
                            i18++;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[z10 ? 1 : 0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            z10 = false;
                        }
                        j = 0;
                        int i19 = 0;
                        for (int i20 = 3; i19 < i20; i20 = 3) {
                            zArr2[i19] = !arrayListArr[i19].isEmpty() || zArr2[i19];
                            boolean[] zArr4 = o5bVar.u;
                            boolean z11 = (ggdVar.flags & 1) == 0;
                            zArr4[i19] = z11;
                            if (z11) {
                                zArr3[i19] = false;
                            }
                            o5bVar.s[i19] = zArr4[i19] ? null : ggdVar.next_offset;
                            i19++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(ggdVar.subscriptions);
                        o5bVar.x = false;
                        o5bVar.w = ggdVar.subscriptions_next_offset;
                        o5bVar.y = (ggdVar.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = o5bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = ggdVar.balance;
                    if (j3 != starsAmount.amount) {
                        z9 = true;
                    }
                    o5bVar.f = starsAmount;
                    o5bVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                o5bVar.d = false;
                o5bVar.e = true;
                if (z9) {
                    yv7.f(i17).k(yv7.E3, new Object[0]);
                }
                if (z3) {
                    yv7.f(i17).k(yv7.F3, new Object[0]);
                }
                if (z2) {
                    yv7.f(i17).k(yv7.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 20:
                o5b o5bVar2 = (o5b) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    o5bVar2.Q.remove(num);
                    o5bVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 21:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                zArr5[0] = false;
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                return;
            case 22:
                tcb tcbVar = (tcb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                Boolean bool = null;
                int i21 = 0;
                while (i21 < size3) {
                    Object obj = arrayList12.get(i21);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str15 = "webp";
                        try {
                            inputStream = a.b.getContentResolver().openInputStream(uri);
                        } catch (Exception unused) {
                            inputStream = inputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream3 == null) {
                            }
                        }
                        try {
                            if (inputStream == null) {
                                try {
                                    file = new File(uri.getPath());
                                } catch (Exception e) {
                                    e = e;
                                    z5 = z7;
                                    inputStream2 = inputStream;
                                    tg4.g(e, z5);
                                    if (inputStream2 != null) {
                                    }
                                    str15 = null;
                                    if (str15 != null) {
                                    }
                                    i21++;
                                    i2 = 12;
                                    z7 = true;
                                    inputStream3 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream3 = inputStream;
                                    if (inputStream3 == null) {
                                    }
                                }
                                if (file.exists()) {
                                    inputStream2 = new FileInputStream(file);
                                    bArr = new byte[i2];
                                    boolean z12 = z7;
                                    if (inputStream2.read(bArr, 0, i2) == i2) {
                                        try {
                                            byte b5 = bArr[0];
                                            if (b5 == -119 && bArr[z12 ? 1 : 0] == 80 && bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                str15 = "png";
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z6 = z12 ? 1 : 0;
                                                    tg4.g(e, z6);
                                                    if (str15 != null) {
                                                    }
                                                    i21++;
                                                    i2 = 12;
                                                    z7 = true;
                                                    inputStream3 = null;
                                                }
                                            } else if (b5 == 31 && bArr[1] == -117) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e3) {
                                                    tg4.g(e3, true);
                                                }
                                                str15 = "tgs";
                                            } else {
                                                String lowerCase4 = new String(bArr).toLowerCase();
                                                if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z6 = true;
                                                        tg4.g(e, z6);
                                                        if (str15 != null) {
                                                        }
                                                        i21++;
                                                        i2 = 12;
                                                        z7 = true;
                                                        inputStream3 = null;
                                                    }
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            z5 = true;
                                            tg4.g(e, z5);
                                            if (inputStream2 != null) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e6) {
                                                    Exception e7 = e6;
                                                    tg4.g(e7, z5);
                                                    str15 = null;
                                                    if (str15 != null) {
                                                    }
                                                    i21++;
                                                    i2 = 12;
                                                    z7 = true;
                                                    inputStream3 = null;
                                                }
                                            }
                                            str15 = null;
                                            if (str15 != null) {
                                            }
                                            i21++;
                                            i2 = 12;
                                            z7 = true;
                                            inputStream3 = null;
                                        }
                                        if (str15 != null) {
                                            boolean equals = "tgs".equals(str15);
                                            if (bool == null) {
                                                bool = Boolean.valueOf(equals);
                                            } else if (bool.booleanValue() != equals) {
                                                continue;
                                            }
                                            if (tcbVar.L) {
                                                return;
                                            }
                                            ofa ofaVar = new ofa();
                                            ofaVar.e = equals;
                                            String o = MediaController.o((equals ? 64 : 512) << 10, uri, str15);
                                            ofaVar.a = o;
                                            if (o == null) {
                                                continue;
                                            } else {
                                                if (equals) {
                                                    ofaVar.d = "application/x-tgsticker";
                                                } else {
                                                    BitmapFactory.decodeFile(o, options);
                                                    int i22 = options.outWidth;
                                                    if ((i22 == 512 && (i = options.outHeight) > 0 && i <= 512) || (options.outHeight == 512 && i22 > 0 && i22 <= 512)) {
                                                        ofaVar.d = "image/".concat(str15);
                                                        ofaVar.c = true;
                                                    }
                                                }
                                                if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i21) instanceof String)) {
                                                    ofaVar.b = (String) arrayList13.get(i21);
                                                } else {
                                                    ofaVar.b = "#️⃣";
                                                }
                                                arrayList14.add(ofaVar);
                                                if (arrayList14.size() >= 200) {
                                                    nm.h3(new xna((Object) tcbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                                                    return;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    inputStream2.close();
                                    str15 = null;
                                    if (str15 != null) {
                                    }
                                }
                            }
                            bArr = new byte[i2];
                            boolean z122 = z7;
                            if (inputStream2.read(bArr, 0, i2) == i2) {
                            }
                            inputStream2.close();
                            str15 = null;
                            if (str15 != null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream3 = inputStream2;
                            if (inputStream3 == null) {
                                throw th;
                            }
                            try {
                                inputStream3.close();
                                throw th;
                            } catch (Exception e8) {
                                tg4.g(e8, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                    }
                    i21++;
                    i2 = 12;
                    z7 = true;
                    inputStream3 = null;
                }
                nm.h3(new xna((Object) tcbVar, (Object) arrayList14, (Object) bool, (byte) 23));
                return;
            case 23:
                tcb tcbVar2 = (tcb) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                tcbVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    tcbVar2.dismiss();
                    return;
                }
                tcbVar2.m1.f();
                if (bool2.booleanValue()) {
                    tcbVar2.S1 = new HashMap();
                    int size4 = tcbVar2.R1.size();
                    for (int i23 = 0; i23 < size4; i23++) {
                        ofa ofaVar2 = (ofa) tcbVar2.R1.get(i23);
                        tcbVar2.S1.put(ofaVar2.a, ofaVar2);
                        og4.I(tcbVar2.a).k0(false, 67108864, ofaVar2.a, true);
                    }
                }
                tcbVar2.P0();
                return;
            case 24:
                tcb tcbVar3 = (tcb) this.b;
                String str16 = (String) this.c;
                ofa ofaVar3 = (ofa) this.d;
                if (tcbVar3.L) {
                    return;
                }
                tcbVar3.S1.remove(str16);
                if ("application/x-tgsticker".equals(ofaVar3.d)) {
                    ofaVar3.c = true;
                    int indexOf = tcbVar3.R1.indexOf(ofaVar3);
                    if (indexOf >= 0) {
                        kg9 N = tcbVar3.l1.N(indexOf);
                        if (N != null) {
                            ((xab) N.a).setSticker(ofaVar3);
                        }
                    } else {
                        tcbVar3.m1.f();
                    }
                } else {
                    tcbVar3.I0(ofaVar3);
                }
                if (tcbVar3.S1.isEmpty()) {
                    tcbVar3.P0();
                    return;
                }
                return;
            case 25:
                tcb tcbVar4 = (tcb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = tcbVar4.E1;
                TLRPC.StickerSet stickerSet = tcbVar4.L1.set;
                int i24 = stickerSet.masks ? 1 : stickerSet.emojis ? 5 : 0;
                try {
                    if (tL_error4 == null) {
                        if (tcbVar4.c2) {
                            n41.g(eVar5, new nbb(tcbVar4.u1.getContext(), tcbVar4.L1, 1, 2, null, tcbVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof bed) {
                            sy6.e0(tcbVar4.a).E1(eVar5, true, i24, (bed) tLObject6);
                        }
                    } else {
                        Toast.makeText(tcbVar4.getContext(), ki6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e9) {
                    tg4.g(e9, true);
                }
                sy6.e0(tcbVar4.a).d1(i24, false, true);
                return;
            case 26:
                tcb tcbVar5 = (tcb) this.b;
                String str17 = (String) this.c;
                TextView textView = (TextView) this.d;
                s9e s9eVar = new s9e();
                s9eVar.short_name = str17;
                tcbVar5.i2 = ConnectionsManager.getInstance(tcbVar5.a).sendRequest(s9eVar, new zv8(tcbVar5, str17, textView, b), 2);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                qdb qdbVar = (qdb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Runnable runnable5 = (Runnable) this.d;
                tdb tdbVar = qdbVar.q;
                ArrayList arrayList16 = qdbVar.G;
                ArrayList arrayList17 = qdbVar.i;
                ArrayList arrayList18 = qdbVar.H;
                qdbVar.F = 0;
                qdbVar.C = false;
                qdbVar.D = true;
                qdbVar.r = true;
                ArrayList arrayList19 = new ArrayList();
                if (tLObject7 instanceof Vector) {
                    ArrayList<T> arrayList20 = ((Vector) tLObject7).objects;
                    int size5 = arrayList20.size();
                    int i25 = 0;
                    while (i25 < size5) {
                        Object obj2 = arrayList20.get(i25);
                        i25++;
                        arrayList19.add((mrb) obj2);
                    }
                } else {
                    if (!(tLObject7 instanceof i6d)) {
                        return;
                    }
                    i6d i6dVar = (i6d) tLObject7;
                    arrayList16.clear();
                    arrayList16.addAll(i6dVar.lang_codes);
                    arrayList19.addAll(i6dVar.media);
                }
                ArrayList arrayList21 = new ArrayList(arrayList17);
                arrayList17.clear();
                arrayList18.clear();
                int size6 = arrayList19.size();
                int i26 = 0;
                while (i26 < size6) {
                    Object obj3 = arrayList19.get(i26);
                    i26++;
                    mrb mrbVar = (mrb) obj3;
                    ArrayList arrayList22 = arrayList17;
                    xa7 xa7Var4 = new xa7(qdbVar.c, new odb(qdbVar, qdbVar.d, mrbVar));
                    int i27 = 0;
                    while (true) {
                        if (i27 >= arrayList21.size()) {
                            xa7Var = null;
                        } else if (gj7.t0(((xa7) arrayList21.get(i27)).l.media, mrbVar.media)) {
                            xa7Var = (xa7) arrayList21.get(i27);
                        } else {
                            i27++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = xa7Var4.l;
                    TLRPC.Message message3 = xa7Var4.k;
                    if (xa7Var == null) {
                        j1 = qdbVar.I;
                        qdbVar.I = j1 + 1;
                    } else {
                        j1 = xa7Var.j1();
                    }
                    message3.id = j1;
                    storyItem2.id = j1;
                    xa7Var4.j = qdbVar;
                    xa7Var4.s0(false);
                    if (arrayList18.isEmpty()) {
                        arrayList18.add(new ArrayList());
                    }
                    ((ArrayList) arrayList18.get(0)).add(Integer.valueOf(xa7Var4.j1()));
                    arrayList22.add(xa7Var4);
                    arrayList17 = arrayList22;
                }
                nm.r(tdbVar);
                nm.h3(tdbVar);
                if (runnable5 != null) {
                    nm.h3(runnable5);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ xna(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }

    public /* synthetic */ xna(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
