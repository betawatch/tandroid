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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yc7(j57 j57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ah7 ah7Var, pj7 pj7Var) {
        this.a = (byte) 19;
        this.c = j57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ah7Var;
        this.f = pj7Var;
    }

    private final void a() {
        ug9 ug9Var;
        ug9 ug9Var2;
        b61 b61Var;
        yg9 yg9Var = (yg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        js1 js1Var = yg9Var.h1;
        if ((js1Var.getCurrentView() instanceof xg9) && (b61Var = ((xg9) js1Var.getCurrentView()).s) != null) {
            b61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!yg9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = yg9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = cw1.Hd;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (vh3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new cw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    ug9 ug9Var3 = yg9Var.q1;
                    if (ug9Var3 != null) {
                        ug9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (ug9Var = yg9Var.q1) != null) {
                    ug9Var.e();
                }
                yg9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                ah7.s1(yg9Var.a).n0(false);
                ug9 ug9Var4 = yg9Var.q1;
                if (ug9Var4 != null) {
                    ug9Var4.g();
                    yg9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ug9Var2 = yg9Var.q1) != null) {
                ug9Var2.e();
                yg9Var.dismiss();
                return;
            }
            return;
        }
        js1Var.D(js1Var.b + 1);
        xg9 xg9Var = (xg9) js1Var.getViewPages()[1];
        if (xg9Var != null) {
            qfc qfcVar = xg9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                xg9Var.b = null;
                xg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                xg9Var.d = null;
                qfcVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                xg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                xg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                xg9Var.c = null;
                xg9Var.d = null;
                qfcVar.g3.O(false);
            }
            if (charSequence != null) {
                hp0 hp0Var = xg9Var.h;
                ((TextView) hp0Var.b).setText(charSequence);
                ((TextView) hp0Var.b).getText();
                hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), TLObject.FLAG_31));
                if (qfcVar != null) {
                    qfcVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        xy9 xy9Var = (xy9) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ArrayList arrayList4 = (ArrayList) this.f;
        bm6 bm6Var = (bm6) this.h;
        ArrayList arrayList5 = xy9Var.c;
        ArrayList arrayList6 = xy9Var.i;
        int i = xy9Var.a;
        ah7.s1(i).k4(arrayList, true);
        ah7.s1(i).d4(arrayList2, true);
        em.g(i).d(arrayList3);
        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
            xy9Var.i(((Long) arrayList4.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < bm6Var.m(); i3++) {
            long j = bm6Var.j(i3);
            u87 u87Var = new u87(xy9Var.a, (TLRPC.Message) bm6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                wy9 wy9Var = (wy9) arrayList6.get(i4);
                if (wy9Var.a == j) {
                    wy9Var.c = u87Var.f1();
                    wy9Var.d = u87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                wy9 wy9Var2 = (wy9) arrayList5.get(i5);
                if (wy9Var2.a == j) {
                    wy9Var2.c = u87Var.f1();
                    wy9Var2.d = u87Var;
                }
            }
        }
        xy9Var.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x086b, code lost:
    
        if (r10.creator == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0867, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L256;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x042f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        utb utbVar;
        HashMap<String, String> hashMap;
        int i;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        int i2 = 33;
        byte b2 = 6;
        byte b3 = 3;
        byte b4 = 2;
        Uri uri = null;
        r14 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = (ah7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                rtb rtbVar = (rtb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (ah7Var.L2 == null || ah7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                rtbVar.c = wallPaper.slug;
                vtb vtbVar = rtbVar.p;
                if (vtbVar != null && ((utbVar = rtbVar.q) != null ? utbVar.y == rtbVar : vtbVar.j0 == rtbVar)) {
                    rtbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                ah7Var.getMessagesStorage().r1(2, arrayList);
                TLRPC.PhotoSize x = qe4.x(wallPaper.document.thumbs, es7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    dr5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", ep9.k(sb, x.location.local_id, "@100_100"), er5.c(x, wallPaper.document));
                }
                es7.e().k(es7.i4, wallPaper.slug);
                ArrayList arrayList2 = ah7Var.M2.s;
                if (arrayList2 == null || rtbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(rg2.e(ah7Var.currentAccount).s(rtbVar.n, str2, rtbVar, null, null)));
                return;
            case 1:
                dda ddaVar = (dda) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ddaVar.getMessagesController().k4(arrayList3, true);
                ddaVar.getMessagesController().d4(arrayList4, true);
                ddaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    u87 u87Var = new u87(ddaVar.currentAccount, (TLRPC.Message) arrayList6.get(i3), false, z4);
                    long d1 = u87Var.d1();
                    if (d1 != 0 && (hashMap = u87Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList6.get(i3 + 1)).grouped_id != d1)) {
                        u87Var.k.params.put("final", "1");
                    }
                    ddaVar.j0(0L, u87Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i4 = 0; i4 < arrayList7.size(); i4++) {
                        u87 u87Var2 = new u87(ddaVar.currentAccount, (TLRPC.Message) arrayList7.get(i4), false, true);
                        u87Var2.r1 = true;
                        ddaVar.j0(0L, u87Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((bj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (dj0) this.h, true);
                return;
            case 3:
                pw0 pw0Var = (pw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                stb stbVar = pw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new c41(pw0Var, stbVar).I(R.raw.error, qf6.M0(2131753113, null), pl.N2(wtb.v0(wtb.xj, stbVar), qf6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new c41(pw0Var, stbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    sv7.b(false, pw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, pw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    sv7.b(false, pw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, pw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        rj.m0(pw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                pw0 pw0Var2 = (pw0) this.b;
                File file2 = (File) this.f;
                qd qdVar = (qd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    qdVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new bw6(file2, iArr, new we7((Object) pw0Var2, (Object) iArr, (Object) file2, (Object) qdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                oa6 oa6Var = (oa6) this.e;
                ly0 ly0Var = (ly0) this.f;
                stb stbVar2 = (stb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new q91(frameLayout, atomicBoolean, oa6Var, str9, (byte) 0));
                    duration.addListener(new ba1(atomicBoolean, oa6Var, str9));
                    duration.start();
                    new c41(ly0Var.E, stbVar2).I(R.raw.linkbroken, qf6.M0(2131749221, null), qf6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                yg1 yg1Var = (yg1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                fg1 fg1Var = (fg1) this.h;
                TLRPC.Chat chat = yg1Var.f;
                yg1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!oe2.T(chat)) {
                            TLRPC.ChatFull N0 = yg1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b5 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b5);
                                    i = i2;
                                    byte b6 = b5;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        b5 = b6 + 1;
                                    }
                                }
                            }
                        } else {
                            ah7 messagesController = yg1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            bm6 bm6Var = (bm6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = bm6Var == null ? null : (TLRPC.ChannelParticipant) bm6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (oe2.x(chat, channelParticipant, 6) || oe2.x(chat, channelParticipant, 7)) {
                        str = null;
                        a10.s(null, 2131745775, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    } else {
                        str = null;
                    }
                    a10.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                fg1Var.run();
                return;
            case 7:
                cw1 cw1Var = (cw1) this.b;
                er1 er1Var = (er1) this.c;
                md2 md2Var = (md2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                er1Var.c(false);
                dy5 L = dy5.L(cw1Var, md2Var);
                wz9 wz9Var = new wz9(cw1Var.getParentActivity(), cw1Var.Da);
                L.p = new fn1(wz9Var, b5);
                L.b(R.drawable.msg_copy, qf6.M0(2131751723, null), new on1(cw1Var, wz9Var, str10, b3), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new lk1(cw1Var, tL_bankCardOpenUrl2, (byte) 12), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, pl.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                wz9Var.e(L);
                wz9Var.f(md2Var, characterStyle, null, false);
                cw1Var.showDialog(wz9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                otc otcVar = (otc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                hz1 hz1Var = (hz1) this.e;
                RectF rectF = (RectF) this.f;
                bn9 bn9Var = (bn9) this.h;
                cVar.getClass();
                otcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                hz1Var.setLayoutParams(layoutParams);
                hz1Var.post(new pe7((Object) cVar, (Object) frameLayout2, (Object) hz1Var, (Object) bn9Var, (Object) otcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                oo3 oo3Var = (oo3) this.d;
                q8c q8cVar = (q8c) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                mo3[] mo3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.A((mo3) oo3Var.b)) {
                        DictationAsr.Q(jArr);
                        q8cVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.z((mo3) oo3Var.b)) {
                            DictationAsr.b0(runnableArr[0]);
                            runnableArr[0] = null;
                            q8cVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final i15 i15Var = (i15) this.b;
                qd qdVar2 = (qd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ob7 ob7Var = (ob7) this.e;
                final qic qicVar = (qic) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                qdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    ob7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new c41(i15Var.c, i15Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i15Var.H0, i15Var.getContext());
                alertDialog$Builder.a.S = qf6.M0(2131749689, null);
                alertDialog$Builder.a.U = u87.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                final qd o = alertDialog$Builder.o();
                final yw3 yw3Var = o.n;
                if (yw3Var != null) {
                    yw3Var.setOnLinkPressListener(new na6() { // from class: r05
                        @Override // na6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            qic qicVar2 = qicVar;
                            if (qicVar2 != null) {
                                qicVar2.a(Boolean.FALSE);
                            }
                            i15.this.dismiss();
                            clickableSpan.onClick(yw3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((a75) this.b).j((TLMethod) this.c, false, (y65) this.d, (w65) this.e, (x65) this.f, (y0d) this.h);
                return;
            case 12:
                t85 t85Var = (t85) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                v65 v65Var = (v65) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                q85 q85Var = (q85) this.f;
                org.telegram.ui.Wallet.c cVar2 = t85Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    v65Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = q85Var.c;
                t85Var.f.sendRequestTyped(tonconnectclosesession, new qc((byte) 0), new ax4(v65Var, b));
                return;
            case 13:
                t85 t85Var2 = (t85) this.b;
                String str13 = (String) this.h;
                qic qicVar2 = (qic) this.c;
                p85 p85Var = (p85) this.d;
                n65 n65Var = (n65) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    qicVar2.a(str13);
                    return;
                } else if (!t85Var2.A(p85Var) || t85Var2.i(p85Var)) {
                    qicVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    t85Var2.f.sendRequestTyped(sendtransfer, new qc((byte) 0), new rn1(t85Var2, qicVar2, p85Var, n65Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                t85 t85Var3 = (t85) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                q85 q85Var2 = (q85) this.d;
                byte[] bArr3 = q85Var2.b;
                hg2 hg2Var = (hg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = t85Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    hg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = q85Var2.c;
                inputtonconnectoauthsession.proof = q85Var2.d;
                hg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                t85 t85Var4 = (t85) this.b;
                p85 p85Var2 = (p85) this.c;
                n65 n65Var2 = (n65) this.d;
                v65 v65Var2 = (v65) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!t85Var4.A(p85Var2) || t85Var4.i(p85Var2)) {
                    t85Var4.y(p85Var2, n65Var2, null, 0, "Request expired or wallet changed", v65Var2);
                    return;
                } else {
                    t85Var4.y(p85Var2, n65Var2, jSONObject, jSONObject != null ? -1 : 0, str15, v65Var2);
                    return;
                }
            case 16:
                g95 g95Var = (g95) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                ep1 ep1Var = (ep1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                s85 s85Var = (s85) this.h;
                if (g95Var.e || g95Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new ze6(pl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(qf6.V(null, null, 2131742754, spannableStringBuilder));
                ep1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(s85Var, new t75((Object) g95Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) s85Var, (Object) ep1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(qf6.M0(2131742542, null));
                ep1Var.run();
                return;
            case 17:
                xg6 xg6Var = (xg6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                kh6.R.remove(xg6Var);
                xg6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                qic qicVar3 = (qic) this.d;
                qd qdVar3 = (qd) this.e;
                boolean[] zArr3 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    ve4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (qdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = pl.q0(0, "jpg");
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
                                MediaController.M0(file3, file4, openOutputStream, zArr2);
                                z2 = !zArr2[0];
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
                                ve4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (qdVar3 != null) {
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
                        if (z3 && qicVar3 != null) {
                            pl.e3(new kr6(qicVar3, uri, b5));
                        }
                        if (qdVar3 != null) {
                            pl.e3(new ir6(qdVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, pl.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.M0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            pl.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                pl.e3(new kr6(qicVar3, uri, b5));
                            }
                            if (qdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (qdVar3 != null) {
                }
            case 19:
                j57 j57Var = (j57) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ah7 ah7Var2 = (ah7) this.b;
                pj7 pj7Var = (pj7) this.f;
                q57 q57Var = j57Var.e;
                String str19 = q57Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ah7Var2.j4(user2, false, false);
                        pj7Var.o1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                q57Var.R(user);
                q57Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                b61 b61Var = (b61) this.e;
                p71 p71Var = (p71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new c41(n21.a(context), stbVar3).g0(tL_error4, false);
                    return;
                }
                b61Var.setLoading(false);
                p71Var.dismiss();
                zt2.v(null, 2131746669, new c41(n21.a(context), stbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                ah7 ah7Var3 = (ah7) this.b;
                qd qdVar4 = (qd) this.c;
                fr1 fr1Var = (fr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (qdVar4 != null) {
                    try {
                        qdVar4.dismiss();
                    } catch (Exception e4) {
                        ve4.g(e4, true);
                    }
                }
                if (fr1Var != null) {
                    fr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ah7Var3.k4(messages_messages.users, false);
                ah7Var3.d4(messages_messages.chats, false);
                ah7Var3.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new cw1(bundle), true);
                return;
            case 22:
                gr7 gr7Var = (gr7) this.b;
                dy5 dy5Var = (dy5) this.c;
                u87 u87Var3 = (u87) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                wz9 wz9Var2 = (wz9) this.f;
                dy5Var.y0 = true;
                if (!TextUtils.isEmpty(u87Var3.z)) {
                    str20 = u87Var3.z.toString();
                } else if (!TextUtils.isEmpty(u87Var3.v)) {
                    str20 = u87Var3.v.toString();
                }
                String str21 = str20;
                pl.G(gr7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                wz9Var2.dismiss();
                return;
            case 23:
                gr7 gr7Var2 = (gr7) this.b;
                du1 du1Var = (du1) this.c;
                oa6 oa6Var2 = (oa6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                du1Var.c(false);
                xq7 xq7Var = gr7Var2.a;
                if (xq7Var.getParentActivity() != null) {
                    dy5 L2 = dy5.L(xq7Var, oa6Var2);
                    wz9 e5 = gr7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, qf6.M0(2131751723, null), new dr7(gr7Var2, e5, str22, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new sp7(gr7Var2, tL_bankCardOpenUrl4, b2), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, pl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    gr7Var2.h(e5, L2, oa6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                ((b68) this.b).y1((TLRPC.TL_error) this.c, (String) this.h, (i58) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 25:
                a();
                return;
            case 26:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                stb stbVar4 = (stb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                zo9 zo9Var = (zo9) this.h;
                yg9 yg9Var = new yg9(context2, stbVar4, 0L, bArr4);
                yg9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                yg9Var.q1 = new hea(eVar2, context2, stbVar4, zo9Var);
                yg9Var.show();
                return;
            case 27:
                xy9 xy9Var = (xy9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                vy9 vy9Var = (vy9) this.h;
                xy9Var.k = false;
                xy9Var.l = true;
                int i7 = xy9Var.a;
                ah7.s1(i7).k4(arrayList13, true);
                ah7.s1(i7).d4(arrayList14, true);
                em.g(i7).d(arrayList15);
                ArrayList arrayList17 = xy9Var.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                xy9Var.l();
                if (xy9Var.m) {
                    return;
                }
                vy9Var.run();
                return;
            case 28:
                b();
                return;
            default:
                h3a h3aVar = (h3a) this.b;
                Activity activity = (Activity) this.c;
                qd qdVar5 = (qd) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                byte[] bArr5 = (byte[]) this.f;
                TLRPC.User user3 = (TLRPC.User) this.h;
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        qdVar5.dismiss();
                    } catch (Exception e6) {
                        ve4.g(e6, true);
                    }
                }
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject8;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = 1;
                encryptedChat.a_or_b = bArr5;
                h3aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = vh3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = h3aVar.getConnectionsManager().getCurrentTime();
                h3aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                h3aVar.getMessagesController().y.add(tL_dialog);
                h3aVar.getMessagesController().i5(null);
                pj7 messagesStorage = h3aVar.getMessagesStorage();
                messagesStorage.a.b(new m27(messagesStorage, encryptedChat, user3, tL_dialog, (byte) 10));
                h3aVar.getNotificationCenter().k(3, new Object[0]);
                h3aVar.getNotificationCenter().k(38, encryptedChat);
                Utilities.d.b(new d1a(h3aVar, (byte) 5));
                return;
        }
    }

    public /* synthetic */ yc7(pw0 pw0Var, File file, qd qdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = pw0Var;
        this.f = file;
        this.c = qdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ yc7(b68 b68Var, TLRPC.TL_error tL_error, String str, i58 i58Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = b68Var;
        this.c = tL_error;
        this.h = str;
        this.d = i58Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ yc7(File file, File file2, boolean[] zArr, qic qicVar, qd qdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qicVar;
        this.e = qdVar;
        this.h = zArr2;
    }

    public /* synthetic */ yc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ yc7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ yc7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ yc7(Runnable[] runnableArr, boolean[] zArr, oo3 oo3Var, q8c q8cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oo3Var;
        this.e = q8cVar;
        this.h = str;
        this.f = jArr;
    }
}
