// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ye2(c cVar, String str, yjf yjfVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = yjfVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        ra8 ra8Var = (ra8) this.b;
        zje zjeVar = (zje) this.c;
        dsd dsdVar = (dsd) obj;
        lc6 lc6Var = ra8Var.c0;
        int i = ra8Var.R;
        ra8Var.b0 = false;
        c2c c2cVar = ra8Var.S;
        if (c2cVar == null || c2cVar.id != zjeVar.call.id) {
            return;
        }
        if (dsdVar != null) {
            gg7.w1(i).o4(dsdVar.users, false);
            gg7.w1(i).h4(dsdVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= dsdVar.top_donors.size()) {
                    break;
                }
                if (!dsdVar.top_donors.get(i2).my) {
                    i2++;
                } else if (dsdVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = dsdVar.total_stars;
            boolean z2 = (j == ra8Var.U && ra8Var.W == z) ? false : true;
            ra8Var.U = j;
            ra8Var.a0 = dsdVar.top_donors;
            ra8Var.W = z;
            if (z2) {
                ra8Var.i();
            }
            ra8Var.s();
        }
        if (ra8Var.isAttachedToWindow()) {
            pm.r(lc6Var);
            pm.i3(lc6Var, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a26  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ogc ogcVar;
        zcd zcdVar;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        fid fidVar;
        s8d b2;
        s8d b22;
        iqb O0;
        iqb O02;
        long j2;
        j41 b0;
        int i;
        JSONArray jSONArray;
        nub nubVar;
        tyb tybVar;
        VoIPService sharedInstance;
        String str = "";
        long j3 = 0;
        boolean z2 = true;
        z2 = true;
        byte[] bArr = null;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                gf2 gf2Var = (gf2) this.b;
                e17 e17Var = (e17) this.c;
                xdd xddVar = (xdd) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    pm.h3(new sa2(e17Var, jxbVar, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(xddVar instanceof ydd)) {
                    if (xddVar instanceof zdd) {
                        pm.h3(new sa2(gf2Var, e17Var, (byte) 13));
                        return;
                    }
                    return;
                }
                ydd yddVar = (ydd) xddVar;
                wi7 messagesStorage = gf2Var.getMessagesStorage();
                ArrayList<dtb> arrayList2 = yddVar.themes;
                messagesStorage.getClass();
                messagesStorage.L(new zf7(messagesStorage, arrayList2, (byte) 10));
                gf2Var.getMessagesStorage().s1(yddVar.users, yddVar.chats, true, true);
                gf2Var.getMessagesController().o4(yddVar.users, false);
                gf2Var.getMessagesController().h4(yddVar.chats, false);
                ArrayList<dtb> arrayList3 = yddVar.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    dtb dtbVar = arrayList3.get(i3);
                    i3++;
                    dtb dtbVar2 = dtbVar;
                    if (dtbVar2 instanceof ftb) {
                        arrayList.add((ftb) dtbVar2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    e14 e14Var = new e14(gf2Var.currentAccount, (ftb) arrayList.get(i4));
                    e14Var.q(0, null);
                    e14Var.q(1, null);
                    e14Var.o(0, null);
                    e14Var.o(1, null);
                    arrayList4.add(e14Var);
                }
                pm.h3(new vd7((Object) gf2Var, (Object) yddVar, (Object) arrayList4, (Object) arrayList, (Object) e17Var, (byte) 24));
                return;
            case 1:
                oc ocVar = (oc) this.b;
                x0 x0Var = (x0) this.c;
                agd agdVar = (agd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (agdVar != null) {
                    ocVar.a(agdVar);
                } else {
                    ocVar.getClass();
                }
                x0Var.a(jxbVar2);
                return;
            case 2:
                dd ddVar = (dd) this.b;
                String str2 = (String) this.c;
                ufd ufdVar = (ufd) obj;
                zc zcVar = ddVar.H;
                ArrayList arrayList5 = ddVar.Q;
                ArrayList arrayList6 = ddVar.J;
                if (TextUtils.equals(str2, ddVar.K)) {
                    ddVar.O = -1;
                    ddVar.N = false;
                    if (ufdVar != null) {
                        arrayList6.addAll(ufdVar.models);
                        String str3 = ufdVar.next_offset;
                        ddVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !ufdVar.models.isEmpty()) {
                            z2 = false;
                        }
                        ddVar.M = z2;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            ddVar.R = ddVar.L;
                            ddVar.S = ddVar.M;
                        }
                    } else {
                        ddVar.M = true;
                    }
                    zcVar.c();
                    pm.h3(new b1(zcVar, (byte) 9));
                    return;
                }
                return;
            case 3:
                se7 se7Var = (se7) this.b;
                ru ruVar = (ru) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        se7Var.a(Boolean.TRUE);
                    }
                    ruVar.run();
                    return;
                }
                return;
            case 4:
                rp0 rp0Var = (rp0) this.b;
                byc bycVar = (byc) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                rp0Var.k2.a.setLoading(false);
                if (rp0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    m56 m56Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                rp0Var.dismiss();
                                j41.b0(T).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, str4)).j();
                                return;
                            }
                            return;
                        }
                        rp0Var.dismiss();
                        wu1 ra = wu1.ra(-rp0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new e20(ra, bycVar, (byte) 15));
                        if (m56Var != null) {
                            m56Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((tjf) this.b).a((Boolean) obj, (yk0) obj2, (zk0) this.c);
                return;
            case 6:
                ((wu1) this.b).E9((z77) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                wu1 wu1Var = (wu1) this.b;
                p pVar = (p) this.c;
                tpd tpdVar = (tpd) obj;
                wu1Var.c6 = 0;
                if (tpdVar != null) {
                    wu1Var.getMessagesController().o4(tpdVar.users, false);
                    wu1Var.getMessagesController().h4(tpdVar.chats, false);
                    mfc mfcVar = tpdVar.media;
                    if (mfcVar instanceof ogc) {
                        ogcVar = (ogc) mfcVar;
                        if (ogcVar != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        tcd tcdVar = ogcVar.webpage;
                        if (tcdVar == null || !"telegram_story".equals(tcdVar.type)) {
                            pVar.a(Boolean.valueOf(ogcVar.webpage != null), ogcVar.webpage);
                            return;
                        }
                        if (ogcVar.webpage.attributes != null) {
                            for (int i5 = 0; i5 < ogcVar.webpage.attributes.size(); i5++) {
                                if (ogcVar.webpage.attributes.get(i5) instanceof zcd) {
                                    zcdVar = (zcd) ogcVar.webpage.attributes.get(i5);
                                    if (zcdVar != null) {
                                        pVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (zcdVar.storyItem != null) {
                                        pVar.a(Boolean.TRUE, ogcVar.webpage);
                                        return;
                                    } else {
                                        wu1Var.getMessagesStorage().a.b(new wo1(wu1Var, ogcVar, zcdVar, pVar, (byte) 2));
                                        return;
                                    }
                                }
                            }
                        }
                        zcdVar = null;
                        if (zcdVar != null) {
                        }
                    }
                }
                ogcVar = null;
                if (ogcVar != null) {
                }
                break;
            case 8:
                iu1 iu1Var = (iu1) this.b;
                hc2 hc2Var = (hc2) this.c;
                ghd ghdVar = (ghd) obj;
                wu1 wu1Var2 = iu1Var.a;
                if (ghdVar != null) {
                    wu1Var2.getMessagesController().o4(ghdVar.users, false);
                    wu1Var2.getMessagesController().h4(ghdVar.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = ghdVar.participant;
                    if (channelParticipant != null) {
                        iu1Var.d(hc2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.C6 = -1;
                if (chatActivityEnterView.D6) {
                    ux1 ux1Var = chatActivityEnterView.I0;
                    Editable text = ux1Var != null ? ux1Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    ux1 ux1Var2 = chatActivityEnterView.I0;
                    Editable text2 = ux1Var2.getText();
                    chatActivityEnterView.D0();
                    Layout layout = ux1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = en2.h(chatActivityEnterView.M0(ave.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), ux1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = ux1Var2.getScrollY();
                        int max = Math.max(1, (ux1Var2.getHeight() - ux1Var2.getTotalPaddingTop()) - ux1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        pp3 pp3Var = chatActivityEnterView.B6;
                        float f2 = pp3Var.E;
                        z = pp3Var.b(((scrollY * 0.9f) - f2) - pm.M(4.0f), os2.i(max2, 0.9f, width, f2) + pm.M(4.0f), chatActivityEnterView.M0(ave.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = pp3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            ux1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(ux1Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                ma2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new bp3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new o11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                ma2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                pp3 pp3Var2 = chatActivityEnterView.B6;
                                long j4 = pp3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + pp3Var2.a;
                                pp3Var2.H = new jv1(chatActivityEnterView, (byte) 26);
                                ux1Var2.invalidate();
                                pm.i3(new jv1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            pm.i3(new jv1(chatActivityEnterView, (byte) 18), Math.max(0L, j - 260));
                            ex1 ex1Var = new ex1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = ex1Var;
                            pm.i3(ex1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    ux1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    pm.i3(new jv1(chatActivityEnterView, (byte) 18), Math.max(0L, j - 260));
                    ex1 ex1Var2 = new ex1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = ex1Var2;
                    pm.i3(ex1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                s12 s12Var = (s12) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                s12Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(rf6.M0(2131747260, null));
                    c8Var.setSubtext(rf6.G((int) l.longValue(), "Stars", new Object[0]));
                    s12Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(rf6.M0(2131747262, null));
                    c8Var.setSubtext(null);
                    s12Var.p1.t(0L);
                    return;
                }
            case 11:
                ((i72) this.b).j0((om8) ((jm8) this.c), true);
                return;
            case 12:
                bm3 bm3Var = (bm3) this.b;
                o5e o5eVar = (o5e) this.c;
                fid fidVar2 = (fid) obj;
                ArrayList arrayList7 = bm3Var.Y;
                ArrayList arrayList8 = bm3Var.X;
                int i6 = bm3Var.T;
                if (!TextUtils.equals(o5eVar.q, bm3Var.k0) || TextUtils.isEmpty(bm3Var.k0)) {
                    return;
                }
                bm3Var.g0 = false;
                if (fidVar2 != null) {
                    wi7.c0(i6).s1(fidVar2.users, fidVar2.chats, true, true);
                    gg7.w1(i6).o4(fidVar2.users, false);
                    gg7.w1(i6).h4(fidVar2.chats, false);
                    fidVar = fidVar2;
                } else {
                    fidVar = null;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (fidVar != null) {
                    ArrayList<bnc> arrayList9 = fidVar.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        bnc bncVar = arrayList9.get(i7);
                        i7++;
                        bnc bncVar2 = bncVar;
                        if ((bncVar2 instanceof wnc) && (b22 = gg7.w1(i6).b2(Long.valueOf(bncVar2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
                        }
                    }
                }
                arrayList7.clear();
                if (fidVar != null) {
                    ArrayList<bnc> arrayList10 = fidVar.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        bnc bncVar3 = arrayList10.get(i8);
                        i8++;
                        bnc bncVar4 = bncVar3;
                        if ((bncVar4 instanceof wnc) && (b2 = gg7.w1(i6).b2(Long.valueOf(bncVar4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                rb9 rb9Var = bm3Var.d;
                if (rb9Var != null) {
                    rb9Var.B0(0);
                }
                bm3Var.O(true);
                return;
            case 13:
                g1a g1aVar = (g1a) this.b;
                o5e o5eVar2 = (o5e) this.c;
                fid fidVar3 = (fid) obj;
                ArrayList arrayList11 = g1aVar.Y;
                ArrayList arrayList12 = g1aVar.X;
                ArrayList arrayList13 = g1aVar.W;
                int i9 = g1aVar.T;
                if (!TextUtils.equals(o5eVar2.q, g1aVar.h0) || TextUtils.isEmpty(g1aVar.h0)) {
                    return;
                }
                g1aVar.d0 = false;
                if (fidVar3 != null) {
                    wi7.c0(i9).s1(fidVar3.users, fidVar3.chats, true, true);
                    gg7.w1(i9).o4(fidVar3.users, false);
                    gg7.w1(i9).h4(fidVar3.chats, false);
                } else {
                    fidVar3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (fidVar3 != null) {
                    ArrayList<bnc> arrayList14 = fidVar3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        bnc bncVar5 = arrayList14.get(i10);
                        i10++;
                        bnc bncVar6 = bncVar5;
                        long j5 = j3;
                        if ((bncVar6 instanceof snc) && (O02 = gg7.w1(i9).O0(Long.valueOf(bncVar6.channel_id))) != null && gd2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = g1aVar.h0.toLowerCase();
                String N3 = pm.N3(lowerCase);
                HashMap hashMap = gg7.w1(i9).W4;
                hf7 hf7Var = hashMap == null ? null : (hf7) hashMap.get(Long.valueOf(j6));
                if (hf7Var != null) {
                    ArrayList arrayList15 = hf7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof iqb) {
                                iqb iqbVar = (iqb) tLObject;
                                if (gd2.V(iqbVar)) {
                                    iqb O03 = gg7.w1(i9).O0(Long.valueOf(iqbVar.id));
                                    if (gd2.r0(iqbVar) && (O03 == null || gd2.r0(O03))) {
                                        String lowerCase2 = iqbVar.title.toLowerCase();
                                        String N32 = pm.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || dd8.t(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                            if (!hashSet2.contains(Long.valueOf(iqbVar.id))) {
                                                hashSet2.add(Long.valueOf(iqbVar.id));
                                                arrayList12.add(iqbVar);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (fidVar3 != null) {
                    ArrayList<bnc> arrayList16 = fidVar3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        bnc bncVar7 = arrayList16.get(i12);
                        i12++;
                        bnc bncVar8 = bncVar7;
                        if ((bncVar8 instanceof snc) && (O0 = gg7.w1(i9).O0(Long.valueOf(bncVar8.channel_id))) != null && gd2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                g1aVar.O(true);
                return;
            case 14:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                egd egdVar = (egd) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (egdVar == null || jxbVar3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(jxbVar3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(egdVar);
                    return;
                }
            case 15:
                ry4 ry4Var = (ry4) this.b;
                rjf rjfVar = (rjf) this.c;
                zqd zqdVar = (zqd) obj;
                jxb jxbVar4 = (jxb) obj2;
                LongSparseArray longSparseArray = ry4Var.e;
                if (zqdVar != null) {
                    ry4Var.getMessagesController().o4(zqdVar.users, false);
                    ry4Var.getMessagesController().h4(zqdVar.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(zqdVar.gift.id, Boolean.FALSE)).booleanValue();
                    fwc fwcVar = zqdVar.gift;
                    if (!booleanValue) {
                        longSparseArray.put(fwcVar.id, Boolean.TRUE);
                        ry4Var.j(zqdVar.gift.id, new qv0((Object) ry4Var, (Object) zqdVar, (Object) rjfVar, (Object) jxbVar4, (byte) 9));
                        return;
                    }
                    ry4Var.f(fwcVar.id, zqdVar);
                }
                rjfVar.a(zqdVar, jxbVar4);
                return;
            case 16:
                k61 k61Var = (k61) this.b;
                e eVar = (e) this.c;
                eyc eycVar = (eyc) obj;
                jxb jxbVar5 = (jxb) obj2;
                k61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (jxbVar5 != null) {
                    j41.c0(jxbVar5);
                    return;
                }
                if (eycVar != null) {
                    if (!eycVar.withdrawal_enabled) {
                        b0 = j41.b0(eVar);
                        i = 2131749163;
                        os2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    xxc xxcVar = eycVar.available_balance;
                    if (xxcVar != null) {
                        j2 = Math.max(0L, xxcVar.amount);
                        if (j2 <= 0) {
                            q65.g(eVar, j2, null);
                            return;
                        }
                        b0 = j41.b0(eVar);
                        i = 2131749161;
                        os2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                yjf yjfVar = (yjf) this.c;
                otd otdVar = (otd) obj;
                if (otdVar != null) {
                    try {
                        JSONObject c = l8i.c(otdVar.response.data);
                        if (c.has("stack")) {
                            jSONArray = c.getJSONArray("stack");
                            if (c.has("exit_code") && c.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + c.getInt("exit_code"));
                            }
                        } else {
                            JSONObject jSONObject = c.getJSONObject("result");
                            if (jSONObject.has("exit_code") && jSONObject.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject.getInt("exit_code"));
                            }
                            jSONArray = jSONObject.getJSONArray("stack");
                        }
                        if (jSONArray.get(0) instanceof JSONArray) {
                            str = jSONArray.getJSONArray(0).getString(1);
                        } else if (jSONArray.get(0) instanceof JSONObject) {
                            str = jSONArray.getJSONObject(0).getString("value");
                        }
                        if (str.startsWith("0x")) {
                            bArr = Utilities.w(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.p("failed to get public key of " + str6, e);
                    }
                }
                yjfVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                d2g d2gVar = (d2g) this.c;
                v75 v75Var = (v75) obj;
                String str7 = (String) obj2;
                if (v75Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    d2gVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                v75 b = v75Var.b();
                mw1 mw1Var = new mw1(b, d2gVar, (byte) 28);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new vne(), new mc(objArr == true ? 1 : 0), new tv0((Object) cVar, (Object) mw1Var, (Object) b, (Object) WalletEngine2.secretPhraseToPublicKey(b), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    mw1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                e2g e2gVar = (e2g) this.c;
                v75 v75Var2 = (v75) obj;
                String str8 = (String) obj2;
                if (v75Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    e2gVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                y7d y7dVar = cVar2.f;
                if (y7dVar != null && y7dVar.available) {
                    TextUtils.isEmpty(y7dVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(v75Var2, null, new b75(cVar2, e2gVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                mw1 mw1Var2 = (mw1) this.c;
                acd acdVar = (acd) obj;
                jxb jxbVar6 = (jxb) obj2;
                if (jxbVar6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(acdVar);
                    mw1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + jxbVar6.code + " error=" + jxbVar6.text);
                String str9 = jxbVar6.text;
                mw1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                l75 l75Var = (l75) this.b;
                rjf rjfVar2 = (rjf) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (l75Var.a) {
                    return;
                }
                rjfVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                xr0 xr0Var = (xr0) this.c;
                otd otdVar2 = (otd) obj;
                if (((jxb) obj2) == null && otdVar2 != null && (nubVar = otdVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = l8i.c(nubVar.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(0);
                            if (str11.equals(jSONObject2.optString("domain"))) {
                                String optString = jSONObject2.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    bArr = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        qe4.g(e3, true);
                    }
                }
                xr0Var.a(bArr);
                return;
            case 23:
                v7c[] v7cVarArr = (v7c[]) this.b;
                o95 o95Var = (o95) this.c;
                v7c v7cVar = (v7c) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    v7cVarArr[0] = v7cVar;
                }
                o95Var.a(str12);
                return;
            case 24:
                ((v75) this.b).close();
                pm.h3(new ih4(this.c, obj, obj2, (byte) 16));
                return;
            case 25:
                ((v75) this.b).close();
                ((g95) this.c).a((x95) obj, (String) obj2);
                return;
            case 26:
                rd5 rd5Var = (rd5) this.b;
                ed2 ed2Var = (ed2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                ed2 ed2Var2 = rd5Var.S2;
                if (ed2Var2 == null || (tybVar = ed2Var2.b) == null) {
                    return;
                }
                String str13 = tybVar.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    rd5Var.S2.a(longValue);
                    dke dkeVar = new dke();
                    d2c d2cVar = new d2c();
                    dkeVar.call = d2cVar;
                    tyb tybVar2 = rd5Var.S2.b;
                    d2cVar.id = tybVar2.id;
                    d2cVar.access_hash = tybVar2.access_hash;
                    gg7 w1 = gg7.w1(rd5Var.a);
                    dkeVar.user_id = w1.u1(w1.b2(l2));
                    dkeVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(dkeVar, new gt0(rd5Var, longValue, hashSet4, atomicInteger, size7, ed2Var, str13));
                }
                rd5Var.y0(true);
                if (!bool3.booleanValue() || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1) {
                    return;
                }
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.setMicMute(false, false, true);
                sharedInstance.switchToSpeaker();
                rd5Var.H1(true, true);
                return;
            case 27:
                p96 p96Var = (p96) this.b;
                fee feeVar = (fee) this.c;
                o8d o8dVar = (o8d) obj;
                jxb jxbVar7 = (jxb) obj2;
                p96Var.c();
                if (jxbVar7 == null) {
                    gw7.b(p96Var.d, p96Var.b, feeVar, o8dVar, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(jxbVar7.text)) {
                    p96.d().I(R.raw.error, rf6.M0(2131753083, null), rf6.M0(2131753084, null)).j();
                    return;
                } else {
                    p96.d().f0(jxbVar7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                gg7 gg7Var = (gg7) this.b;
                rjf rjfVar3 = (rjf) this.c;
                vld vldVar = (vld) obj;
                Object obj4 = (jxb) obj2;
                if (vldVar == null) {
                    rjfVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(vldVar.chats.size());
                gg7Var.h4(vldVar.chats, true);
                ArrayList<iqb> arrayList18 = vldVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    iqb iqbVar2 = arrayList18.get(i2);
                    i2++;
                    iqb iqbVar3 = iqbVar2;
                    if (iqbVar3.creator && !gd2.p0(iqbVar3) && !gd2.Y(iqbVar3)) {
                        arrayList17.add(iqbVar3);
                    }
                }
                rjfVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ ye2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
