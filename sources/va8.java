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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ va8(nf8 nf8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 6;
        this.b = nf8Var;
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
        k99 k99Var;
        String str;
        int i;
        String str2;
        a99 a99Var;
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
                h28 h28Var = (h28) this.d;
                pVar.getClass();
                pVar.F0 = tL_payments_validatedRequestedInfo;
                h28Var.run();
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
                ke8 ke8Var = (ke8) this.b;
                yd9 yd9Var = (yd9) this.c;
                View view = (View) this.d;
                ff8 ff8Var = ke8Var.a;
                ff8Var.V2 = true;
                ef8 ef8Var = ff8Var.p1;
                ImageReceiver imageReceiver2 = ff8Var.M2;
                boolean[] zArr2 = {false};
                ggb ggbVar = ff8Var.f0;
                ggbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new pl(ggbVar, (byte) 2)).setDuration(150L).start();
                int M = bm.M(8.0f);
                ggb ggbVar2 = new ggb(ff8Var.getContext(), ff8Var.Y0);
                ff8Var.f0 = ggbVar2;
                ggbVar2.setPadding(M, M, M, M);
                ff8Var.e0.addView(ff8Var.f0, j3f.e(40, 40, 3));
                qm qmVar2 = ff8Var.P2;
                if (qmVar2 != null) {
                    qmVar2.o(ff8Var);
                    ff8Var.P2 = null;
                }
                sm smVar = ff8Var.N2;
                if (smVar != null) {
                    smVar.d(ff8Var);
                    ff8Var.N2 = null;
                }
                ff8Var.Q2 = false;
                if (yd9Var.g != 0) {
                    ff8Var.Q2 = true;
                    qm qmVar3 = new qm(2, ff8Var.d2, yd9Var.g);
                    ff8Var.P2 = qmVar3;
                    qmVar3.b(ff8Var);
                } else if (yd9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(ff8Var.d2).r.get(yd9Var.f)) != null) {
                    ff8Var.O2.Y(null, null, tt5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document3 = tL_availableReaction.around_animation;
                    String a = ud9.a();
                    tt5 b3 = tt5.b(document3);
                    zArr = zArr2;
                    imageReceiver2.d0(b3, a, null, null, null, 0);
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().J(0, false, true);
                    }
                    ff8Var.f0.setReaction(yd9Var);
                    if (ff8Var.e1) {
                        TL_stories.StoryItem storyItem2 = ef8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = ef8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            be9.b(null, storyItem3.sent_reaction, storyViews);
                            ff8Var.c1(true);
                        }
                    }
                    if (yd9Var.g != 0 && (qmVar = ff8Var.f0.f) != null) {
                        sm a2 = sm.a(qmVar, false, true);
                        ff8Var.N2 = a2;
                        a2.f(ff8Var);
                    }
                    ff8Var.t1.i0(ff8Var.c1, ef8Var.a, yd9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    ff8Var.getLocationInWindow(iArr2);
                    ff8Var.X2 = iArr[0] - iArr2[0];
                    ff8Var.Y2 = iArr[1] - iArr2[1];
                    ff8Var.Z2 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ff8Var.W2 = 0.0f;
                    ff8Var.invalidate();
                    ggb ggbVar3 = ff8Var.f0;
                    ggbVar3.setAllowDrawReaction(false);
                    imageReceiver = ggbVar3.e;
                    if (yd9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) qy6.d0(glc.t0).r.get(yd9Var.f)) != null) {
                        imageReceiver.d0(tt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.M(0);
                    }
                    ofFloat.addUpdateListener(new hl(ke8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(ke8Var, zArr, ggbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    ff8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                ff8Var.f0.setReaction(yd9Var);
                if (ff8Var.e1) {
                }
                if (yd9Var.g != 0) {
                    sm a22 = sm.a(qmVar, false, true);
                    ff8Var.N2 = a22;
                    a22.f(ff8Var);
                }
                ff8Var.t1.i0(ff8Var.c1, ef8Var.a, yd9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                ff8Var.getLocationInWindow(iArr22);
                ff8Var.X2 = iArr3[0] - iArr22[0];
                ff8Var.Y2 = iArr3[1] - iArr22[1];
                ff8Var.Z2 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ff8Var.W2 = 0.0f;
                ff8Var.invalidate();
                ggb ggbVar32 = ff8Var.f0;
                ggbVar32.setAllowDrawReaction(false);
                imageReceiver = ggbVar32.e;
                if (yd9Var.g == 0) {
                    imageReceiver.d0(tt5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.M(0);
                }
                ofFloat2.addUpdateListener(new hl(ke8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(ke8Var, zArr, ggbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                ff8Var.Q0(false);
                break;
            case 4:
                pfb pfbVar = (pfb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                zmc zmcVar = (zmc) this.d;
                while (b2 < pfbVar.i.size()) {
                    bb7 bb7Var = (bb7) pfbVar.i.get(b2);
                    if (bb7Var != null && (storyItem = bb7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        zmcVar.a(document2);
                        break;
                    } else {
                        b2++;
                    }
                }
                zmcVar.a(null);
                break;
            case 5:
                af8 af8Var = (af8) this.b;
                s83 s83Var = (s83) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                ff8 ff8Var2 = af8Var.x;
                dk.P(ff8Var2.getContext(), null, s83Var, new fd8(af8Var, storyItem5, s83Var, r9 ? (byte) 1 : (byte) 0));
                af8 af8Var2 = ff8Var2.U0;
                if (af8Var2 != null) {
                    af8Var2.a();
                    break;
                }
                break;
            case 6:
                nf8 nf8Var = (nf8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    nf8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = mj7.s1(nf8Var.a).N0(nf8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = nf8Var.n1;
                    }
                    nf8Var.k1.setLink(nf8Var.n1.link);
                }
                nf8Var.m1 = false;
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                pi8 pi8Var = (pi8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                bm.r(pi8Var);
                bm.g3(pi8Var, 800L);
                break;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                wt5 wt5Var = (wt5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                wt5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                jj8 jj8Var = (jj8) this.d;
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
                    jj8Var.run();
                    break;
                }
                break;
            case 10:
                jl8 jl8Var = (jl8) this.b;
                jl8 jl8Var2 = (jl8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = jl8Var.d;
                if (photoViewer4.E != null && jl8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr4[5];
                    photoViewer4.p8 = iArr4[4];
                    photoViewer4.q8 = iArr4[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = jl8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z = photoViewer5.r8;
                    PhotoViewer photoViewer6 = jl8Var.d;
                    if (z) {
                        photoViewer6.i8 = iArr4[8];
                        photoViewer6.S2();
                        if (jl8Var.d.f8 > jl8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = jl8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = jl8Var.d;
                        if (!photoViewer8.I4) {
                            soc socVar = photoViewer8.k1;
                            r9 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = jl8Var.d;
                            socVar.a(Math.min(photoViewer9.l8, jl8Var.d.m8), r9, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(jl8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(jl8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(jl8Var.d.k8);
                            sb.append(" r = ");
                            o40.q(jl8Var.d.i8, sb);
                        }
                        jl8Var.d.V7.invalidate();
                    } else {
                        if (!photoViewer6.I4) {
                            photoViewer6.k1.a(Math.min(photoViewer6.l8, jl8Var.d.m8), false, photoViewer6.r);
                        }
                        jl8Var.d.g8 = 0;
                    }
                    jl8Var.d.P2();
                    jl8Var.d.J2();
                    break;
                }
                break;
            case 11:
                pv pvVar = (pv) this.b;
                String str4 = (String) this.c;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                gl8 gl8Var = (gl8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + gl8Var.x).put("platform", "DESKTOP"))).put("videoId", gl8Var.x).toString().getBytes("UTF-8"));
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
                                if (gl8Var.I == 0) {
                                    gl8Var.s = optString;
                                    break;
                                } else {
                                    gl8Var.g(optString);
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
                er8 er8Var = (er8) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                bb7 bb7Var2 = er8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (bb7Var2 != null && (message = bb7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    bb7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = bb7Var2;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.h = true;
                    vv1Var.e = bArr2;
                    vv1Var.f();
                }
                gw1Var.dc(bb7Var2, vv1Var);
                er8Var.b(false);
                break;
            case 13:
                qr8 qr8Var = (qr8) this.b;
                pr8 pr8Var = (pr8) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (qr8Var.isShowing()) {
                    qr8Var.q1.remove(pr8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        mj7.s1(qr8Var.a).k4(tL_messages_votesList.users, false);
                        pr8Var.b.addAll(tL_messages_votesList.votes);
                        pr8Var.c = tL_messages_votesList.next_offset;
                        qr8Var.y0(null);
                        qr8Var.i1.X(true);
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
                    l4c.x(null, 2131743437, m41.b0(premiumPreviewFragment), null);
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
                            tL_chatParticipant.inviter_id = glc.h(profileActivity.getAccountInstance().a).n;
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
                RectF rectF4 = itc.h;
                itc.c(w92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.d2();
                break;
            case 18:
                m41.D((ih1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 19:
                mpa mpaVar = (mpa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                mpaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 20:
                g39 g39Var = (g39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                k35 k35Var = (k35) this.d;
                if (!g39Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    k35Var.d(false, true);
                    g39Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                k35Var.i(savedStarGift, true, g39Var.d);
                g39Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = g39Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(g39Var.b).sendRequest(savestargift, null);
                break;
            case 21:
                g39 g39Var2 = (g39) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                t06 t06Var = (t06) this.d;
                mpa mpaVar2 = g39Var2.a;
                mpaVar2.e.k(g39Var2.e.d, savedStarGift2);
                t06Var.v();
                mpaVar2.r();
                TL_stars.TL_starGiftCollection c = mpaVar2.e.c(g39Var2.e.d);
                if (c != null) {
                    m41.b0(mpaVar2.a).R(savedStarGift2.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131749985, t4b.p1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 22:
                y49 y49Var = (y49) this.b;
                y49Var.V = new s49((e) this.c, (TL_wallet.card) this.d, b2);
                y49Var.dismiss();
                break;
            case 23:
                w89 w89Var = (w89) this.b;
                u79 u79Var = (u79) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = u79Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (k99Var = w89Var.d) != null && !w89Var.isFinished) {
                    i99 i99Var = k99Var.n;
                    if (i99Var != null && i99Var.a == 0 && (i3 = i99Var.f) >= 0) {
                        String[] strArr = we0.a;
                        if (i3 < strArr.length) {
                            str = strArr[i3];
                            i = k99Var.N7;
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
                                        i2 = k99.G9;
                                        k99Var.N7 = i2;
                                        if (str != null) {
                                            if (k99Var.r != null) {
                                                k99Var.r = null;
                                                k99Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = we0.a;
                                                if (i4 >= strArr4.length) {
                                                    i4 = k99.G9;
                                                } else if (!str.equals(strArr4[i4])) {
                                                    i4++;
                                                }
                                            }
                                            k99Var.n = k99.t(i4);
                                            a09 a09Var = k99Var.c;
                                            if (a09Var != null) {
                                                ((w89) a09Var.b).a0();
                                            }
                                        }
                                        k99Var.invalidate();
                                    }
                                    a99Var = w89Var.e;
                                    if (a99Var != null && !a99Var.F) {
                                        if (a99Var.E) {
                                            a99Var.j();
                                            break;
                                        } else if (!a99Var.y) {
                                            TLRPC.ShareTheme shareTheme = a99Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                a99Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (we0.a(arrayList3)) {
                            }
                            a99Var = w89Var.e;
                            if (a99Var != null) {
                            }
                        }
                    }
                    str = null;
                    i = k99Var.N7;
                    if (i >= 0) {
                    }
                    str2 = null;
                    if (we0.a(arrayList3)) {
                    }
                    a99Var = w89Var.e;
                    if (a99Var != null) {
                    }
                }
                break;
            case 24:
                k99 k99Var2 = (k99) this.b;
                h99 h99Var = (h99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!h99Var.G && bitmap2 != null) {
                    h99Var.D = bitmap2;
                    k99Var2.invalidate();
                    break;
                }
                break;
            case 25:
                q96 q96Var = (q96) this.b;
                dj9 dj9Var = (dj9) this.c;
                String str7 = (String) this.d;
                if (q96Var != null) {
                    try {
                        if (((aa6) q96Var).b.compareTo(p96.c) >= 0) {
                            dj9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + dj9Var);
            case 26:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str8 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new fd8(iOnDoneCallback, ((dj9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    trb.c(e4);
                    return;
                }
            case 27:
                im9 im9Var = (im9) this.b;
                HashMap hashMap = (HashMap) this.c;
                z05 z05Var = (z05) this.d;
                im9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                yl9 yl9Var = im9Var.d;
                ArrayList arrayList5 = yl9Var.g;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document4 = stargiftattributemodel.document;
                    if (document4 != null) {
                        v05 v05Var = new v05();
                        long j = document4.id;
                        v05Var.a = j;
                        v05Var.b = stargiftattributemodel.name;
                        v05Var.d = document4;
                        Integer num = (Integer) yl9Var.n.get(Long.valueOf(j));
                        v05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        v05Var.f = t4b.v1(stargiftattributemodel.rarity, numArr);
                        v05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        v05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(v05Var);
                    }
                }
                z05Var.D0(arrayList4);
                break;
            case 28:
                im9 im9Var2 = (im9) this.b;
                t06 t06Var2 = (t06) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                yl9 yl9Var2 = im9Var2.d;
                t06Var2.G0 = true;
                yi2 yi2Var = im9Var2.s;
                if (yi2Var != null) {
                    yi2Var.a(yl9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(yl9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(yl9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(yl9Var2.u);
                    break;
                }
                break;
            default:
                hk5 hk5Var = (hk5) this.b;
                float[] fArr = (float[]) this.c;
                nn9 nn9Var = (nn9) this.d;
                eg9 eg9Var = hk5Var.j1;
                float d2 = e37.d((eg9Var.computeVerticalScrollRange() - eg9Var.computeVerticalScrollExtent()) - eg9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != d2) {
                    fArr[0] = d2;
                    nn9Var.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ va8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
