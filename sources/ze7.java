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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ze7(r67 r67Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, li7 li7Var, zk7 zk7Var) {
        this.a = (byte) 19;
        this.c = r67Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = li7Var;
        this.f = zk7Var;
    }

    private final void a() {
        tt7 tt7Var = (tt7) this.b;
        pt7 pt7Var = (pt7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        tt7Var.g.remove(pt7Var);
        if (pt7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            gp9.s(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                tt7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = pt7Var.b[i];
            if (pt7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                tt7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    tt7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    rt7 b = rt7.b(tt7Var.a);
                    String str4 = (String) tt7Var.c.get(tt7.g(message));
                    b.getClass();
                    st7 st7Var = new st7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    st7Var.a = str4;
                    st7Var.b = tL_textWithEntities;
                    b.b.put(str3, st7Var);
                    qt7 qt7Var = b.f;
                    if (qt7Var != null) {
                        am.r(qt7Var);
                    }
                    qt7 qt7Var2 = new qt7(b, (byte) 0);
                    b.f = qt7Var2;
                    am.g3(qt7Var2, 2000L);
                }
                tt7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        fj9 fj9Var;
        fj9 fj9Var2;
        l61 l61Var;
        kj9 kj9Var = (kj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = kj9Var.h1;
        if ((rs1Var.getCurrentView() instanceof jj9) && (l61Var = ((jj9) rs1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!kj9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = kj9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = hw1.Qd;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (fi3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new hw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    fj9 fj9Var3 = kj9Var.q1;
                    if (fj9Var3 != null) {
                        fj9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (fj9Var = kj9Var.q1) != null) {
                    fj9Var.d();
                }
                kj9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                li7.s1(kj9Var.a).n0(false);
                fj9 fj9Var4 = kj9Var.q1;
                if (fj9Var4 != null) {
                    fj9Var4.f();
                    kj9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (fj9Var2 = kj9Var.q1) != null) {
                fj9Var2.d();
                kj9Var.dismiss();
                return;
            }
            return;
        }
        rs1Var.C(rs1Var.b + 1);
        jj9 jj9Var = (jj9) rs1Var.getViewPages()[1];
        if (jj9Var != null) {
            whc whcVar = jj9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                jj9Var.b = null;
                jj9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                jj9Var.d = null;
                whcVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                jj9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                jj9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                jj9Var.c = null;
                jj9Var.d = null;
                whcVar.h3.O(false);
            }
            if (charSequence != null) {
                sp0 sp0Var = jj9Var.h;
                ((TextView) sp0Var.b).setText(charSequence);
                ((TextView) sp0Var.b).getText();
                sp0Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(120.0f), TLObject.FLAG_31));
                if (whcVar != null) {
                    whcVar.h3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:301:0x0876, code lost:
    
        if (r9.creator == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0872, code lost:
    
        if ((r11 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0437 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        hwb hwbVar;
        HashMap<String, String> hashMap;
        int i;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 3;
        int i2 = 33;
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
                li7 li7Var = (li7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                dwb dwbVar = (dwb) this.e;
                File file = (File) this.f;
                String str = (String) this.h;
                if (li7Var.L2 == null || li7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                dwbVar.c = wallPaper.slug;
                iwb iwbVar = dwbVar.p;
                if (iwbVar != null && ((hwbVar = dwbVar.q) != null ? hwbVar.y == dwbVar : iwbVar.j0 == dwbVar)) {
                    dwbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                li7Var.getMessagesStorage().r1(2, arrayList);
                TLRPC.PhotoSize x = gf4.x(wallPaper.document.thumbs, ru7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    us5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", gp9.l(sb, x.location.local_id, "@100_100"), vs5.c(x, wallPaper.document));
                }
                ru7.e().k(ru7.k4, wallPaper.slug);
                ArrayList arrayList2 = li7Var.M2.s;
                if (arrayList2 == null || dwbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(yg2.e(li7Var.currentAccount).s(dwbVar.n, str, dwbVar, null, null)));
                return;
            case 1:
                ifa ifaVar = (ifa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ifaVar.getMessagesController().k4(arrayList3, true);
                ifaVar.getMessagesController().d4(arrayList4, true);
                ifaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i3 = 0;
                while (i3 < size) {
                    ca7 ca7Var = new ca7(ifaVar.currentAccount, (TLRPC.Message) arrayList6.get(i3), false, z4);
                    long d1 = ca7Var.d1();
                    if (d1 != 0 && (hashMap = ca7Var.k.params) != null && !hashMap.containsKey("final") && (i3 == size - 1 || ((TLRPC.Message) arrayList6.get(i3 + 1)).grouped_id != d1)) {
                        ca7Var.k.params.put("final", "1");
                    }
                    ifaVar.j0(0L, ca7Var, true);
                    i3++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i4 = 0; i4 < arrayList7.size(); i4++) {
                        ca7 ca7Var2 = new ca7(ifaVar.currentAccount, (TLRPC.Message) arrayList7.get(i4), false, true);
                        ca7Var2.r1 = true;
                        ifaVar.j0(0L, ca7Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((mj0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (oj0) this.h, true);
                return;
            case 3:
                zw0 zw0Var = (zw0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str2 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str3 = (String) this.f;
                ewb ewbVar = zw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new m41(zw0Var, ewbVar).I(R.raw.error, jh6.M0(2131753115, null), am.O2(jwb.w0(jwb.vj, ewbVar), jh6.a0(null, null, 2131753117, str3))).j();
                            return;
                        } else {
                            new m41(zw0Var, ewbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ay7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, zw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ay7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, zw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ck.m0(zw0Var.getContext(), str2, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                zw0 zw0Var2 = (zw0) this.b;
                File file2 = (File) this.f;
                ce ceVar = (ce) this.c;
                String str4 = (String) this.h;
                String str5 = (String) this.d;
                String str6 = (String) this.e;
                if (file2 == null) {
                    ceVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new kx6(file2, iArr, new eg7((Object) zw0Var2, (Object) iArr, (Object) file2, (Object) ceVar, (Object) str4, (Object) str5, (Object) str6, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                hc6 hc6Var = (hc6) this.e;
                vy0 vy0Var = (vy0) this.f;
                ewb ewbVar2 = (ewb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str7 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str7;
                    if (str7.startsWith("https://")) {
                        str7 = str7.substring(8);
                    }
                    String str8 = str7;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ba1(frameLayout, atomicBoolean, hc6Var, str8, (byte) 0));
                    duration.addListener(new la1(atomicBoolean, hc6Var, str8));
                    duration.start();
                    new m41(vy0Var.E, ewbVar2).I(R.raw.linkbroken, jh6.M0(2131749205, null), jh6.M0(2131749206, null)).j();
                    return;
                }
                return;
            case 6:
                fh1 fh1Var = (fh1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                mg1 mg1Var = (mg1) this.h;
                TLRPC.Chat chat = fh1Var.f;
                fh1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!ve2.T(chat)) {
                            TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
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
                            li7 messagesController = fh1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            vn6 vn6Var = (vn6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = vn6Var == null ? null : (TLRPC.ChannelParticipant) vn6Var.f(j);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (ve2.x(chat, channelParticipant, 6) || ve2.x(chat, channelParticipant, 7)) {
                        j10.s(null, 2131745718, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    }
                    j10.s(null, 2131753715, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                mg1Var.run();
                return;
            case 7:
                hw1 hw1Var = (hw1) this.b;
                mr1 mr1Var = (mr1) this.c;
                td2 td2Var = (td2) this.d;
                String str9 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                mr1Var.c(false);
                uz5 L = uz5.L(hw1Var, td2Var);
                a2a a2aVar = new a2a(hw1Var.getParentActivity(), hw1Var.Ha);
                L.p = new mn1(a2aVar, b5);
                L.b(R.drawable.msg_copy, jh6.M0(2131751725, null), new vn1(hw1Var, a2aVar, str9, b3), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i5);
                        i5++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new ek1(hw1Var, tL_bankCardOpenUrl2, b), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, am.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                a2aVar.e(L);
                a2aVar.f(td2Var, characterStyle, null, false);
                hw1Var.showDialog(a2aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                uvc uvcVar = (uvc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                lz1 lz1Var = (lz1) this.e;
                RectF rectF = (RectF) this.f;
                ox9 ox9Var = (ox9) this.h;
                cVar.getClass();
                uvcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                lz1Var.setLayoutParams(layoutParams);
                lz1Var.post(new vf7((Object) cVar, (Object) frameLayout2, (Object) lz1Var, (Object) ox9Var, (Object) uvcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wo3 wo3Var = (wo3) this.d;
                yac yacVar = (yac) this.e;
                String str10 = (String) this.h;
                long[] jArr = (long[]) this.f;
                uo3[] uo3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.C((uo3) wo3Var.b)) {
                        DictationAsr.T(jArr);
                        yacVar.b(true, str10, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.B((uo3) wo3Var.b)) {
                            DictationAsr.e0(runnableArr[0]);
                            runnableArr[0] = null;
                            yacVar.b(false, str10, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final a35 a35Var = (a35) this.b;
                ce ceVar2 = (ce) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ad7 ad7Var = (ad7) this.e;
                final xkc xkcVar = (xkc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ceVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    ad7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new m41(a35Var.c, a35Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a35Var.H0, a35Var.getContext());
                alertDialog$Builder.a.S = jh6.M0(2131749692, null);
                alertDialog$Builder.a.U = ca7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                final ce o = alertDialog$Builder.o();
                final fx3 fx3Var = o.n;
                if (fx3Var != null) {
                    fx3Var.setOnLinkPressListener(new gc6() { // from class: j25
                        @Override // gc6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            xkc xkcVar2 = xkcVar;
                            if (xkcVar2 != null) {
                                xkcVar2.a(Boolean.FALSE);
                            }
                            a35.this.dismiss();
                            clickableSpan.onClick(fx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((s85) this.b).j((TLMethod) this.c, false, (q85) this.d, (o85) this.e, (p85) this.f, (e3d) this.h);
                return;
            case 12:
                la5 la5Var = (la5) this.b;
                String str11 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                t75 t75Var = (t75) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ia5 ia5Var = (ia5) this.f;
                org.telegram.ui.Wallet.c cVar2 = la5Var.b;
                if (!TextUtils.equals(str11, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    t75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = ia5Var.c;
                la5Var.f.sendRequestTyped(tonconnectclosesession, new sc((byte) 0), new qx4(t75Var, b2));
                return;
            case 13:
                la5 la5Var2 = (la5) this.b;
                String str12 = (String) this.h;
                xkc xkcVar2 = (xkc) this.c;
                ha5 ha5Var = (ha5) this.d;
                g85 g85Var = (g85) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str12 != null) {
                    xkcVar2.a(str12);
                    return;
                } else if (!la5Var2.A(ha5Var) || la5Var2.i(ha5Var)) {
                    xkcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    la5Var2.f.sendRequestTyped(sendtransfer, new sc((byte) 0), new yn1(la5Var2, xkcVar2, ha5Var, g85Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                la5 la5Var3 = (la5) this.b;
                String str13 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                ia5 ia5Var2 = (ia5) this.d;
                byte[] bArr3 = ia5Var2.b;
                og2 og2Var = (og2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = la5Var3.b;
                if (!TextUtils.equals(str13, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    og2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = ia5Var2.c;
                inputtonconnectoauthsession.proof = ia5Var2.d;
                og2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                la5 la5Var4 = (la5) this.b;
                ha5 ha5Var2 = (ha5) this.c;
                g85 g85Var2 = (g85) this.d;
                t75 t75Var2 = (t75) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!la5Var4.A(ha5Var2) || la5Var4.i(ha5Var2)) {
                    la5Var4.y(ha5Var2, g85Var2, null, 0, "Request expired or wallet changed", t75Var2);
                    return;
                } else {
                    la5Var4.y(ha5Var2, g85Var2, jSONObject, jSONObject != null ? -1 : 0, str14, t75Var2);
                    return;
                }
            case 16:
                ya5 ya5Var = (ya5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                lp1 lp1Var = (lp1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                ka5 ka5Var = (ka5) this.h;
                if (ya5Var.e || ya5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new sg6(am.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(jh6.V(null, null, 2131742689, spannableStringBuilder));
                lp1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(ka5Var, new l95((Object) ya5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) ka5Var, (Object) lp1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(jh6.M0(2131742477, null));
                lp1Var.run();
                return;
            case 17:
                qi6 qi6Var = (qi6) this.b;
                String str15 = (String) this.h;
                String str16 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                dj6.R.remove(qi6Var);
                qi6Var.K(str15, str16, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                xkc xkcVar3 = (xkc) this.d;
                ce ceVar3 = (ce) this.e;
                boolean[] zArr3 = (boolean[]) this.h;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    lf4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (ceVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = am.q0(0, "jpg");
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
                                MediaController.H0(file3, file4, openOutputStream, zArr2);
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
                                lf4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (ceVar3 != null) {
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
                        if (z3 && xkcVar3 != null) {
                            am.f3(new dt6(xkcVar3, uri, b5));
                        }
                        if (ceVar3 != null) {
                            am.f3(new zs6(ceVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, am.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.H0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            am.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                am.f3(new dt6(xkcVar3, uri, b5));
                            }
                            if (ceVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (ceVar3 != null) {
                }
            case 19:
                r67 r67Var = (r67) this.c;
                String str17 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                li7 li7Var2 = (li7) this.b;
                zk7 zk7Var = (zk7) this.f;
                y67 y67Var = r67Var.e;
                String str18 = y67Var.r0;
                if (str18 == null || !str18.equals(str17)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        li7Var2.j4(user2, false, false);
                        zk7Var.o1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                y67Var.R(user);
                y67Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                ewb ewbVar3 = (ewb) this.d;
                l61 l61Var = (l61) this.e;
                z71 z71Var = (z71) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new m41(x21.a(context), ewbVar3).g0(tL_error4, false);
                    return;
                }
                l61Var.setLoading(false);
                z71Var.dismiss();
                ku2.u(null, 2131746613, new m41(x21.a(context), ewbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                li7 li7Var3 = (li7) this.b;
                ce ceVar4 = (ce) this.c;
                nr1 nr1Var = (nr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (ceVar4 != null) {
                    try {
                        ceVar4.dismiss();
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                    }
                }
                if (nr1Var != null) {
                    nr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                li7Var3.k4(messages_messages.users, false);
                li7Var3.d4(messages_messages.chats, false);
                li7Var3.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new hw1(bundle), true);
                return;
            case 22:
                bt7 bt7Var = (bt7) this.b;
                uz5 uz5Var = (uz5) this.c;
                ca7 ca7Var3 = (ca7) this.d;
                String str19 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                a2a a2aVar2 = (a2a) this.f;
                uz5Var.G0 = true;
                if (!TextUtils.isEmpty(ca7Var3.z)) {
                    str19 = ca7Var3.z.toString();
                } else if (!TextUtils.isEmpty(ca7Var3.v)) {
                    str19 = ca7Var3.v.toString();
                }
                String str20 = str19;
                am.G(bt7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str20.length() > 21 ? str20.substring(0, 21).concat("...") : str20, str20, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                a2aVar2.dismiss();
                return;
            case 23:
                bt7 bt7Var2 = (bt7) this.b;
                iu1 iu1Var = (iu1) this.c;
                hc6 hc6Var2 = (hc6) this.d;
                String str21 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                iu1Var.c(false);
                ms7 ms7Var = bt7Var2.a;
                if (ms7Var.getParentActivity() != null) {
                    uz5 L2 = uz5.L(ms7Var, hc6Var2);
                    a2a e5 = bt7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, jh6.M0(2131751725, null), new ys7(bt7Var2, e5, str21, b4), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i6);
                            i6++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new fk7(bt7Var2, tL_bankCardOpenUrl4, (byte) 15), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, am.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    bt7Var2.h(e5, L2, hc6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((m88) this.b).z1((TLRPC.TL_error) this.c, (String) this.h, (t78) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                ewb ewbVar4 = (ewb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                nx9 nx9Var = (nx9) this.h;
                kj9 kj9Var = new kj9(context2, ewbVar4, 0L, bArr4);
                kj9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                kj9Var.q1 = new k7d(eVar2, context2, ewbVar4, nx9Var);
                kj9Var.show();
                return;
            case 28:
                b1a b1aVar = (b1a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                z0a z0aVar = (z0a) this.h;
                b1aVar.k = false;
                b1aVar.l = true;
                int i7 = b1aVar.a;
                li7.s1(i7).k4(arrayList13, true);
                li7.s1(i7).d4(arrayList14, true);
                pm.g(i7).d(arrayList15);
                ArrayList arrayList17 = b1aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                b1aVar.l();
                if (b1aVar.m) {
                    return;
                }
                z0aVar.run();
                return;
            default:
                b1a b1aVar2 = (b1a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                vn6 vn6Var2 = (vn6) this.h;
                ArrayList arrayList22 = b1aVar2.c;
                ArrayList arrayList23 = b1aVar2.i;
                int i8 = b1aVar2.a;
                li7.s1(i8).k4(arrayList18, true);
                li7.s1(i8).d4(arrayList19, true);
                pm.g(i8).d(arrayList20);
                for (int i9 = 0; i9 < arrayList21.size(); i9++) {
                    b1aVar2.i(((Long) arrayList21.get(i9)).longValue());
                }
                for (int i10 = 0; i10 < vn6Var2.m(); i10++) {
                    long j2 = vn6Var2.j(i10);
                    ca7 ca7Var4 = new ca7(b1aVar2.a, (TLRPC.Message) vn6Var2.n(i10), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i11 = 0; i11 < arrayList23.size(); i11++) {
                        a1a a1aVar = (a1a) arrayList23.get(i11);
                        if (a1aVar.a == j2) {
                            a1aVar.c = ca7Var4.f1();
                            a1aVar.d = ca7Var4;
                        }
                    }
                    for (int i12 = 0; i12 < arrayList22.size(); i12++) {
                        a1a a1aVar2 = (a1a) arrayList22.get(i12);
                        if (a1aVar2.a == j2) {
                            a1aVar2.c = ca7Var4.f1();
                            a1aVar2.d = ca7Var4;
                        }
                    }
                }
                b1aVar2.k();
                return;
        }
    }

    public /* synthetic */ ze7(zw0 zw0Var, File file, ce ceVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = ceVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ze7(m88 m88Var, TLRPC.TL_error tL_error, String str, t78 t78Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = m88Var;
        this.c = tL_error;
        this.h = str;
        this.d = t78Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ ze7(File file, File file2, boolean[] zArr, xkc xkcVar, ce ceVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = xkcVar;
        this.e = ceVar;
        this.h = zArr2;
    }

    public /* synthetic */ ze7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ze7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ze7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ze7(Runnable[] runnableArr, boolean[] zArr, wo3 wo3Var, yac yacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = wo3Var;
        this.e = yacVar;
        this.h = str;
        this.f = jArr;
    }
}
