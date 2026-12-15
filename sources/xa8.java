// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import androidx.car.app.IOnDoneCallback;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xa8(pf8 pf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 6;
        this.b = pf8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        qm qmVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        m99 m99Var;
        String str;
        int i;
        String str2;
        c99 c99Var;
        int i2;
        int i3;
        byte b = 4;
        vv1 vv1Var = null;
        byte b2 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                k28 k28Var = (k28) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                k28Var.run();
                pVar.K0(false);
                pVar.O0(true, false);
                break;
            case 1:
                ((p) this.b).n0((TL_account.Password) this.c, (byte[]) this.d);
                break;
            case 2:
                ((p) this.b).v0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
                break;
            case 3:
                me8 me8Var = (me8) this.b;
                ae9 ae9Var = (ae9) this.c;
                View view = (View) this.d;
                hf8 hf8Var = me8Var.a;
                hf8Var.V2 = true;
                gf8 gf8Var = hf8Var.p1;
                ImageReceiver imageReceiver2 = hf8Var.M2;
                boolean[] zArr2 = {false};
                igb igbVar = hf8Var.f0;
                igbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(igbVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                igb igbVar2 = new igb(hf8Var.getContext(), hf8Var.Y0);
                hf8Var.f0 = igbVar2;
                igbVar2.setPadding(M, M, M, M);
                hf8Var.e0.addView(hf8Var.f0, l3f.e(40, 40, 3));
                qm qmVar2 = hf8Var.P2;
                if (qmVar2 != null) {
                    qmVar2.o(hf8Var);
                    hf8Var.P2 = null;
                }
                sm smVar = hf8Var.N2;
                if (smVar != null) {
                    smVar.d(hf8Var);
                    hf8Var.N2 = null;
                }
                hf8Var.Q2 = false;
                if (ae9Var.g != 0) {
                    hf8Var.Q2 = true;
                    qm qmVar3 = new qm(2, hf8Var.d2, ae9Var.g);
                    hf8Var.P2 = qmVar3;
                    qmVar3.b(hf8Var);
                } else if (ae9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(hf8Var.d2).r.get(ae9Var.f)) != null) {
                    hf8Var.O2.Y(null, null, vt5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = wd9.a();
                    vt5 b3 = vt5.b(document3);
                    zArr = zArr2;
                    imageReceiver2.d0(b3, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    hf8Var.f0.setReaction(ae9Var);
                    if (hf8Var.e1) {
                        TL_stories.StoryItem storyItem2 = gf8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = gf8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            de9.b(null, storyItem3.sent_reaction, storyViews);
                            hf8Var.c1(true);
                        }
                    }
                    if (ae9Var.g != 0 && (qmVar = hf8Var.f0.f) != null) {
                        sm a2 = sm.a(qmVar, false, true);
                        hf8Var.N2 = a2;
                        a2.f(hf8Var);
                    }
                    hf8Var.t1.i0(hf8Var.c1, gf8Var.a, ae9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    hf8Var.getLocationInWindow(iArr2);
                    hf8Var.X2 = iArr[0] - iArr2[0];
                    hf8Var.Y2 = iArr[1] - iArr2[1];
                    hf8Var.Z2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hf8Var.W2 = 0.0f;
                    hf8Var.invalidate();
                    igb igbVar3 = hf8Var.f0;
                    igbVar3.setAllowDrawReaction(false);
                    imageReceiver = igbVar3.e;
                    if (ae9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) sy6.d0(ilc.t0).r.get(ae9Var.f)) != null) {
                        imageReceiver.d0(vt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat.addUpdateListener(new hl(me8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(me8Var, zArr, igbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    hf8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                hf8Var.f0.setReaction(ae9Var);
                if (hf8Var.e1) {
                }
                if (ae9Var.g != 0) {
                    sm a22 = sm.a(qmVar, false, true);
                    hf8Var.N2 = a22;
                    a22.f(hf8Var);
                }
                hf8Var.t1.i0(hf8Var.c1, gf8Var.a, ae9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                hf8Var.getLocationInWindow(iArr22);
                hf8Var.X2 = iArr3[0] - iArr22[0];
                hf8Var.Y2 = iArr3[1] - iArr22[1];
                hf8Var.Z2 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                hf8Var.W2 = 0.0f;
                hf8Var.invalidate();
                igb igbVar32 = hf8Var.f0;
                igbVar32.setAllowDrawReaction(false);
                imageReceiver = igbVar32.e;
                if (ae9Var.g == 0) {
                    imageReceiver.d0(vt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.M(0);
                }
                ofFloat2.addUpdateListener(new hl(me8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(me8Var, zArr, igbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                hf8Var.Q0(false);
                break;
            case 4:
                rfb rfbVar = (rfb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                cnc cncVar = (cnc) this.d;
                while (b2 < rfbVar.i.size()) {
                    db7 db7Var = (db7) rfbVar.i.get(b2);
                    if (db7Var != null && (storyItem = db7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        cncVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                cncVar.a(null);
                break;
            case 5:
                cf8 cf8Var = (cf8) this.b;
                s83 s83Var = (s83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                hf8 hf8Var2 = cf8Var.x;
                dk.P(hf8Var2.getContext(), null, s83Var, new hd8(cf8Var, storyItem5, s83Var, r9 ? (byte) 1 : (byte) 0));
                cf8 cf8Var2 = hf8Var2.U0;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                    break;
                }
                break;
            case 6:
                pf8 pf8Var = (pf8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    pf8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = oj7.s1(pf8Var.a).N0(pf8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = pf8Var.n1;
                    }
                    pf8Var.k1.setLink(pf8Var.n1.link);
                }
                pf8Var.m1 = false;
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                ri8 ri8Var = (ri8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                bm.r(ri8Var);
                bm.g3(ri8Var, 800L);
                break;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                yt5 yt5Var = (yt5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                yt5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                lj8 lj8Var = (lj8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.x3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.D2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    lj8Var.run();
                    break;
                }
                break;
            case 10:
                ll8 ll8Var = (ll8) this.b;
                ll8 ll8Var2 = (ll8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = ll8Var.d;
                if (photoViewer4.E != null && ll8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = ll8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z = photoViewer5.r8;
                    PhotoViewer photoViewer6 = ll8Var.d;
                    if (z) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.S2();
                        if (ll8Var.d.f8 > ll8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = ll8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = ll8Var.d;
                        if (!photoViewer8.I4) {
                            voc vocVar = photoViewer8.k1;
                            r9 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = ll8Var.d;
                            vocVar.a(Math.min(photoViewer9.l8, ll8Var.d.m8), r9, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(ll8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(ll8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(ll8Var.d.k8);
                            sb.append(" r = ");
                            o40.q(ll8Var.d.i8, sb);
                        }
                        ll8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, ll8Var.d.m8), false, photoViewer6.r);
                        }
                        ll8Var.d.g8 = 0;
                    }
                    ll8Var.d.P2();
                    ll8Var.d.J2();
                    break;
                }
                break;
            case 11:
                pv pvVar = (pv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                jl8 jl8Var = (jl8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + jl8Var.x).put("platform", "DESKTOP"))).put("videoId", jl8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (jl8Var.I == 0) {
                                    jl8Var.s = optString;
                                    break;
                                } else {
                                    jl8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
                break;
            case 12:
                gr8 gr8Var = (gr8) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                db7 db7Var2 = gr8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (db7Var2 != null && (message = db7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    db7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = db7Var2;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.h = true;
                    vv1Var.e = bArr2;
                    vv1Var.f();
                }
                gw1Var.dc(db7Var2, vv1Var);
                gr8Var.b(false);
                break;
            case 13:
                sr8 sr8Var = (sr8) this.b;
                rr8 rr8Var = (rr8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (sr8Var.isShowing()) {
                    sr8Var.q1.remove(rr8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        oj7.s1(sr8Var.a).k4(tL_messages_votesList.users, false);
                        rr8Var.b.addAll(tL_messages_votesList.votes);
                        rr8Var.c = tL_messages_votesList.next_offset;
                        sr8Var.y0(null);
                        sr8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    m41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    n4c.x(null, 2131743437, m41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.s7;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i5);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (bf2.T(profileActivity.F2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.v2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = ilc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.k4(true, false);
                break;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.s7;
                if (bm.g(str5)) {
                    m41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 17:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                yr1 yr1Var = (yr1) this.c;
                gw1 gw1Var2 = (gw1) this.d;
                RectF rectF3 = ProfileActivity.s7;
                w92 w92Var = yr1Var.e;
                ViewGroup viewGroup = (ViewGroup) gw1Var2.fragmentView;
                RectF rectF4 = ktc.h;
                ktc.c(w92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.d2();
                break;
            case 18:
                m41.D((ih1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 19:
                opa opaVar = (opa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                opaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 20:
                i39 i39Var = (i39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                m35 m35Var = (m35) this.d;
                if (!i39Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    m35Var.d(false, true);
                    i39Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                m35Var.i(savedStarGift, true, i39Var.d);
                i39Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = i39Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(i39Var.b).sendRequest(savestargift, null);
                break;
            case 21:
                i39 i39Var2 = (i39) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                v06 v06Var = (v06) this.d;
                opa opaVar2 = i39Var2.a;
                opaVar2.e.k(i39Var2.e.d, savedStarGift2);
                v06Var.v();
                opaVar2.r();
                TL_stars.TL_starGiftCollection c = opaVar2.e.c(i39Var2.e.d);
                if (c != null) {
                    m41.b0(opaVar2.a).R(savedStarGift2.gift.getDocument(), bm.V2(ki6.a0(null, null, 2131749985, v4b.p1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 22:
                a59 a59Var = (a59) this.b;
                a59Var.V = new u49((e) this.c, (TL_wallet.card) this.d, b2);
                a59Var.dismiss();
                break;
            case 23:
                y89 y89Var = (y89) this.b;
                w79 w79Var = (w79) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = w79Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (m99Var = y89Var.d) != null && !y89Var.isFinished) {
                    k99 k99Var = m99Var.n;
                    if (k99Var != null && k99Var.a == 0 && (i3 = k99Var.f) >= 0) {
                        String[] strArr = we0.a;
                        if (i3 < strArr.length) {
                            str = strArr[i3];
                            i = m99Var.N7;
                            if (i >= 0) {
                                String[] strArr2 = we0.a;
                                if (i < strArr2.length) {
                                    str2 = strArr2[i];
                                    if (we0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i2 = 0;
                                            while (true) {
                                                String[] strArr3 = we0.a;
                                                if (i2 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i2])) {
                                                        i2++;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = m99.G9;
                                        m99Var.N7 = i2;
                                        if (str != null) {
                                            if (m99Var.r != null) {
                                                m99Var.r = null;
                                                m99Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = we0.a;
                                                if (i4 >= strArr4.length) {
                                                    i4 = m99.G9;
                                                } else if (!str.equals(strArr4[i4])) {
                                                    i4++;
                                                }
                                            }
                                            m99Var.n = m99.t(i4);
                                            c09 c09Var = m99Var.c;
                                            if (c09Var != null) {
                                                ((y89) c09Var.b).a0();
                                            }
                                        }
                                        m99Var.invalidate();
                                    }
                                    c99Var = y89Var.e;
                                    if (c99Var != null && !c99Var.F) {
                                        if (c99Var.E) {
                                            c99Var.j();
                                            break;
                                        } else if (!c99Var.y) {
                                            TLRPC.ShareTheme shareTheme = c99Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                c99Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (we0.a(arrayList3)) {
                            }
                            c99Var = y89Var.e;
                            if (c99Var != null) {
                            }
                        }
                    }
                    str = null;
                    i = m99Var.N7;
                    if (i >= 0) {
                    }
                    str2 = null;
                    if (we0.a(arrayList3)) {
                    }
                    c99Var = y89Var.e;
                    if (c99Var != null) {
                    }
                }
                break;
            case 24:
                m99 m99Var2 = (m99) this.b;
                j99 j99Var = (j99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!j99Var.G && bitmap2 != null) {
                    j99Var.D = bitmap2;
                    m99Var2.invalidate();
                    break;
                }
                break;
            case 25:
                s96 s96Var = (s96) this.b;
                fj9 fj9Var = (fj9) this.c;
                String str7 = (String) this.d;
                if (s96Var != null) {
                    try {
                        if (((ca6) s96Var).b.compareTo(r96.c) >= 0) {
                            fj9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + fj9Var);
            case 26:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new hd8(iOnDoneCallback, ((fj9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    vrb.c(e4);
                    return;
                }
            case 27:
                km9 km9Var = (km9) this.b;
                HashMap hashMap = (HashMap) this.c;
                b15 b15Var = (b15) this.d;
                km9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                am9 am9Var = km9Var.d;
                ArrayList arrayList5 = am9Var.g;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document4 = stargiftattributemodel.document;
                    if (document4 != null) {
                        x05 x05Var = new x05();
                        long j = document4.id;
                        x05Var.a = j;
                        x05Var.b = stargiftattributemodel.name;
                        x05Var.d = document4;
                        Integer num = (Integer) am9Var.n.get(Long.valueOf(j));
                        x05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        x05Var.f = v4b.v1(stargiftattributemodel.rarity, numArr);
                        x05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        x05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(x05Var);
                    }
                }
                b15Var.D0(arrayList4);
                break;
            case 28:
                km9 km9Var2 = (km9) this.b;
                v06 v06Var2 = (v06) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                am9 am9Var2 = km9Var2.d;
                v06Var2.G0 = true;
                yi2 yi2Var = km9Var2.s;
                if (yi2Var != null) {
                    yi2Var.a(am9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(am9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(am9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(am9Var2.u);
                    break;
                }
                break;
            default:
                jk5 jk5Var = (jk5) this.b;
                float[] fArr = (float[]) this.c;
                pn9 pn9Var = (pn9) this.d;
                gg9 gg9Var = jk5Var.j1;
                float d2 = g37.d((gg9Var.computeVerticalScrollRange() - gg9Var.computeVerticalScrollExtent()) - gg9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != d2) {
                    fArr[0] = d2;
                    pn9Var.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xa8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
