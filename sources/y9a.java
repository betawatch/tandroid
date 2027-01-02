// default package

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.Base64;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y9a(bta btaVar, o11 o11Var, bvb bvbVar) {
        this.a = (byte) 14;
        this.b = btaVar;
        this.d = o11Var;
        this.c = bvbVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:64|(3:65|66|67)|68|(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|71|72|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(6:208|209|210|211|212|(9:214|72|73|74|(6:133|134|(3:136|137|(3:161|162|(4:174|175|176|(4:81|(1:83)(2:125|(1:127))|84|(5:86|(1:88)(1:122)|89|90|(1:121)(4:(2:93|(1:98))(1:120)|(1:112)(1:104)|105|(3:107|108|109)(1:110)))(2:123|124))(1:128))))(1:189)|139|(2:151|(2:155|156))(3:145|146|147)|(0)(0))(1:76)|77|78|79|(0)(0)))(1:70)|73|74|(0)(0)|77|78|79|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0296, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0297, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x029c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x029d, code lost:
    
        r25 = r6;
        r24 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0335 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02af  */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ifa ifaVar;
        long G1;
        ArrayList arrayList;
        e eVar;
        byte b;
        boolean z;
        String str;
        a9c a9cVar;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        int i;
        Throwable th;
        InputStream inputStream;
        boolean z5;
        InputStream inputStream2;
        File file;
        boolean z6;
        int i2;
        ?? r24;
        byte[] bArr;
        byte b2;
        boolean z7;
        Exception e;
        boolean z8;
        byte b3 = 26;
        InputStream inputStream3 = null;
        boolean z9 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                i88 i88Var = (i88) this.b;
                bvb bvbVar = (bvb) this.c;
                qfb qfbVar = (qfb) this.d;
                SessionsActivity sessionsActivity = (SessionsActivity) i88Var.b;
                if (bvbVar == null) {
                    sessionsActivity.d.remove(qfbVar);
                    sessionsActivity.e.remove(qfbVar);
                    sessionsActivity.z0();
                    aaa aaaVar = sessionsActivity.a;
                    if (aaaVar != null) {
                        aaaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                lu6 lu6Var = (lu6) this.b;
                String str2 = (String) this.c;
                za1 za1Var = (za1) this.d;
                try {
                    byte[] decode = Base64.decode(str2.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    l0e l0eVar = new l0e();
                    l0eVar.token = decode;
                    ((SessionsActivity) lu6Var.d).getConnectionsManager().sendRequest(l0eVar, new c87(lu6Var, za1Var, (byte) 26));
                    return;
                } catch (Exception e2) {
                    xc4.e("Failed to pass qr code auth", e2);
                    pm.h3(new z9a(lu6Var, (byte) 1));
                    za1Var.run();
                    return;
                }
            case 2:
                yga ygaVar = (yga) this.b;
                String str3 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new v(ygaVar.getContext(), str3, str3, ygaVar.u1, (Object) eVar2, (byte) 11));
                return;
            case 3:
                yga ygaVar2 = (yga) this.b;
                i0d i0dVar = (i0d) this.c;
                uv5 uv5Var = (uv5) this.d;
                sk.P(ygaVar2.getContext(), null, ygaVar2.u1, new yea(ygaVar2, i0dVar));
                uv5Var.v();
                return;
            case 4:
                yfa yfaVar = (yfa) this.b;
                bvb bvbVar2 = (bvb) this.c;
                TLObject tLObject = (TLObject) this.d;
                yga ygaVar3 = yfaVar.r;
                yfaVar.n = 0;
                int b4 = yfaVar.b();
                if (bvbVar2 == null) {
                    zld zldVar = (zld) tLObject;
                    ygaVar3.k1.getMessagesController().h4(zldVar.chats, false);
                    yfaVar.h = zldVar.chats.isEmpty() || zldVar.chats.size() != 100;
                    yfaVar.d.addAll(zldVar.chats);
                } else {
                    yfaVar.h = true;
                }
                int i4 = 0;
                while (true) {
                    ega[] egaVarArr = ygaVar3.b0;
                    if (i4 >= egaVarArr.length) {
                        yfaVar.e = false;
                        yfaVar.f = true;
                        yfaVar.f();
                        return;
                    } else {
                        ega egaVar = egaVarArr[i4];
                        if (egaVar.y == 6 && (ifaVar = egaVar.h) != null && (yfaVar.f || b4 == 0)) {
                            ygaVar3.j(ifaVar, 0, null);
                        }
                        i4++;
                    }
                }
                break;
            case 5:
                byte b5 = 6;
                cga cgaVar = (cga) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                e eVar3 = cgaVar.s.k1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new y9a(cgaVar, new ArrayList(), new ArrayList(), b5));
                    return;
                }
                String S0 = md6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i5 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i5];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    TLObject tLObject2 = (TLObject) arrayList2.get(i6);
                    if (tLObject2 instanceof qnb) {
                        G1 = ((qnb) tLObject2).user_id;
                    } else {
                        if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                            G1 = n57.G1(((TLRPC.ChannelParticipant) tLObject2).peer);
                        }
                        arrayList = arrayList2;
                        eVar = eVar3;
                        i6++;
                        eVar3 = eVar;
                        arrayList2 = arrayList;
                    }
                    w8d b22 = eVar3.getMessagesController().b2(Long.valueOf(G1));
                    if (b22.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = hif.r(b22).toLowerCase();
                        String S02 = md6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z10 = false;
                        int i7 = 0;
                        while (i7 < i5) {
                            String str5 = strArr[i7];
                            arrayList = arrayList2;
                            if (lowerCase2.startsWith(str5) || sr2.A(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || sr2.A(" ", str5, S02)))) {
                                z10 = true;
                            } else {
                                String p = hif.p(b22);
                                if (p != null && p.startsWith(str5)) {
                                    z10 = 2;
                                }
                            }
                            if (z10) {
                                eVar = eVar3;
                                if (z10) {
                                    arrayList3.add(pm.s0(b22.first_name, b22.last_name, str5));
                                } else {
                                    arrayList3.add(pm.s0("@" + hif.p(b22), null, "@" + str5));
                                }
                                arrayList4.add(tLObject2);
                                i6++;
                                eVar3 = eVar;
                                arrayList2 = arrayList;
                            } else {
                                i7++;
                                arrayList2 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList2;
                    eVar = eVar3;
                    i6++;
                    eVar3 = eVar;
                    arrayList2 = arrayList;
                }
                pm.h3(new y9a((Object) cgaVar, (Object) arrayList3, (Object) arrayList4, (byte) 6));
                return;
            case 6:
                int i8 = 7;
                cga cgaVar2 = (cga) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                yga ygaVar4 = cgaVar2.s;
                if (ygaVar4.M0) {
                    cgaVar2.d = arrayList5;
                    cgaVar2.r--;
                    if (!lc2.T(cgaVar2.n)) {
                        ArrayList arrayList7 = cgaVar2.e.g;
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                    }
                    if (cgaVar2.r == 0) {
                        int i9 = 0;
                        while (true) {
                            ega[] egaVarArr2 = ygaVar4.b0;
                            if (i9 < egaVarArr2.length) {
                                ega egaVar2 = egaVarArr2[i9];
                                int i10 = i8;
                                if (egaVar2.y == i10) {
                                    if (cgaVar2.h == 0) {
                                        egaVar2.r.e(false, true);
                                    } else {
                                        ygaVar4.j(egaVar2.h, 0, null);
                                    }
                                }
                                i9++;
                                i8 = i10;
                            }
                        }
                    }
                    cgaVar2.f();
                    return;
                }
                return;
            case 7:
                byte b6 = 4;
                fga fgaVar = (fga) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                fgaVar.getClass();
                String lowerCase3 = str6.trim().toLowerCase();
                byte b7 = 20;
                if (lowerCase3.length() == 0) {
                    pm.h3(new iy9(fgaVar, new ArrayList(), b7));
                    return;
                }
                String S03 = md6.D0().S0(lowerCase3, true, false);
                String str7 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i11 = (str7 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase3;
                if (str7 != null) {
                    strArr2[1] = str7;
                }
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayList8.size()) {
                    n57 n57Var = (n57) arrayList8.get(i12);
                    int i13 = 0;
                    while (true) {
                        if (i13 < i11) {
                            String str8 = strArr2[i13];
                            String M0 = n57Var.M0();
                            if (M0 == null || M0.length() == 0) {
                                b = b6;
                            } else if (M0.toLowerCase().contains(str8)) {
                                arrayList9.add(n57Var);
                            } else {
                                b = b6;
                                if (fgaVar.r == b) {
                                    int i14 = n57Var.D;
                                    a9c a9cVar2 = n57Var.k;
                                    dsb dsbVar = i14 == 0 ? n57.s1(a9cVar2).webpage.document : n57.s1(a9cVar2).document;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < dsbVar.attributes.size()) {
                                            esb esbVar = dsbVar.attributes.get(i15);
                                            if (esbVar instanceof gsb) {
                                                String str9 = esbVar.performer;
                                                boolean contains = str9 != null ? str9.toLowerCase().contains(str8) : false;
                                                z = (contains || (str = esbVar.title) == null) ? contains : str.toLowerCase().contains(str8);
                                            } else {
                                                i15++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList9.add(n57Var);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i13++;
                            b6 = b;
                        }
                    }
                    b = b6;
                    i12++;
                    b6 = b;
                }
                pm.h3(new iy9(fgaVar, arrayList9, b7));
                return;
            case 8:
                ((p) this.b).a((t4c) this.c, (v4c) this.d);
                return;
            case 9:
                lja ljaVar = (lja) this.b;
                bvb bvbVar3 = (bvb) this.c;
                String str10 = (String) this.d;
                String h = nja.h(bvbVar3);
                if (h != null) {
                    ljaVar.S = h;
                    ljaVar.D();
                }
                if (bvbVar3 != null && "SIM_BIND_STATUS_INVALID".equals(bvbVar3.text)) {
                    ljaVar.X = null;
                }
                ljaVar.i(str10, ljaVar.U);
                return;
            case 10:
                nja njaVar = (nja) this.b;
                boolean[] zArr = (boolean[]) this.c;
                tz6 tz6Var = (tz6) this.d;
                njaVar.getClass();
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                njaVar.g = false;
                njaVar.b();
                tz6Var.run();
                return;
            case 11:
                coa coaVar = (coa) this.b;
                y76 y76Var = (y76) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                w76 w76Var = coaVar.K;
                if (w76Var == null || coaVar.L != y76Var) {
                    return;
                }
                w76Var.a(clickableSpan);
                coaVar.L = null;
                coaVar.y.f(true);
                return;
            case 12:
                bta btaVar = (bta) this.b;
                Long l = (Long) this.c;
                btaVar.d2(l.longValue(), new rq6((Object) btaVar, (Object) l, this.d, (byte) 14));
                return;
            case 13:
                bta btaVar2 = (bta) this.b;
                o11 o11Var = (o11) this.c;
                kxc kxcVar = (kxc) this.d;
                o11Var.c(false);
                kxcVar.resale_ton_only = false;
                kxcVar.resell_amount = null;
                btaVar2.Z1.setResellPrice(wk.j(0L, xk.a));
                kv8 kv8Var = btaVar2.o3;
                if (kv8Var != null) {
                    kv8Var.run();
                }
                btaVar2.j().Q(R.raw.contact_check, 36, md6.a0(null, null, 2131749900, btaVar2.s1())).j();
                return;
            case 14:
                bta btaVar3 = (bta) this.b;
                o11 o11Var2 = (o11) this.d;
                bvb bvbVar4 = (bvb) this.c;
                o11Var2.c(false);
                btaVar3.j().f0(bvbVar4, false);
                return;
            case 15:
                bta btaVar4 = (bta) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                n57 n57Var2 = (n57) this.d;
                und undVar = (und) tLObject3;
                rd7.w1(btaVar4.a).o4(undVar.users, false);
                rd7.w1(btaVar4.a).h4(undVar.chats, false);
                btaVar4.J2 = true;
                btaVar4.I2 = false;
                if (btaVar4.q3 != null && (a9cVar = n57Var2.k) != null) {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof ccc) {
                        ((ccc) b9cVar).saved = !r2.booleanValue();
                    } else if (b9cVar instanceof gcc) {
                        ((gcc) b9cVar).saved = !r2.booleanValue();
                    }
                }
                btaVar4.m2(n57Var2, null);
                return;
            case 16:
                Runnable runnable = (Runnable) this.b;
                o11 o11Var3 = (o11) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable.run();
                o11Var3.c(false);
                bta.i2(twoStepVerificationActivity);
                return;
            case 17:
                Runnable runnable2 = (Runnable) this.b;
                dsb dsbVar2 = (dsb) this.c;
                CharSequence charSequence = (CharSequence) this.d;
                e T = LaunchActivity.T();
                d41 b0 = T != null ? d41.b0(T) : d41.Y();
                w31 q = runnable2 == null ? dsbVar2 != null ? b0.q(dsbVar2, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : dsbVar2 != null ? b0.r(dsbVar2, charSequence, md6.M0(2131749754, null), runnable2) : b0.K(R.raw.contact_check, charSequence, md6.M0(2131749754, null), runnable2);
                q.u = true;
                q.j();
                return;
            case 18:
                ((bta) this.b).L1((bf) this.c, (n57) this.d);
                return;
            case 19:
                bta btaVar5 = (bta) this.b;
                kxc kxcVar2 = (kxc) this.c;
                String str11 = (String) this.d;
                long j2 = kxcVar2.gift_id;
                String str12 = kxcVar2.title;
                String s1 = btaVar5.s1();
                dsb b8 = vci.b(kxcVar2);
                String str13 = kxcVar2.slug;
                bf bfVar = new bf(3, null, a.b);
                bfVar.r(500L);
                wie wieVar = new wie();
                wieVar.slug = str13;
                ConnectionsManager.getInstance(btaVar5.a).sendRequest(wieVar, new a87(btaVar5, bfVar, b8, str11, str12, s1, j2));
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.b;
                e eVar4 = (e) this.c;
                String str14 = (String) this.d;
                if (tLObject4 instanceof csd) {
                    cwc cwcVar = ((csd) tLObject4).gift;
                    if (cwcVar instanceof kxc) {
                        kxc kxcVar3 = (kxc) cwcVar;
                        Long valueOf = Long.valueOf(kxcVar3.gift_id);
                        String str15 = kxcVar3.title;
                        if (str15 != null) {
                            str14 = str15;
                        }
                        eVar4.a(valueOf, str14);
                        return;
                    }
                }
                eVar4.a(0L, str14);
                return;
            case 21:
                nva nvaVar = (nva) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                ArrayList arrayList10 = nvaVar.v;
                boolean[] zArr2 = nvaVar.r;
                boolean[] zArr3 = nvaVar.t;
                ArrayList[] arrayListArr = nvaVar.q;
                int i16 = nvaVar.a;
                boolean z11 = !nvaVar.e;
                nvaVar.c = System.currentTimeMillis();
                if (tLObject5 instanceof yrd) {
                    yrd yrdVar = (yrd) tLObject5;
                    boolean z12 = false;
                    rd7.w1(i16).o4(yrdVar.users, false);
                    rd7.w1(i16).h4(yrdVar.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr3[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<nyc> arrayList11 = yrdVar.history;
                        int size2 = arrayList11.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            nyc nycVar = arrayList11.get(i17);
                            i17++;
                            nyc nycVar2 = nycVar;
                            arrayListArr[z12 ? 1 : 0].add(nycVar2);
                            arrayListArr[nycVar2.amount.amount > 0 ? (char) 1 : (char) 2].add(nycVar2);
                            z12 = false;
                        }
                        j = 0;
                        int i18 = 0;
                        for (int i19 = 3; i18 < i19; i19 = 3) {
                            zArr2[i18] = !arrayListArr[i18].isEmpty() || zArr2[i18];
                            boolean[] zArr4 = nvaVar.u;
                            boolean z13 = (yrdVar.flags & 1) == 0;
                            zArr4[i18] = z13;
                            if (z13) {
                                zArr3[i18] = false;
                            }
                            nvaVar.s[i18] = zArr4[i18] ? null : yrdVar.next_offset;
                            i18++;
                        }
                        z4 = true;
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList10.addAll(yrdVar.subscriptions);
                        nvaVar.x = false;
                        nvaVar.w = yrdVar.subscriptions_next_offset;
                        nvaVar.y = (yrdVar.flags & 4) == 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j3 = nvaVar.f.amount;
                    ayc aycVar = yrdVar.balance;
                    if (j3 != aycVar.amount) {
                        z11 = true;
                    }
                    nvaVar.f = aycVar;
                    nvaVar.g = j;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                nvaVar.d = false;
                nvaVar.e = true;
                if (z11) {
                    jq7.f(i16).k(jq7.E3, new Object[0]);
                }
                if (z3) {
                    jq7.f(i16).k(jq7.F3, new Object[0]);
                }
                if (z2) {
                    jq7.f(i16).k(jq7.G3, new Object[0]);
                }
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 22:
                nva nvaVar2 = (nva) this.b;
                HashSet hashSet = (HashSet) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    num.getClass();
                    nvaVar2.Q.remove(num);
                    nvaVar2.R.remove(num);
                }
                runnable4.run();
                return;
            case 23:
                boolean[] zArr5 = (boolean[]) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                ny0[] ny0VarArr = (ny0[]) this.d;
                zArr5[0] = false;
                pm.x1(editTextBoldCursor);
                ny0VarArr[0].dismiss();
                return;
            case 24:
                i2b i2bVar = (i2b) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = new ArrayList();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                int size3 = arrayList12.size();
                int i20 = 0;
                Boolean bool = null;
                while (i20 < size3) {
                    Object obj = arrayList12.get(i20);
                    if (obj instanceof Uri) {
                        Uri uri = (Uri) obj;
                        ConcurrentHashMap concurrentHashMap = MediaController.N1;
                        String str16 = "webp";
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
                                    try {
                                        z5 = z9;
                                        try {
                                            file = new File(uri.getPath());
                                            z8 = z5;
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = i3;
                                            inputStream2 = inputStream;
                                            boolean z14 = z5;
                                            z6 = z14;
                                            xc4.g(e, z6);
                                            if (inputStream2 != null) {
                                            }
                                            str16 = null;
                                            if (str16 != null) {
                                            }
                                            i20++;
                                            i3 = i;
                                            inputStream3 = null;
                                            z9 = true;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStream3 = inputStream;
                                        if (inputStream3 == null) {
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    z5 = z9;
                                }
                                if (file.exists()) {
                                    inputStream2 = new FileInputStream(file);
                                    r24 = z5;
                                    bArr = new byte[12];
                                    if (inputStream2.read(bArr, i3, 12) != 12) {
                                        try {
                                            b2 = bArr[i3];
                                        } catch (Exception e5) {
                                            e = e5;
                                            i = i3;
                                        }
                                        if (b2 == -119) {
                                            i = i3;
                                            if (bArr[r24] == 80) {
                                                try {
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    z6 = true;
                                                    xc4.g(e, z6);
                                                    if (inputStream2 != null) {
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            xc4.g(e, z6);
                                                            str16 = null;
                                                            if (str16 != null) {
                                                            }
                                                            i20++;
                                                            i3 = i;
                                                            inputStream3 = null;
                                                            z9 = true;
                                                        }
                                                    }
                                                    str16 = null;
                                                    if (str16 != null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z9 = true;
                                                }
                                                if (bArr[2] == 78 && bArr[3] == 71 && bArr[4] == 13 && bArr[5] == 10 && bArr[6] == 26 && bArr[7] == 10) {
                                                    str16 = "png";
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        z7 = r24;
                                                        xc4.g(e, z7);
                                                        if (str16 != null) {
                                                        }
                                                        i20++;
                                                        i3 = i;
                                                        inputStream3 = null;
                                                        z9 = true;
                                                    }
                                                    if (str16 != null) {
                                                        boolean equals = "tgs".equals(str16);
                                                        if (bool == null) {
                                                            bool = Boolean.valueOf(equals);
                                                        } else if (bool.booleanValue() != equals) {
                                                            continue;
                                                        }
                                                        if (i2bVar.L) {
                                                            return;
                                                        }
                                                        o6a o6aVar = new o6a();
                                                        o6aVar.e = equals;
                                                        String o = MediaController.o((equals ? 64 : 512) << 10, uri, str16);
                                                        o6aVar.a = o;
                                                        if (o == null) {
                                                            continue;
                                                        } else {
                                                            if (equals) {
                                                                o6aVar.d = "application/x-tgsticker";
                                                            } else {
                                                                BitmapFactory.decodeFile(o, options);
                                                                int i21 = options.outWidth;
                                                                if ((i21 == 512 && (i2 = options.outHeight) > 0 && i2 <= 512) || (options.outHeight == 512 && i21 > 0 && i21 <= 512)) {
                                                                    o6aVar.d = "image/".concat(str16);
                                                                    o6aVar.c = true;
                                                                }
                                                            }
                                                            if (arrayList13 != null && arrayList13.size() == size3 && (arrayList13.get(i20) instanceof String)) {
                                                                o6aVar.b = (String) arrayList13.get(i20);
                                                            } else {
                                                                o6aVar.b = "#️⃣";
                                                            }
                                                            arrayList14.add(o6aVar);
                                                            if (arrayList14.size() >= 200) {
                                                                pm.h3(new y9a((Object) i2bVar, (Object) arrayList14, (Object) bool, (byte) 25));
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else {
                                            i = i3;
                                        }
                                        if (b2 == 31 && bArr[1] == -117) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e9) {
                                                xc4.g(e9, true);
                                            }
                                            str16 = "tgs";
                                        } else {
                                            String lowerCase4 = new String(bArr).toLowerCase();
                                            if (lowerCase4.startsWith("riff") && lowerCase4.endsWith("webp")) {
                                                try {
                                                    inputStream2.close();
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    z7 = true;
                                                    xc4.g(e, z7);
                                                    if (str16 != null) {
                                                    }
                                                    i20++;
                                                    i3 = i;
                                                    inputStream3 = null;
                                                    z9 = true;
                                                }
                                            }
                                        }
                                        if (str16 != null) {
                                        }
                                    } else {
                                        i = i3;
                                    }
                                    inputStream2.close();
                                    str16 = null;
                                    if (str16 != null) {
                                    }
                                }
                            } else {
                                z8 = z9;
                            }
                            bArr = new byte[12];
                            if (inputStream2.read(bArr, i3, 12) != 12) {
                            }
                            inputStream2.close();
                            str16 = null;
                            if (str16 != null) {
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
                            } catch (Exception e11) {
                                xc4.g(e11, true);
                                throw th;
                            }
                        }
                        inputStream2 = inputStream;
                        r24 = z8;
                    } else {
                        i = i3;
                    }
                    i20++;
                    i3 = i;
                    inputStream3 = null;
                    z9 = true;
                }
                pm.h3(new y9a((Object) i2bVar, (Object) arrayList14, (Object) bool, (byte) 25));
                return;
            case 25:
                i2b i2bVar2 = (i2b) this.b;
                ArrayList arrayList15 = (ArrayList) this.c;
                Boolean bool2 = (Boolean) this.d;
                i2bVar2.R1 = arrayList15;
                if (arrayList15.isEmpty()) {
                    i2bVar2.dismiss();
                    return;
                }
                i2bVar2.m1.f();
                if (bool2.booleanValue()) {
                    i2bVar2.S1 = new HashMap();
                    int size4 = i2bVar2.R1.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        o6a o6aVar2 = (o6a) i2bVar2.R1.get(i22);
                        i2bVar2.S1.put(o6aVar2.a, o6aVar2);
                        sc4.I(i2bVar2.a).k0(false, 67108864, o6aVar2.a, true);
                    }
                }
                i2bVar2.P0();
                return;
            case 26:
                i2b i2bVar3 = (i2b) this.b;
                String str17 = (String) this.c;
                o6a o6aVar3 = (o6a) this.d;
                if (i2bVar3.L) {
                    return;
                }
                i2bVar3.S1.remove(str17);
                if ("application/x-tgsticker".equals(o6aVar3.d)) {
                    o6aVar3.c = true;
                    int indexOf = i2bVar3.R1.indexOf(o6aVar3);
                    if (indexOf >= 0) {
                        z89 N = i2bVar3.l1.N(indexOf);
                        if (N != null) {
                            ((p0b) N.a).setSticker(o6aVar3);
                        }
                    } else {
                        i2bVar3.m1.f();
                    }
                } else {
                    i2bVar3.I0(o6aVar3);
                }
                if (i2bVar3.S1.isEmpty()) {
                    i2bVar3.P0();
                    return;
                }
                return;
            case 27:
                i2b i2bVar4 = (i2b) this.b;
                bvb bvbVar5 = (bvb) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                e eVar5 = i2bVar4.E1;
                uzc uzcVar = i2bVar4.L1.set;
                int i23 = uzcVar.masks ? 1 : uzcVar.emojis ? 5 : 0;
                try {
                    if (bvbVar5 == null) {
                        if (i2bVar4.c2) {
                            w31.g(eVar5, new f1b(i2bVar4.u1.getContext(), i2bVar4.L1, 1, 2, null, i2bVar4.K0), 1500).j();
                        }
                        if (tLObject6 instanceof lpd) {
                            ut6.e0(i2bVar4.a).E1(eVar5, true, i23, (lpd) tLObject6);
                        }
                    } else {
                        Toast.makeText(i2bVar4.getContext(), md6.M0(2131751028, null), 0).show();
                    }
                } catch (Exception e12) {
                    xc4.g(e12, true);
                }
                ut6.e0(i2bVar4.a).d1(i23, false, true);
                return;
            case 28:
                i2b i2bVar5 = (i2b) this.b;
                String str18 = (String) this.c;
                TextView textView = (TextView) this.d;
                yle yleVar = new yle();
                yleVar.short_name = str18;
                i2bVar5.i2 = ConnectionsManager.getInstance(i2bVar5.a).sendRequest(yleVar, new k58(i2bVar5, str18, textView, b3), 2);
                return;
            default:
                wq9 wq9Var = (wq9) this.b;
                vee veeVar = (vee) this.c;
                ind indVar = (ind) this.d;
                String str19 = veeVar.q;
                k2b k2bVar = (k2b) wq9Var.b;
                String str20 = k2bVar.V;
                lq8 lq8Var = k2bVar.e;
                if (str19.equals(str20)) {
                    wq9Var.a();
                    ((ddf) lq8Var.c).h.getProgressDrawable().e = false;
                    k2bVar.R = 0;
                    lq8Var.S(true);
                    k2bVar.I.addAll(indVar.sets);
                    k2bVar.f();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ y9a(bta btaVar, Runnable runnable, o11 o11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 16;
        this.b = runnable;
        this.c = o11Var;
        this.d = twoStepVerificationActivity;
    }

    public /* synthetic */ y9a(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
