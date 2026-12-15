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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ wf7(m77 m77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ij7 ij7Var, wl7 wl7Var) {
        this.a = (byte) 19;
        this.c = m77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ij7Var;
        this.f = wl7Var;
    }

    private final void a() {
        pu7 pu7Var = (pu7) this.b;
        lu7 lu7Var = (lu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        String str = (String) this.h;
        pu7Var.g.remove(lu7Var);
        if (lu7Var.e) {
            return;
        }
        ArrayList<TLRPC.TL_textWithEntities> arrayList2 = tLObject instanceof TLRPC.TL_messages_translateResult ? ((TLRPC.TL_messages_translateResult) tLObject).result : null;
        if (tL_error != null) {
            ms9.r(tL_error.text, new StringBuilder("news translate: "));
            String str2 = tL_error.text;
            if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                pu7Var.l = true;
            }
        }
        int i = 0;
        while (i < arrayList.size()) {
            String str3 = lu7Var.b[i];
            if (lu7Var.c.contains(str3)) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                pu7Var.e.remove(str3);
                TLRPC.TL_textWithEntities tL_textWithEntities = (arrayList2 == null || i >= arrayList2.size()) ? null : arrayList2.get(i);
                if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text) || TextUtils.equals(tL_textWithEntities.text, message.message)) {
                    pu7Var.f.add(str3);
                } else {
                    message.translatedText = tL_textWithEntities;
                    message.translatedToLanguage = str;
                    nu7 b = nu7.b(pu7Var.a);
                    String str4 = (String) pu7Var.c.get(pu7.g(message));
                    b.getClass();
                    ou7 ou7Var = new ou7();
                    if (str4 == null) {
                        str4 = "";
                    }
                    ou7Var.a = str4;
                    ou7Var.b = tL_textWithEntities;
                    b.b.put(str3, ou7Var);
                    mu7 mu7Var = b.f;
                    if (mu7Var != null) {
                        bm.r(mu7Var);
                    }
                    mu7 mu7Var2 = new mu7(b, (byte) 0);
                    b.f = mu7Var2;
                    bm.g3(mu7Var2, 2000L);
                }
                pu7Var.b.a(message);
            }
            i++;
        }
    }

    private final void b() {
        hk9 hk9Var;
        hk9 hk9Var2;
        o61 o61Var;
        lk9 lk9Var = (lk9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = lk9Var.h1;
        if ((rs1Var.getCurrentView() instanceof kk9) && (o61Var = ((kk9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!lk9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = lk9Var.p1;
                    String charSequence2 = charSequence.toString();
                    int i = gw1.Pd;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (ri3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new gw1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    hk9 hk9Var3 = lk9Var.q1;
                    if (hk9Var3 != null) {
                        hk9Var3.j();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (hk9Var = lk9Var.q1) != null) {
                    hk9Var.d();
                }
                lk9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                ij7.s1(lk9Var.a).n0(false);
                hk9 hk9Var4 = lk9Var.q1;
                if (hk9Var4 != null) {
                    hk9Var4.g();
                    lk9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (hk9Var2 = lk9Var.q1) != null) {
                hk9Var2.d();
                lk9Var.dismiss();
                return;
            }
            return;
        }
        rs1Var.E(rs1Var.b + 1);
        kk9 kk9Var = (kk9) rs1Var.getViewPages()[1];
        if (kk9Var != null) {
            pjc pjcVar = kk9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                kk9Var.b = null;
                kk9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                kk9Var.d = null;
                pjcVar.h3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                kk9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                kk9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                kk9Var.c = null;
                kk9Var.d = null;
                pjcVar.h3.O(false);
            }
            if (charSequence != null) {
                sp0 sp0Var = kk9Var.h;
                ((TextView) sp0Var.b).setText(charSequence);
                ((TextView) sp0Var.b).getText();
                sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                if (pjcVar != null) {
                    pjcVar.h3.O(true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x0843, code lost:
    
        if (r1.admin_rights.manage_call != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x087c, code lost:
    
        if (r8.creator != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0878, code lost:
    
        if ((r10 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L271;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0444 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        txb txbVar;
        HashMap<String, String> hashMap;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        byte b = 7;
        byte b2 = 3;
        byte b3 = 2;
        Uri uri = null;
        r13 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                ij7 ij7Var = (ij7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                qxb qxbVar = (qxb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (ij7Var.L2 == null || ij7Var.M2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                qxbVar.c = wallPaper.slug;
                uxb uxbVar = qxbVar.p;
                if (uxbVar != null && ((txbVar = qxbVar.q) != null ? txbVar.y == qxbVar : uxbVar.j0 == qxbVar)) {
                    qxbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                ij7Var.getMessagesStorage().s1(2, arrayList);
                TLRPC.PhotoSize x = uf4.x(wallPaper.document.thumbs, ov7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    pt5.z().P(Utilities.a(file.getAbsolutePath()) + "@100_100", ms9.k(sb, x.location.local_id, "@100_100"), qt5.c(x, wallPaper.document));
                }
                ov7.e().k(ov7.k4, wallPaper.slug);
                ArrayList arrayList2 = ij7Var.M2.s;
                if (arrayList2 == null || qxbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(hh2.e(ij7Var.currentAccount).s(qxbVar.n, str2, qxbVar, null, null)));
                return;
            case 1:
                nga ngaVar = (nga) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                ngaVar.getMessagesController().k4(arrayList3, true);
                ngaVar.getMessagesController().d4(arrayList4, true);
                ngaVar.getMessagesController().h4(arrayList5);
                int size = arrayList6.size();
                int i = 0;
                while (i < size) {
                    xa7 xa7Var = new xa7(ngaVar.currentAccount, (TLRPC.Message) arrayList6.get(i), false, z4);
                    long d1 = xa7Var.d1();
                    if (d1 != 0 && (hashMap = xa7Var.k.params) != null && !hashMap.containsKey("final") && (i == size - 1 || ((TLRPC.Message) arrayList6.get(i + 1)).grouped_id != d1)) {
                        xa7Var.k.params.put("final", "1");
                    }
                    ngaVar.j0(0L, xa7Var, true);
                    i++;
                    z4 = true;
                }
                if (arrayList7 != null) {
                    for (int i2 = 0; i2 < arrayList7.size(); i2++) {
                        xa7 xa7Var2 = new xa7(ngaVar.currentAccount, (TLRPC.Message) arrayList7.get(i2), false, true);
                        xa7Var2.r1 = true;
                        ngaVar.j0(0L, xa7Var2, true);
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
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                rxb rxbVar = zw0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new m41(zw0Var, rxbVar).I(R.raw.error, fi6.M0(2131753115, null), bm.O2(vxb.u0(vxb.pj, rxbVar), fi6.a0(null, null, 2131753117, str4))).j();
                            return;
                        } else {
                            new m41(zw0Var, rxbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    xy7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, zw0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    xy7.b(false, zw0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, zw0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.m0(zw0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                zw0 zw0Var2 = (zw0) this.b;
                File file2 = (File) this.f;
                de deVar = (de) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    deVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.b(new fy6(file2, iArr, new bh7((Object) zw0Var2, (Object) iArr, (Object) file2, (Object) deVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 27));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                dd6 dd6Var = (dd6) this.e;
                vy0 vy0Var = (vy0) this.f;
                rxb rxbVar2 = (rxb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new ea1(frameLayout, atomicBoolean, dd6Var, str9, (byte) 0));
                    duration.addListener(new oa1(atomicBoolean, dd6Var, str9));
                    duration.start();
                    new m41(vy0Var.E, rxbVar2).I(R.raw.linkbroken, fi6.M0(2131749196, null), fi6.M0(2131749197, null)).j();
                    return;
                }
                return;
            case 6:
                ih1 ih1Var = (ih1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                qg1 qg1Var = (qg1) this.h;
                TLRPC.Chat chat = ih1Var.f;
                ih1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (bf2.T(chat)) {
                            ij7 messagesController = ih1Var.getMessagesController();
                            long j = channelParticipant.peer.user_id;
                            ro6 ro6Var = (ro6) messagesController.s1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = ro6Var == null ? null : (TLRPC.ChannelParticipant) ro6Var.f(j);
                            if (channelParticipant2 != null) {
                                if (!(channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            TLRPC.ChatFull N0 = ih1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (true) {
                                    if (b4 < size2) {
                                        TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b4);
                                        if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                            if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                                break;
                                            }
                                        } else {
                                            b4++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (bf2.x(chat, channelParticipant, 6) || bf2.x(chat, channelParticipant, 7)) {
                        str = null;
                        o40.t(null, 2131745702, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(33);
                    } else {
                        str = null;
                    }
                    o40.t(str, 2131753715, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                qg1Var.run();
                return;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                kr1 kr1Var = (kr1) this.c;
                yd2 yd2Var = (yd2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                kr1Var.c(false);
                q06 L = q06.L(gw1Var, yd2Var);
                g3a g3aVar = new g3a(gw1Var.getParentActivity(), gw1Var.Ga);
                L.p = new ln1(g3aVar, b4);
                L.b(R.drawable.msg_copy, fi6.M0(2131751725, null), new un1(gw1Var, g3aVar, str10, b2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i3);
                        i3++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new hk1(gw1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                    }
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, bm.M(200.0f), tL_payments_bankCardData.title);
                    }
                }
                g3aVar.e(L);
                g3aVar.f(yd2Var, characterStyle, null, false);
                gw1Var.showDialog(g3aVar);
                return;
            case 8:
                c cVar = (c) this.b;
                nxc nxcVar = (nxc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                lz1 lz1Var = (lz1) this.e;
                RectF rectF = (RectF) this.f;
                kq9 kq9Var = (kq9) this.h;
                cVar.getClass();
                nxcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                lz1Var.setLayoutParams(layoutParams);
                lz1Var.post(new sg7((Object) cVar, (Object) frameLayout2, (Object) lz1Var, (Object) kq9Var, (Object) nxcVar, (byte) 20));
                return;
            case 9:
                Runnable[] runnableArr = (Runnable[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                jp3 jp3Var = (jp3) this.d;
                rcc rccVar = (rcc) this.e;
                String str11 = (String) this.h;
                long[] jArr = (long[]) this.f;
                hp3[] hp3VarArr = DictationAsr.a;
                if (runnableArr[0] != null) {
                    if (!zArr[0] && DictationAsr.C((hp3) jp3Var.b)) {
                        DictationAsr.U(jArr);
                        rccVar.b(true, str11, jArr[0], jArr[1]);
                        return;
                    } else {
                        if (zArr[0] || DictationAsr.B((hp3) jp3Var.b)) {
                            DictationAsr.f0(runnableArr[0]);
                            runnableArr[0] = null;
                            rccVar.b(false, str11, 0L, 0L);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 10:
                final n35 n35Var = (n35) this.b;
                de deVar2 = (de) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                xd7 xd7Var = (xd7) this.e;
                final qmc qmcVar = (qmc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                deVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    xd7Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new m41(n35Var.c, n35Var.H0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n35Var.H0, n35Var.getContext());
                alertDialog$Builder.a.S = fi6.M0(2131749685, null);
                alertDialog$Builder.a.U = xa7.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                final de o = alertDialog$Builder.o();
                final tx3 tx3Var = o.n;
                if (tx3Var != null) {
                    tx3Var.setOnLinkPressListener(new cd6() { // from class: w25
                        @Override // cd6
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            qmc qmcVar2 = qmcVar;
                            if (qmcVar2 != null) {
                                qmcVar2.a(Boolean.FALSE);
                            }
                            n35.this.dismiss();
                            clickableSpan.onClick(tx3Var);
                        }
                    });
                    return;
                }
                return;
            case 11:
                ((j95) this.b).j((TLMethod) this.c, false, (h95) this.d, (f95) this.e, (g95) this.f, (x4d) this.h);
                return;
            case 12:
                cb5 cb5Var = (cb5) this.b;
                String str12 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                j85 j85Var = (j85) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                za5 za5Var = (za5) this.f;
                org.telegram.ui.Wallet.c cVar2 = cb5Var.b;
                if (!TextUtils.equals(str12, cVar2.y()) || !Arrays.equals(bArr, cVar2.E())) {
                    j85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = za5Var.c;
                cb5Var.f.sendRequestTyped(tonconnectclosesession, new tc((byte) 0), new ey4(j85Var, b));
                return;
            case 13:
                cb5 cb5Var2 = (cb5) this.b;
                String str13 = (String) this.h;
                qmc qmcVar2 = (qmc) this.c;
                ya5 ya5Var = (ya5) this.d;
                w85 w85Var = (w85) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str13 != null) {
                    qmcVar2.a(str13);
                    return;
                } else if (!cb5Var2.A(ya5Var) || cb5Var2.i(ya5Var)) {
                    qmcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    cb5Var2.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new xn1(cb5Var2, qmcVar2, ya5Var, w85Var, sendtransfer, (byte) 6));
                    return;
                }
            case 14:
                cb5 cb5Var3 = (cb5) this.b;
                String str14 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                za5 za5Var2 = (za5) this.d;
                byte[] bArr3 = za5Var2.b;
                xg2 xg2Var = (xg2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = cb5Var3.b;
                if (!TextUtils.equals(str14, cVar3.y()) || !Arrays.equals(bArr2, cVar3.E())) {
                    Arrays.fill(bArr3, (byte) 0);
                    xg2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = za5Var2.c;
                inputtonconnectoauthsession.proof = za5Var2.d;
                xg2Var.a(inputtonconnectoauthsession, null);
                return;
            case 15:
                cb5 cb5Var4 = (cb5) this.b;
                ya5 ya5Var2 = (ya5) this.c;
                w85 w85Var2 = (w85) this.d;
                j85 j85Var2 = (j85) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str15 = (String) this.h;
                if (!cb5Var4.A(ya5Var2) || cb5Var4.i(ya5Var2)) {
                    cb5Var4.y(ya5Var2, w85Var2, null, 0, "Request expired or wallet changed", j85Var2);
                    return;
                } else {
                    cb5Var4.y(ya5Var2, w85Var2, jSONObject, jSONObject != null ? -1 : 0, str15, j85Var2);
                    return;
                }
            case 16:
                qb5 qb5Var = (qb5) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                eb5 eb5Var = (eb5) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                bb5 bb5Var = (bb5) this.h;
                if (qb5Var.e || qb5Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new oh6(bm.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(fi6.V(null, null, 2131742672, spannableStringBuilder));
                eb5Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(bb5Var, new ca5((Object) qb5Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) bb5Var, (Object) eb5Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(fi6.M0(2131742457, null));
                eb5Var.run();
                return;
            case 17:
                mj6 mj6Var = (mj6) this.b;
                String str16 = (String) this.h;
                String str17 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                zj6.R.remove(mj6Var);
                mj6Var.K(str16, str17, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 18:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                qmc qmcVar3 = (qmc) this.d;
                de deVar3 = (de) this.e;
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
                    zf4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (deVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = bm.q0(0, "jpg");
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
                                MediaController.G0(file3, file4, openOutputStream, zArr2);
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
                                zf4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (deVar3 != null) {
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
                        if (z3 && qmcVar3 != null) {
                            bm.f3(new yt6(qmcVar3, uri, b4));
                        }
                        if (deVar3 != null) {
                            bm.f3(new ut6(deVar3, zArr3, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, bm.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.G0(file3, file4, fileOutputStream, zArr2);
                        fileOutputStream.close();
                        if (zArr2[0]) {
                            file6.delete();
                        } else {
                            bm.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                bm.f3(new yt6(qmcVar3, uri, b4));
                            }
                            if (deVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (deVar3 != null) {
                }
            case 19:
                m77 m77Var = (m77) this.c;
                String str18 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ij7 ij7Var2 = (ij7) this.b;
                wl7 wl7Var = (wl7) this.f;
                t77 t77Var = m77Var.e;
                String str19 = t77Var.r0;
                if (str19 == null || !str19.equals(str18)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ij7Var2.j4(user2, false, false);
                        wl7Var.p1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                t77Var.R(user);
                t77Var.u0 = 0;
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                rxb rxbVar3 = (rxb) this.d;
                o61 o61Var = (o61) this.e;
                c81 c81Var = (c81) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new m41(x21.a(context), rxbVar3).g0(tL_error4, false);
                    return;
                }
                o61Var.setLoading(false);
                c81Var.dismiss();
                zu2.u(null, 2131746597, new m41(x21.a(context), rxbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 21:
                ij7 ij7Var3 = (ij7) this.b;
                de deVar4 = (de) this.c;
                lr1 lr1Var = (lr1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (deVar4 != null) {
                    try {
                        deVar4.dismiss();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                }
                if (lr1Var != null) {
                    lr1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ij7Var3.k4(messages_messages.users, false);
                ij7Var3.d4(messages_messages.chats, false);
                ij7Var3.getMessagesStorage().p1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new gw1(bundle), true);
                return;
            case 22:
                yt7 yt7Var = (yt7) this.b;
                q06 q06Var = (q06) this.c;
                xa7 xa7Var3 = (xa7) this.d;
                String str20 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                g3a g3aVar2 = (g3a) this.f;
                q06Var.G0 = true;
                if (!TextUtils.isEmpty(xa7Var3.z)) {
                    str20 = xa7Var3.z.toString();
                } else if (!TextUtils.isEmpty(xa7Var3.v)) {
                    str20 = xa7Var3.v.toString();
                }
                String str21 = str20;
                bm.G(yt7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str21.length() > 21 ? str21.substring(0, 21).concat("...") : str21, str21, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                g3aVar2.dismiss();
                return;
            case 23:
                yt7 yt7Var2 = (yt7) this.b;
                hu1 hu1Var = (hu1) this.c;
                dd6 dd6Var2 = (dd6) this.d;
                String str22 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                hu1Var.c(false);
                jt7 jt7Var = yt7Var2.a;
                if (jt7Var.getParentActivity() != null) {
                    q06 L2 = q06.L(jt7Var, dd6Var2);
                    g3a e5 = yt7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, fi6.M0(2131751725, null), new vt7(yt7Var2, e5, str22, b3), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i4 = 0;
                        while (i4 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i4);
                            i4++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new cl7(yt7Var2, tL_bankCardOpenUrl4, (byte) 14), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, bm.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    yt7Var2.h(e5, L2, dd6Var2, characterStyle2, null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                ((o98) this.b).z1((TLRPC.TL_error) this.c, (String) this.h, (u88) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 26:
                b();
                return;
            case 27:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                rxb rxbVar4 = (rxb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                ty9 ty9Var = (ty9) this.h;
                lk9 lk9Var = new lk9(context2, rxbVar4, 0L, bArr4);
                lk9Var.D0(tL_channels_sponsoredMessageReportResultChooseOption);
                lk9Var.q1 = new f9d(eVar2, context2, rxbVar4, ty9Var);
                lk9Var.show();
                return;
            case 28:
                h2a h2aVar = (h2a) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                f2a f2aVar = (f2a) this.h;
                h2aVar.k = false;
                h2aVar.l = true;
                int i5 = h2aVar.a;
                ij7.s1(i5).k4(arrayList13, true);
                ij7.s1(i5).d4(arrayList14, true);
                qm.g(i5).d(arrayList15);
                ArrayList arrayList17 = h2aVar.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                h2aVar.l();
                if (h2aVar.m) {
                    return;
                }
                f2aVar.run();
                return;
            default:
                h2a h2aVar2 = (h2a) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                ro6 ro6Var2 = (ro6) this.h;
                ArrayList arrayList22 = h2aVar2.c;
                ArrayList arrayList23 = h2aVar2.i;
                int i6 = h2aVar2.a;
                ij7.s1(i6).k4(arrayList18, true);
                ij7.s1(i6).d4(arrayList19, true);
                qm.g(i6).d(arrayList20);
                for (int i7 = 0; i7 < arrayList21.size(); i7++) {
                    h2aVar2.i(((Long) arrayList21.get(i7)).longValue());
                }
                for (int i8 = 0; i8 < ro6Var2.m(); i8++) {
                    long j2 = ro6Var2.j(i8);
                    xa7 xa7Var4 = new xa7(h2aVar2.a, (TLRPC.Message) ro6Var2.n(i8), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i9 = 0; i9 < arrayList23.size(); i9++) {
                        g2a g2aVar = (g2a) arrayList23.get(i9);
                        if (g2aVar.a == j2) {
                            g2aVar.c = xa7Var4.f1();
                            g2aVar.d = xa7Var4;
                        }
                    }
                    for (int i10 = 0; i10 < arrayList22.size(); i10++) {
                        g2a g2aVar2 = (g2a) arrayList22.get(i10);
                        if (g2aVar2.a == j2) {
                            g2aVar2.c = xa7Var4.f1();
                            g2aVar2.d = xa7Var4;
                        }
                    }
                }
                h2aVar2.k();
                return;
        }
    }

    public /* synthetic */ wf7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ wf7(o98 o98Var, TLRPC.TL_error tL_error, String str, u88 u88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = o98Var;
        this.c = tL_error;
        this.h = str;
        this.d = u88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ wf7(File file, File file2, boolean[] zArr, qmc qmcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qmcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public /* synthetic */ wf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ wf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ wf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ wf7(Runnable[] runnableArr, boolean[] zArr, jp3 jp3Var, rcc rccVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = jp3Var;
        this.e = rccVar;
        this.h = str;
        this.f = jArr;
    }
}
