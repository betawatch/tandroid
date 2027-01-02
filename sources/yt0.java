// default package

import android.os.SystemClock;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class yt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yt0(o3b o3bVar, bvb bvbVar, boolean z, long j, xjf xjfVar, ave aveVar) {
        this.a = (byte) 9;
        this.d = o3bVar;
        this.e = bvbVar;
        this.c = z;
        this.b = j;
        this.f = xjfVar;
        this.h = aveVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r5 = 0;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                du0 du0Var = (du0) this.d;
                bvb bvbVar = (bvb) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                du0Var.getClass();
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    du0Var.x0(z, j, twoStepVerificationActivity.k0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                ey1 ey1Var = (ey1) this.d;
                ou3 ou3Var = (ou3) this.e;
                String str = (String) this.f;
                dsb dsbVar = (dsb) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ey1Var.a;
                if (ou3Var != null) {
                    int selectionEnd = ou3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            pn pnVar = dsbVar != null ? new pn(dsbVar, ou3Var.getPaint().getFontMetricsInt()) : new pn(j2, ou3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                pnVar.fromEmojiKeyboard = true;
                            }
                            pnVar.cacheType = en.f();
                            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                            ou3Var.setText(ou3Var.getText().insert(selectionEnd, spannableString));
                            ou3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                vb5 vb5Var = (vb5) this.d;
                bf[] bfVarArr = (bf[]) this.f;
                boolean z3 = this.c;
                bvb bvbVar2 = (bvb) this.e;
                long j3 = this.b;
                mke mkeVar = (mke) this.h;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(bvbVar2.text)) {
                    vb5Var.n1(null, j3, 3);
                    return;
                } else {
                    sk.c0(vb5Var.a, bvbVar2, (e) vb5Var.a2.O().getFragmentStack().get(vb5Var.a2.O().getFragmentStack().size() - 1), mkeVar, new Object[0]);
                    return;
                }
            case 3:
                m76 m76Var = (m76) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                bvb bvbVar3 = (bvb) this.e;
                int i2 = m76Var.b;
                m76Var.c();
                if (!(tLObject2 instanceof mid)) {
                    if (bvbVar3 != null) {
                        m76.d().f0(bvbVar3, false);
                        return;
                    }
                    return;
                }
                mid midVar = (mid) tLObject2;
                rd7.w1(i2).o4(midVar.users, false);
                rd7.w1(i2).h4(midVar.chats, false);
                w8d b2 = rd7.w1(i2).b2(Long.valueOf(midVar.peer.user_id));
                if (b2 != null) {
                    b3g b3gVar = new b3g(b2);
                    b3gVar.s = j4;
                    b3gVar.k0 = str2;
                    b3gVar.l0 = z4;
                    b3gVar.j0 = true;
                    m76Var.v(b3gVar, false);
                    return;
                }
                return;
            case 4:
                rd7 rd7Var = (rd7) this.d;
                ohd ohdVar = (ohd) this.e;
                xj6 xj6Var = (xj6) this.f;
                long j5 = this.b;
                nd7 nd7Var = (nd7) this.h;
                boolean z5 = this.c;
                if (ohdVar == null) {
                    xj6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                nd7Var.a = ohdVar;
                rd7Var.getNotificationCenter().k(16, Long.valueOf(j5), ohdVar, Boolean.valueOf(z5));
                return;
            case 5:
                f98 f98Var = (f98) this.d;
                final rd7 rd7Var2 = (rd7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                rd7Var2.S1().l0(j6, z6, false);
                xy6 xy6Var = new xy6((byte) 10, (boolean) r5);
                final byte b3 = 0;
                xy6Var.b = new Runnable() { // from class: q78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        rd7 rd7Var3 = rd7Var2;
                        switch (b4) {
                            case 0:
                                rd7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                rd7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b4 = 1;
                xy6Var.c = new Runnable() { // from class: q78
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        boolean z7 = z6;
                        long j7 = j6;
                        rd7 rd7Var3 = rd7Var2;
                        switch (b42) {
                            case 0:
                                rd7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                rd7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                w31 V = new d41(f98Var.H0, f98Var.f0).V(Arrays.asList(tLObject3), !z6 ? pm.X2(md6.a0(null, null, 2131744141, wu2.m(10, str3, null))) : pm.X2(md6.a0(null, null, 2131744142, wu2.m(10, str3, null))), null, xy6Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                zs8 zs8Var = (zs8) this.d;
                long j7 = this.b;
                klb klbVar = (klb) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                dk3 dk3Var = (dk3) this.h;
                ProfileActivity profileActivity = zs8Var.b;
                hd2 hd2Var = new hd2(profileActivity.h1, -j7, klbVar, null, null, str4, 2, true, !z7, null);
                hd2Var.b1 = new u38(zs8Var, dk3Var, (byte) 5);
                profileActivity.presentFragment(hd2Var);
                return;
            case 7:
                bta btaVar = (bta) this.d;
                kxc kxcVar = (kxc) this.e;
                long j8 = this.b;
                h1d h1dVar = (h1d) this.f;
                boolean z8 = this.c;
                uy4 uy4Var = (uy4) this.h;
                ww7.e(btaVar.getContext(), btaVar.a, kxcVar, j8, h1dVar, !z8, btaVar.K0, new lqa(btaVar, uy4Var, b), uy4Var != null ? new d41(uy4Var.c, btaVar.K0) : btaVar.j(), new mqa(btaVar, uy4Var, b), new nqa(btaVar.D2, kxcVar, (byte) 1));
                return;
            case 8:
                nva nvaVar = (nva) this.d;
                xjf xjfVar = (xjf) this.e;
                cwc cwcVar = (cwc) this.f;
                long j9 = this.b;
                h1d h1dVar2 = (h1d) this.h;
                boolean z9 = this.c;
                if (nvaVar.e) {
                    nvaVar.E(cwcVar, j9, h1dVar2, z9, xjfVar);
                    return;
                } else {
                    nva.c("NO_BALANCE");
                    xjfVar.a(null);
                    return;
                }
            case 9:
                o3b o3bVar = (o3b) this.d;
                bvb bvbVar4 = (bvb) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                xjf xjfVar2 = (xjf) this.f;
                ave aveVar = (ave) this.h;
                if (bvbVar4 == null) {
                    xjfVar2.a(Boolean.TRUE);
                    return;
                }
                if (bvbVar4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        xjfVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        rd7 w1 = rd7.w1(o3bVar.a);
                        w1.I0().B(j10, new tbf((Object) o3bVar, (Object) xjfVar2, (Object) w1, j10, (byte) 9));
                        return;
                    }
                }
                if (bvbVar4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e R = LaunchActivity.R();
                    if (z10 && R != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, R.getContext());
                        alertDialog$Builder.a.V = md6.M0(2131748462, null);
                        alertDialog$Builder.a.X = md6.M0(2131748463, null);
                        b50.v(null, 2131747363, alertDialog$Builder, null);
                    }
                    xjfVar2.a(Boolean.FALSE);
                    return;
                }
                if (!bvbVar4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    d41 Y = d41.Y();
                    if (Y != null) {
                        Y.f0(bvbVar4, false);
                    }
                    xjfVar2.a(Boolean.FALSE);
                    return;
                }
                e R2 = LaunchActivity.R();
                if (z10 && R2 != null) {
                    R2.showDialog(new gn8(R2, 14, true));
                }
                xjfVar2.a(Boolean.FALSE);
                return;
            case 10:
                t5f t5fVar = (t5f) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                j50 j50Var = (j50) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        xj6 xj6Var2 = new xj6();
                        gnd gndVar = (gnd) tLObject4;
                        while (r5 < gndVar.messages.size()) {
                            xj6Var2.k(gndVar.messages.get(r5).id, gndVar.messages.get(r5));
                            r5++;
                        }
                        pm.h3(new qn1((Object) t5fVar, (Object) tLObject4, j11, (Object) gndVar, (Object) xj6Var2, (Object) j50Var, (byte) 7));
                        return;
                    }
                    xj6 xj6Var3 = new xj6();
                    qod qodVar = (qod) tLObject4;
                    ArrayList l = dp4.l(qodVar.dialogs);
                    for (int i3 = 0; i3 < qodVar.messages.size(); i3++) {
                        xj6Var3.k(qodVar.messages.get(i3).id, qodVar.messages.get(i3));
                    }
                    pm.h3(new br6(t5fVar, qodVar, j11, l, xj6Var3, hashSet, j50Var));
                    return;
                }
                return;
            default:
                fcf fcfVar = (fcf) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                ccf ccfVar = (ccf) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (fcfVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(ccfVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = (String) fcfVar.getMessagesController().r4.c3.g;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = ccfVar.e;
                    while (i < ccfVar.b.size()) {
                        String str7 = str6;
                        qaf.z0(((h1d) ccfVar.c.get(i)).text, null, str7, new mbf(fcfVar, (ujf) ccfVar.d.get(i), z12, ((Integer) ccfVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                ige igeVar = new ige();
                int i4 = igeVar.flags;
                if (z12) {
                    igeVar.flags = i4 | 2;
                    igeVar.text.addAll(ccfVar.c);
                } else {
                    igeVar.flags = i4 | 1;
                    igeVar.peer = fcfVar.getMessagesController().n1(j12);
                    igeVar.id = ccfVar.b;
                }
                if (fcfVar.x.contains(Long.valueOf(j12))) {
                    igeVar.ref = "news";
                }
                igeVar.to_lang = fcf.J(ccfVar.e);
                int sendRequest = fcfVar.getConnectionsManager().sendRequest(igeVar, new vt0((ih0) fcfVar, (Object) ccfVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (fcfVar) {
                    ccfVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ yt0(ey1 ey1Var, ou3 ou3Var, String str, dsb dsbVar, long j, boolean z) {
        this.a = (byte) 1;
        this.d = ey1Var;
        this.e = ou3Var;
        this.f = str;
        this.h = dsbVar;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ yt0(vb5 vb5Var, bf[] bfVarArr, boolean z, bvb bvbVar, long j, mke mkeVar) {
        this.a = (byte) 2;
        this.d = vb5Var;
        this.f = bfVarArr;
        this.c = z;
        this.e = bvbVar;
        this.b = j;
        this.h = mkeVar;
    }

    public /* synthetic */ yt0(m76 m76Var, TLObject tLObject, long j, String str, boolean z, bvb bvbVar) {
        this.a = (byte) 3;
        this.d = m76Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = bvbVar;
    }

    public /* synthetic */ yt0(f98 f98Var, rd7 rd7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = f98Var;
        this.e = rd7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ yt0(zs8 zs8Var, long j, klb klbVar, String str, boolean z, dk3 dk3Var) {
        this.a = (byte) 6;
        this.d = zs8Var;
        this.b = j;
        this.e = klbVar;
        this.f = str;
        this.c = z;
        this.h = dk3Var;
    }

    public /* synthetic */ yt0(du0 du0Var, bvb bvbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = du0Var;
        this.e = bvbVar;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ yt0(t5f t5fVar, TLObject tLObject, boolean z, long j, HashSet hashSet, j50 j50Var) {
        this.a = (byte) 10;
        this.d = t5fVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = j50Var;
    }

    public /* synthetic */ yt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ yt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
