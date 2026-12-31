// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vb7(w47 w47Var, String str, jxb jxbVar, TLObject tLObject, gg7 gg7Var, wi7 wi7Var) {
        this.a = (byte) 21;
        this.c = w47Var;
        this.h = str;
        this.d = jxbVar;
        this.e = tLObject;
        this.b = gg7Var;
        this.f = wi7Var;
    }

    private final void a() {
        xr7 xr7Var = (xr7) this.b;
        tr7 tr7Var = (tr7) this.c;
        TLObject tLObject = (TLObject) this.d;
        jxb jxbVar = (jxb) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        xr7Var.g.remove(tr7Var);
        if (tr7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof qpd ? ((qpd) tLObject).result : null;
        if (jxbVar != null) {
            dd8.q(jxbVar.text, new StringBuilder("news translate: "));
            String str2 = jxbVar.text;
            if (str2 != null && (str2.contains("QUOTA") || jxbVar.text.contains("PREMIUM") || jxbVar.text.contains("FLOOD"))) {
                xr7Var.l = true;
            }
        }
        byte b = 0;
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = tr7Var.b[i];
            if (tr7Var.c.contains(str3)) {
                fac facVar = (fac) arrayList.get(i);
                xr7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, facVar.message)) {
                    xr7Var.f.add(str3);
                } else {
                    facVar.translatedText = tL_textWithEntities;
                    facVar.translatedToLanguage = str;
                    vr7 b2 = vr7.b(xr7Var.a);
                    String str4 = (String) xr7Var.c.get(xr7.g(facVar));
                    b2.getClass();
                    wr7 wr7Var = new wr7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    wr7Var.a = str4;
                    wr7Var.b = tL_textWithEntities;
                    b2.b.put(str3, wr7Var);
                    ur7 ur7Var = b2.f;
                    if (ur7Var != null) {
                        pm.r(ur7Var);
                    }
                    ur7 ur7Var2 = new ur7(b2, b);
                    b2.f = ur7Var2;
                    pm.i3(ur7Var2, 2000L);
                }
                xr7Var.b.a(facVar);
            }
            i++;
        }
    }

    private final void b() {
        ((x68) this.b).G1((jxb) this.c, (String) this.h, (a01) this.d, (TLObject) this.e, (gyd) this.f);
    }

    private final void c() {
        yf9 yf9Var;
        yf9 yf9Var2;
        k61 k61Var;
        bg9 bg9Var = (bg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        jxb jxbVar = (jxb) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        tr1 tr1Var = bg9Var.k1;
        if ((tr1Var.getCurrentView() instanceof ag9) && (k61Var = ((ag9) tr1Var.getCurrentView()).s) != null) {
            k61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (jxbVar != null) {
                if (!bg9Var.n1 && "MESSAGE_ID_REQUIRED".equals(jxbVar.text)) {
                    long j = bg9Var.s1;
                    String charSequence2 = charSequence.toString();
                    int i = wu1.Yd;
                    e T = LaunchActivity.T();
                    if (T != null) {
                        Bundle bundle = new Bundle();
                        if (nth.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        T.presentFragment(new wu1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(jxbVar.text)) {
                    yf9 yf9Var3 = bg9Var.t1;
                    if (yf9Var3 != null) {
                        yf9Var3.k();
                    }
                } else if ("AD_EXPIRED".equals(jxbVar.text) && (yf9Var = bg9Var.t1) != null) {
                    yf9Var.f();
                }
                bg9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof nhd;
        if (!z && !(tLObject instanceof lrc) && !(tLObject instanceof krc)) {
            if (tLObject instanceof mhd) {
                gg7.w1(bg9Var.a).o0(false);
                yf9 yf9Var4 = bg9Var.t1;
                if (yf9Var4 != null) {
                    yf9Var4.i();
                    bg9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof ohd) || (tLObject instanceof mrc)) && (yf9Var2 = bg9Var.t1) != null) {
                yf9Var2.f();
                bg9Var.dismiss();
                return;
            }
            return;
        }
        tr1Var.C(tr1Var.b + 1);
        ag9 ag9Var = (ag9) tr1Var.getViewPages()[1];
        if (ag9Var != null) {
            pgf pgfVar = ag9Var.f;
            if (tLObject instanceof lrc) {
                ag9Var.b = null;
                ag9Var.c = (lrc) tLObject;
                ag9Var.d = null;
                pgfVar.j3.O(false);
            } else if (tLObject instanceof krc) {
                ag9Var.b((krc) tLObject);
            } else if (z) {
                ag9Var.b = (nhd) tLObject;
                ag9Var.c = null;
                ag9Var.d = null;
                pgfVar.j3.O(false);
            }
            if (charSequence != null) {
                xp0 xp0Var = ag9Var.h;
                ((TextView) xp0Var.b).setText(charSequence);
                ((TextView) xp0Var.b).getText();
                xp0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_31));
                if (pgfVar != null) {
                    pgfVar.j3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x07ea, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0823, code lost:
    
        if (r9.creator != false) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x081f, code lost:
    
        if ((r11 instanceof osb) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x028e -> B:79:0x0291). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yue yueVar;
        HashMap<String, String> hashMap;
        String str;
        rsb rsbVar;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 29;
        byte b3 = 2;
        Uri uri = null;
        r14 = null;
        s8d s8dVar = null;
        r14 = null;
        r14 = null;
        Uri uri2 = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 1;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.b;
                ibd ibdVar = (ibd) this.c;
                kbd kbdVar = (kbd) this.d;
                vue vueVar = (vue) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (gg7Var.O2 == null || gg7Var.P2.s == null || ibdVar == null) {
                    return;
                }
                ibdVar.settings = kbdVar;
                ibdVar.flags |= 4;
                vueVar.c = ibdVar.slug;
                zue zueVar = vueVar.p;
                if (zueVar != null && ((yueVar = vueVar.q) != null ? yueVar.y == vueVar : zueVar.m0 == vueVar)) {
                    vueVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ibdVar);
                gg7Var.getMessagesStorage().v1(2, arrayList);
                TLRPC.PhotoSize y = le4.y(ibdVar.document.thumbs, ws7.q5, false, null, false);
                if (y != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(y.location.volume_id);
                    sb.append("_");
                    sq5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", loa.l(sb, y.location.local_id, "@100_100"), tq5.d(y, ibdVar.document));
                }
                ws7.e().k(ws7.o4, ibdVar.slug);
                ArrayList arrayList2 = gg7Var.P2.s;
                if (arrayList2 == null || vueVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(gf2.e(gg7Var.currentAccount).s(vueVar.n, str2, vueVar, null, null)));
                return;
            case 1:
                hba hbaVar = (hba) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                hbaVar.getMessagesController().o4(arrayList3, true);
                hbaVar.getMessagesController().h4(arrayList4, true);
                hbaVar.getMessagesController().l4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    z77 z77Var = new z77(hbaVar.currentAccount, (fac) arrayList6.get(i), false, z4);
                    long h1 = z77Var.h1();
                    if (h1 != 0 && (hashMap = z77Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((fac) arrayList6.get(i + 1)).grouped_id != h1)) {
                        z77Var.k.params.put("final", "1");
                    }
                    hbaVar.j0(0L, z77Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        z77 z77Var2 = new z77(hbaVar.currentAccount, (fac) arrayList7.get(i2), false, true);
                        z77Var2.r1 = true;
                        hbaVar.j0(0L, z77Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((wj0) this.b).l((Activity) this.c, (l5) this.d, (h7c) this.e, (List) this.f, (ctg) this.h, true);
                return;
            case 3:
                ww0 ww0Var = (ww0) this.b;
                File file2 = (File) this.f;
                bf bfVar = (bf) this.c;
                String str3 = (String) this.h;
                String str4 = (String) this.d;
                String str5 = (String) this.e;
                if (file2 == null) {
                    bfVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new ft6((Object) file2, (Object) iArr, (Object) new yd7((Object) ww0Var, (Object) iArr, (Object) file2, (Object) bfVar, (Object) str3, (Object) str4, (Object) str5, (byte) 4), (byte) 28));
                    return;
                }
            case 4:
                ww0 ww0Var2 = (ww0) this.b;
                TLObject tLObject = (TLObject) this.c;
                fee feeVar = (fee) this.d;
                String str6 = (String) this.h;
                jxb jxbVar = (jxb) this.e;
                String str7 = (String) this.f;
                wue wueVar = ww0Var2.e;
                if (tLObject == null) {
                    if (jxbVar != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                            new j41(ww0Var2, wueVar).I(R.raw.error, rf6.M0(2131753083, null), pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131753085, str7))).j();
                            return;
                        } else {
                            new j41(ww0Var2, wueVar).f0(jxbVar, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof r8d) {
                    gw7.b(false, ww0Var2.Q, feeVar, (r8d) tLObject, null, null, null, false, ww0Var2);
                    return;
                } else if (tLObject instanceof p8d) {
                    gw7.b(false, ww0Var2.Q, feeVar, (p8d) tLObject, null, null, null, false, ww0Var2);
                    return;
                } else {
                    if (tLObject instanceof q8d) {
                        sk.m0(ww0Var2.getContext(), str6, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                aa6 aa6Var = (aa6) this.e;
                sy0 sy0Var = (sy0) this.f;
                wue wueVar2 = (wue) this.h;
                if (tLObject2 instanceof bsd) {
                    String str8 = ((bsd) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new w91(frameLayout, atomicBoolean, aa6Var, str9, (byte) 0));
                    duration.addListener(new k8(atomicBoolean, aa6Var, str9));
                    duration.start();
                    new j41(sy0Var.H, wueVar2).I(R.raw.linkbroken, rf6.M0(2131749117, null), rf6.M0(2131749118, null)).j();
                    return;
                }
                return;
            case 6:
                vg1 vg1Var = (vg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                hg1 hg1Var = (hg1) this.h;
                iqb iqbVar = vg1Var.f;
                vg1Var.d0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof wnc) {
                        if (gd2.T(iqbVar)) {
                            gg7 messagesController = vg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            bm6 bm6Var = (bm6) messagesController.v1.f(iqbVar.id);
                            TLRPC.ChannelParticipant channelParticipant2 = bm6Var == null ? null : (TLRPC.ChannelParticipant) bm6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            lqb P0 = vg1Var.getMessagesController().P0(iqbVar.id);
                            if (P0 != null && (rsbVar = P0.participants) != null) {
                                int size2 = rsbVar.participants.size();
                                while (true) {
                                    if (b5 < size2) {
                                        ksb ksbVar = P0.participants.participants.get(b5);
                                        if (ksbVar.user_id == channelParticipant.peer.user_id) {
                                            if (!(ksbVar instanceof msb)) {
                                                break;
                                            }
                                        } else {
                                            b5++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (gd2.x(iqbVar, channelParticipant, 6) || gd2.x(iqbVar, channelParticipant, 7)) {
                        str = null;
                        c50.t(null, 2131745591, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    c50.t(str, 2131753683, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                hg1Var.run();
                return;
            case 7:
                wu1 wu1Var = (wu1) this.b;
                tq1 tq1Var = (tq1) this.c;
                hc2 hc2Var = (hc2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                tq1Var.c(false);
                wx5 L = wx5.L(wu1Var, hc2Var);
                ny9 ny9Var = new ny9(wu1Var.getParentActivity(), wu1Var.Na);
                L.p = new wm1(ny9Var, b5);
                L.b(R.drawable.msg_copy, rf6.M0(2131751689, null), new wn1(wu1Var, ny9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof xpd) {
                    xpd xpdVar = (xpd) tLObject3;
                    ArrayList<clb> arrayList11 = xpdVar.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        clb clbVar = arrayList11.get(i3);
                        i3++;
                        clb clbVar2 = clbVar;
                        L.b(R.drawable.msg_payment_card, clbVar2.name, new xi1(wu1Var, clbVar2, (byte) 10), false);
                    }
                    if (!TextUtils.isEmpty(xpdVar.title)) {
                        L.k();
                        L.p(13, pm.M(200.0f), xpdVar.title);
                    }
                }
                ny9Var.e(L);
                ny9Var.f(hc2Var, characterStyle, null, false);
                wu1Var.showDialog(ny9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                lwf lwfVar = (lwf) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                fy1 fy1Var = (fy1) this.e;
                RectF rectF = (RectF) this.f;
                qwf qwfVar = (qwf) this.h;
                cVar.getClass();
                lwfVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fy1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                fy1Var.setLayoutParams(layoutParams);
                fy1Var.post(new vd7((Object) cVar, (Object) frameLayout2, (Object) fy1Var, (Object) qwfVar, (Object) lwfVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                oh2 oh2Var = (oh2) this.d;
                i9f i9fVar = (i9f) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                io3[] io3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.O((io3) oh2Var.b)) {
                        DictationAsr.h0(jArr);
                        i9fVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.N((io3) oh2Var.b)) {
                            DictationAsr.t0(runnableArr[0]);
                            runnableArr[0] = null;
                            i9fVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                ArrayList arrayList12 = (ArrayList) this.b;
                hab habVar = (hab) this.c;
                oh2 oh2Var2 = (oh2) this.d;
                go3 go3Var = (go3) this.e;
                x9b x9bVar = (x9b) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                try {
                    DictationAsr.I0(arrayList12, habVar, oh2Var2, go3Var, x9bVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    qe4.e("Dictation: tinyasr: transcription failed", th);
                    if (habVar != null) {
                        habVar.close();
                    }
                    pm.h3(new jf3(zArr2, x9bVar, (byte) 15));
                    return;
                }
            case 11:
                final d25 d25Var = (d25) this.b;
                bf bfVar2 = (bf) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ua7 ua7Var = (ua7) this.e;
                final yjf yjfVar = (yjf) this.f;
                jxb jxbVar2 = (jxb) this.h;
                bfVar2.dismiss();
                if (tLObject4 instanceof aqd) {
                    ua7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof zpd)) {
                    if (jxbVar2 != null) {
                        new j41(d25Var.c, d25Var.K0).f0(jxbVar2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d25Var.K0, d25Var.getContext());
                alertDialog$Builder.a.V = rf6.M0(2131749614, null);
                alertDialog$Builder.a.X = z77.i0(((zpd) tLObject4).reason, false);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                final bf o = alertDialog$Builder.o();
                final bx3 bx3Var = o.n;
                if (bx3Var != null) {
                    bx3Var.setOnLinkPressListener(new z96() { // from class: n15
                        @Override // z96
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            yjf yjfVar2 = yjfVar;
                            if (yjfVar2 != null) {
                                yjfVar2.a(Boolean.FALSE);
                            }
                            d25.this.dismiss();
                            clickableSpan.onClick(bx3Var);
                        }
                    });
                    return;
                }
                return;
            case 12:
                h85 h85Var = (h85) this.b;
                TLMethod tLMethod = (TLMethod) this.c;
                f85 f85Var = (f85) this.d;
                c85 c85Var = (c85) this.e;
                e85 e85Var = (e85) this.f;
                r3g r3gVar = (r3g) this.h;
                h85Var.u = null;
                h85Var.n(tLMethod, false, f85Var, c85Var, e85Var, r3gVar);
                return;
            case 13:
                aa5 aa5Var = (aa5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                i75 i75Var = (i75) this.d;
                u1d u1dVar = (u1d) this.e;
                r7g r7gVar = (r7g) this.f;
                org.telegram.ui.Wallet.c cVar2 = aa5Var.b;
                if (!TextUtils.equals(str12, cVar2.A()) || !Arrays.equals(bArr, cVar2.G())) {
                    i75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                goe goeVar = new goe();
                goeVar.session_id = u1dVar.id;
                goeVar.body = (byte[]) r7gVar.c;
                aa5Var.f.sendRequestTyped(goeVar, new mc(b5), new tw4(i75Var, b));
                return;
            case 14:
                aa5 aa5Var2 = (aa5) this.b;
                String str13 = (String) this.h;
                yjf yjfVar2 = (yjf) this.c;
                x95 x95Var = (x95) this.d;
                v75 v75Var = (v75) this.e;
                coe coeVar = (coe) this.f;
                if (str13 != null) {
                    yjfVar2.a(str13);
                    return;
                } else if (!aa5Var2.A(x95Var) || aa5Var2.i(x95Var)) {
                    yjfVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    aa5Var2.f.sendRequestTyped(coeVar, new mc(b5), new bn1(aa5Var2, yjfVar2, x95Var, v75Var, coeVar, (byte) 5));
                    return;
                }
            case 15:
                aa5 aa5Var3 = (aa5) this.b;
                x95 x95Var2 = (x95) this.c;
                v75 v75Var2 = (v75) this.d;
                i75 i75Var2 = (i75) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!aa5Var3.A(x95Var2) || aa5Var3.i(x95Var2)) {
                    aa5Var3.y(x95Var2, v75Var2, null, 0, "Request expired or wallet changed", i75Var2);
                    return;
                } else {
                    aa5Var3.y(x95Var2, v75Var2, jSONObject, jSONObject != null ? -1 : 0, str14, i75Var2);
                    return;
                }
            case 16:
                aa5 aa5Var4 = (aa5) this.b;
                String str15 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                r7g r7gVar2 = (r7g) this.d;
                byte[] bArr3 = (byte[]) r7gVar2.b;
                ye2 ye2Var = (ye2) this.e;
                u1d u1dVar2 = (u1d) this.f;
                org.telegram.ui.Wallet.c cVar3 = aa5Var4.b;
                if (!TextUtils.equals(str15, cVar3.A()) || !Arrays.equals(bArr2, cVar3.G())) {
                    Arrays.fill(bArr3, (byte) 0);
                    ye2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                v7c v7cVar = new v7c();
                v7cVar.session_id = u1dVar2.id;
                v7cVar.challenge_answer = bArr3;
                v7cVar.body = (byte[]) r7gVar2.c;
                v7cVar.proof = (ybd) r7gVar2.d;
                ye2Var.a(v7cVar, null);
                return;
            case 17:
                na5 na5Var = (na5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                wo1 wo1Var = (wo1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                z95 z95Var = (z95) this.h;
                if (na5Var.e || na5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new je6(pm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(rf6.V(null, null, 2131742525, spannableStringBuilder));
                wo1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(z95Var, new a95(na5Var, iArr2, cVar4, textView, z95Var, wo1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(rf6.M0(2131742309, null));
                wo1Var.run();
                return;
            case 18:
                wg6 wg6Var = (wg6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                mgc mgcVar = (mgc) this.d;
                mgc mgcVar2 = (mgc) this.e;
                Location location = (Location) this.f;
                ih6.U.remove(wg6Var);
                wg6Var.K(str16, str17, mgcVar, mgcVar2, location);
                return;
            case 19:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                yjf yjfVar3 = (yjf) this.d;
                bf bfVar3 = (bf) this.e;
                boolean[] zArr4 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    qe4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (bfVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = pm.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z = true;
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("mime_type", "image/jpeg");
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(file3, file4, openOutputStream, zArr3);
                                z2 = !zArr3[0];
                            } finally {
                            }
                        } else {
                            z2 = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                qe4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (bfVar3 != null) {
                                }
                            }
                        }
                        if (z2) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z3 = z2;
                        if (z3 && yjfVar3 != null) {
                            pm.h3(new kr6(yjfVar3, uri, b5));
                        }
                        if (bfVar3 != null) {
                            pm.h3(new jr6(bfVar3, zArr4, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, pm.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.G0(file3, file4, fileOutputStream, zArr3);
                        fileOutputStream.close();
                        if (zArr3[0]) {
                            file6.delete();
                        } else {
                            pm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                pm.h3(new kr6(yjfVar3, uri, b5));
                            }
                            if (bfVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (bfVar3 != null) {
                }
            case 20:
                z77 z77Var3 = (z77) this.b;
                File file7 = (File) this.f;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                bf bfVar4 = (bf) this.d;
                boolean[] zArr5 = (boolean[]) this.e;
                zl1 zl1Var = (zl1) this.h;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                File a = tr9.a(z77Var3, file7, atomicBoolean2, new ge(bfVar4, b4));
                if (!atomicBoolean2.get()) {
                    if (a != null) {
                        file7 = a;
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            uri2 = MediaController.c0(1, file7, null);
                        } else {
                            File file8 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                            file8.mkdirs();
                            File file9 = new File(file8, pm.q0(1, "mp4"));
                            if (pm.E(file7, file9)) {
                                pm.d(file9.getAbsoluteFile());
                                uri2 = Uri.fromFile(file9);
                            }
                        }
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                    }
                }
                Uri uri3 = uri2;
                if (a != null) {
                    a.delete();
                }
                pm.h3(new tb5((Object) zArr5, (Object) bfVar4, (Object) uri3, (Object) zl1Var, (byte) 25));
                return;
            case 21:
                w47 w47Var = (w47) this.c;
                String str18 = (String) this.h;
                jxb jxbVar3 = (jxb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                gg7 gg7Var2 = (gg7) this.b;
                wi7 wi7Var = (wi7) this.f;
                d57 d57Var = (d57) w47Var.f;
                String str19 = d57Var.u0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (jxbVar3 == null) {
                    hid hidVar = (hid) tLObject5;
                    if (!hidVar.users.isEmpty()) {
                        s8d s8dVar2 = hidVar.users.get(0);
                        gg7Var2.n4(s8dVar2, false, false);
                        wi7Var.s1(hidVar.users, null, true, true);
                        s8dVar = s8dVar2;
                    }
                }
                d57Var.R(s8dVar);
                d57Var.x0 = 0;
                return;
            case 22:
                jxb jxbVar4 = (jxb) this.b;
                Context context = (Context) this.c;
                wue wueVar3 = (wue) this.d;
                k61 k61Var = (k61) this.e;
                x71 x71Var = (x71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (jxbVar4 != null) {
                    new j41(w21.a(context), wueVar3).f0(jxbVar4, false);
                    return;
                }
                k61Var.setLoading(false);
                x71Var.dismiss();
                os2.v(null, 2131746486, new j41(w21.a(context), wueVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 23:
                gg7 gg7Var3 = (gg7) this.b;
                bf bfVar5 = (bf) this.c;
                uq1 uq1Var = (uq1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (bfVar5 != null) {
                    try {
                        bfVar5.dismiss();
                    } catch (Exception e5) {
                        qe4.g(e5, true);
                    }
                }
                if (uq1Var != null) {
                    uq1Var.c(false);
                }
                pnd pndVar = (pnd) tLObject6;
                gg7Var3.o4(pndVar.users, false);
                gg7Var3.h4(pndVar.chats, false);
                gg7Var3.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                eVar.presentFragment(new wu1(bundle), true);
                return;
            case 24:
                sca scaVar = (sca) this.b;
                wx5 wx5Var = (wx5) this.c;
                z77 z77Var4 = (z77) this.d;
                String str20 = (String) this.h;
                sec secVar = (sec) this.e;
                ny9 ny9Var2 = (ny9) this.f;
                wx5Var.J0 = true;
                if (z77Var4 != null) {
                    if (!TextUtils.isEmpty(z77Var4.z)) {
                        str20 = z77Var4.z.toString();
                    } else if (!TextUtils.isEmpty(z77Var4.v)) {
                        str20 = z77Var4.v.toString();
                    }
                }
                String str21 = str20;
                pm.G(((e) scaVar.b).getParentActivity(), secVar.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (secVar.long_time || secVar.short_time) ? false : true);
                ny9Var2.dismiss();
                return;
            case 25:
                sca scaVar2 = (sca) this.b;
                fv fvVar = (fv) this.c;
                aa6 aa6Var2 = (aa6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                fvVar.c(false);
                e eVar2 = (e) scaVar2.b;
                if (eVar2.getParentActivity() != null) {
                    wx5 L2 = wx5.L(eVar2, aa6Var2);
                    ny9 w = scaVar2.w(L2);
                    L2.b(R.drawable.msg_copy, rf6.M0(2131751689, null), new zq7(scaVar2, w, str22, b3), false);
                    if (tLObject7 instanceof xpd) {
                        xpd xpdVar2 = (xpd) tLObject7;
                        ArrayList<clb> arrayList13 = xpdVar2.open_urls;
                        int size4 = arrayList13.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            clb clbVar3 = arrayList13.get(i4);
                            i4++;
                            clb clbVar4 = clbVar3;
                            L2.b(R.drawable.msg_payment_card, clbVar4.name, new zf7(scaVar2, clbVar4, b2), false);
                        }
                        if (!TextUtils.isEmpty(xpdVar2.title)) {
                            L2.k();
                            L2.p(13, pm.M(200.0f), xpdVar2.title);
                        }
                    }
                    scaVar2.K(w, L2, aa6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                nhd nhdVar = (nhd) this.b;
                Context context2 = (Context) this.c;
                wue wueVar4 = (wue) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar3 = (e) this.f;
                cj9 cj9Var = (cj9) this.h;
                bg9 bg9Var = new bg9(context2, wueVar4, 0L, bArr4);
                bg9Var.E0(nhdVar);
                bg9Var.t1 = new r7g(eVar3, context2, wueVar4, cj9Var, false);
                bg9Var.show();
                return;
        }
    }

    public /* synthetic */ vb7(ww0 ww0Var, File file, bf bfVar, String str, String str2, String str3) {
        this.a = (byte) 3;
        this.b = ww0Var;
        this.f = file;
        this.c = bfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ vb7(z77 z77Var, File file, AtomicBoolean atomicBoolean, bf bfVar, boolean[] zArr, zl1 zl1Var) {
        this.a = (byte) 20;
        this.b = z77Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = bfVar;
        this.e = zArr;
        this.h = zl1Var;
    }

    public /* synthetic */ vb7(x68 x68Var, jxb jxbVar, String str, a01 a01Var, TLObject tLObject, gyd gydVar) {
        this.a = (byte) 27;
        this.b = x68Var;
        this.c = jxbVar;
        this.h = str;
        this.d = a01Var;
        this.e = tLObject;
        this.f = gydVar;
    }

    public /* synthetic */ vb7(File file, File file2, boolean[] zArr, yjf yjfVar, bf bfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = yjfVar;
        this.e = bfVar;
        this.h = zArr2;
    }

    public /* synthetic */ vb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ vb7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ vb7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ vb7(Runnable[] runnableArr, boolean[] zArr, oh2 oh2Var, i9f i9fVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oh2Var;
        this.e = i9fVar;
        this.h = str;
        this.f = jArr;
    }
}
