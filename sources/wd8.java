// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wd8(de8 de8Var, g83 g83Var, TL_stories.StoryItem storyItem) {
        this.a = (byte) 1;
        this.c = de8Var;
        this.d = g83Var;
        this.b = storyItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x040e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        int i;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        boolean z;
        o89 o89Var;
        String str;
        int i2;
        String str2;
        e89 e89Var;
        int i3;
        int i4;
        boolean z2;
        byte b = 4;
        zv1 zv1Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                eeb eebVar = (eeb) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                glc glcVar = (glc) this.d;
                while (i5 < eebVar.i.size()) {
                    pa7 pa7Var = (pa7) eebVar.i.get(i5);
                    if (pa7Var != null && (storyItem = pa7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        glcVar.a(document2);
                        break;
                    } else {
                        i5++;
                    }
                }
                glcVar.a(null);
                break;
            case 1:
                de8 de8Var = (de8) this.c;
                g83 g83Var = (g83) this.d;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                ie8 ie8Var = de8Var.x;
                dk.P(ie8Var.getContext(), null, g83Var, new ic8((Object) de8Var, (Object) storyItem3, (Object) g83Var, (byte) 1));
                de8 de8Var2 = ie8Var.T0;
                if (de8Var2 != null) {
                    de8Var2.a();
                    break;
                }
                break;
            case 2:
                qe8 qe8Var = (qe8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                if (tL_error == null) {
                    qe8Var.n1 = (TLRPC.TL_chatInviteExported) tLObject;
                    TLRPC.ChatFull N0 = xi7.s1(qe8Var.a).N0(qe8Var.l1);
                    if (N0 != null) {
                        N0.exported_invite = qe8Var.n1;
                    }
                    qe8Var.k1.setLink(qe8Var.n1.link);
                }
                qe8Var.m1 = false;
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                th8 th8Var = (th8) this.d;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.B4.f0(bitmap);
                photoViewer.s5.setUndoCutState(true);
                photoViewer.k2(true, true);
                bm.r(th8Var);
                bm.g3(th8Var, 800L);
                break;
            case 4:
                PhotoViewer photoViewer2 = (PhotoViewer) this.c;
                zs5 zs5Var = (zs5) this.b;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                zs5Var.a();
                if (str3.equals(photoViewer2.B4.R)) {
                    photoViewer2.v4 = (byte) 2;
                    photoViewer2.w4 = str3;
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) this.c;
                boolean[] zArr = (boolean[]) this.b;
                ni8 ni8Var = (ni8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!zArr[0]) {
                    ImageView imageView = photoViewer3.x3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.D2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr[0] = true;
                    ni8Var.run();
                    break;
                }
                break;
            case 6:
                ok8 ok8Var = (ok8) this.c;
                ok8 ok8Var2 = (ok8) this.b;
                int[] iArr = (int[]) this.d;
                PhotoViewer photoViewer4 = ok8Var.d;
                if (photoViewer4.E != null && ok8Var2 == photoViewer4.E8) {
                    photoViewer4.E8 = null;
                    photoViewer4.x8 = iArr[5];
                    photoViewer4.p8 = iArr[4];
                    photoViewer4.q8 = iArr[7];
                    float f = photoViewer4.n8 / 8;
                    PhotoViewer photoViewer5 = ok8Var.d;
                    photoViewer4.y8 = (long) ((f * photoViewer5.p8) / 1000.0f);
                    boolean z3 = photoViewer5.r8;
                    PhotoViewer photoViewer6 = ok8Var.d;
                    if (z3) {
                        photoViewer6.i8 = iArr[8];
                        photoViewer6.S2();
                        if (ok8Var.d.f8 > ok8Var.d.g8 - 1) {
                            PhotoViewer photoViewer7 = ok8Var.d;
                            photoViewer7.f8 = photoViewer7.g8 - 1;
                        }
                        PhotoViewer photoViewer8 = ok8Var.d;
                        if (!photoViewer8.I4) {
                            anc ancVar = photoViewer8.k1;
                            boolean z4 = photoViewer8.g8 > 1;
                            PhotoViewer photoViewer9 = ok8Var.d;
                            ancVar.a(Math.min(photoViewer9.l8, ok8Var.d.m8), z4, photoViewer9.r);
                        }
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(ok8Var.d.g8);
                            sb.append(" w = ");
                            sb.append(ok8Var.d.j8);
                            sb.append(" h = ");
                            sb.append(ok8Var.d.k8);
                            sb.append(" r = ");
                            k10.q(ok8Var.d.i8, sb);
                        }
                        ok8Var.d.V7.invalidate();
                    } else {
                        if (photoViewer6.I4) {
                            i = 0;
                        } else {
                            anc ancVar2 = photoViewer6.k1;
                            boolean z5 = photoViewer6.r;
                            int min = Math.min(photoViewer6.l8, ok8Var.d.m8);
                            i = 0;
                            ancVar2.a(min, false, z5);
                        }
                        ok8Var.d.g8 = i;
                    }
                    ok8Var.d.P2();
                    ok8Var.d.J2();
                    break;
                }
                break;
            case 7:
                pv pvVar = (pv) this.c;
                String str4 = (String) this.b;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.d;
                lk8 lk8Var = (lk8) pvVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + lk8Var.x).put("platform", "DESKTOP"))).put("videoId", lk8Var.x).toString().getBytes("UTF-8"));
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
                                if (lk8Var.I == 0) {
                                    lk8Var.s = optString;
                                    break;
                                } else {
                                    lk8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            case 8:
                kq8 kq8Var = (kq8) this.c;
                kw1 kw1Var = (kw1) this.b;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                pa7 pa7Var2 = kq8Var.I;
                byte[] bArr2 = pollAnswer.option;
                if (pa7Var2 != null && (message = pa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    pa7.B0(message);
                    zv1Var = new zv1();
                    zv1Var.a = pa7Var2;
                    zv1Var.b = -1;
                    zv1Var.c = -1;
                    zv1Var.h = true;
                    zv1Var.e = bArr2;
                    zv1Var.f();
                }
                kw1Var.fc(pa7Var2, zv1Var);
                kq8Var.b(false);
                break;
            case 9:
                wq8 wq8Var = (wq8) this.c;
                vq8 vq8Var = (vq8) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (wq8Var.isShowing()) {
                    wq8Var.q1.remove(vq8Var);
                    if (tLObject2 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject2;
                        xi7.s1(wq8Var.a).k4(tL_messages_votesList.users, false);
                        vq8Var.b.addAll(tL_messages_votesList.votes);
                        vq8Var.c = tL_messages_votesList.next_offset;
                        wq8Var.y0(null);
                        wq8Var.i1.X(true);
                        break;
                    }
                }
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error2 != null) {
                    m41.e0(tL_error2);
                    break;
                } else if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    kwb.x(null, 2131743467, m41.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.s7;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i6);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.v2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (we2.T(profileActivity.F2)) {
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
                            tL_chatParticipant.inviter_id = njc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.v2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.v2.participants_count++;
                        profileActivity.getMessagesController().j4(user, false, false);
                    }
                }
                profileActivity.j4(true, false);
                break;
            case 12:
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                String str5 = (String) this.b;
                String str6 = (String) this.d;
                RectF rectF2 = ProfileActivity.s7;
                if (bm.g(str5)) {
                    m41.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity3 = (ProfileActivity) this.c;
                cs1 cs1Var = (cs1) this.b;
                kw1 kw1Var2 = (kw1) this.d;
                RectF rectF3 = ProfileActivity.s7;
                y92 y92Var = cs1Var.e;
                ViewGroup viewGroup = (ViewGroup) kw1Var2.fragmentView;
                RectF rectF4 = prc.h;
                prc.c(y92Var, viewGroup, rectF4);
                profileActivity3.C6 = rectF4.left;
                profileActivity3.c2();
                break;
            case 14:
                m41.D((hh1) this.c, (TLRPC.User) this.b, ((TLRPC.Chat) this.d).title).j();
                break;
            case 15:
                goa goaVar = (goa) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                e eVar = (e) this.d;
                goaVar.J = -1;
                if (tL_error3 != null) {
                    m41.b0(eVar).g0(tL_error3, false);
                    break;
                }
                break;
            case 16:
                k29 k29Var = (k29) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.b;
                u25 u25Var = (u25) this.d;
                if (k29Var.d || !savedStarGift.pinned_to_top || savedStarGift.unsaved) {
                    z = true;
                } else {
                    z = true;
                    u25Var.d(false, true);
                    k29Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved ^= z;
                u25Var.i(savedStarGift, z, k29Var.d);
                k29Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                savestargift.stargift = k29Var.e.h(savedStarGift);
                savestargift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(k29Var.b).sendRequest(savestargift, null);
                break;
            case 17:
                k29 k29Var2 = (k29) this.c;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.b;
                wz5 wz5Var = (wz5) this.d;
                goa goaVar2 = k29Var2.a;
                goaVar2.e.k(k29Var2.e.d, savedStarGift2);
                wz5Var.v();
                goaVar2.r();
                TL_stars.TL_starGiftCollection c = goaVar2.e.c(k29Var2.e.d);
                if (c != null) {
                    m41.b0(goaVar2.a).R(savedStarGift2.gift.getDocument(), bm.V2(kh6.a0(null, null, 2131749988, h3b.o1(savedStarGift2.gift), c.title))).j();
                    break;
                }
                break;
            case 18:
                d49 d49Var = (d49) this.c;
                d49Var.V = new x39((e) this.b, (TL_wallet.card) this.d, (byte) 0);
                d49Var.dismiss();
                break;
            case 19:
                a89 a89Var = (a89) this.c;
                z69 z69Var = (z69) this.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = z69Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList3 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList3 != null && arrayList3 != arrayList2 && (o89Var = a89Var.d) != null && !a89Var.isFinished) {
                    m89 m89Var = o89Var.n;
                    if (m89Var != null && m89Var.a == 0 && (i4 = m89Var.f) >= 0) {
                        String[] strArr = ve0.a;
                        if (i4 < strArr.length) {
                            str = strArr[i4];
                            i2 = o89Var.N7;
                            if (i2 >= 0) {
                                String[] strArr2 = ve0.a;
                                if (i2 < strArr2.length) {
                                    str2 = strArr2[i2];
                                    if (ve0.a(arrayList3)) {
                                        if (str2 != null) {
                                            i3 = 0;
                                            while (true) {
                                                String[] strArr3 = ve0.a;
                                                if (i3 < strArr3.length) {
                                                    if (!str2.equals(strArr3[i3])) {
                                                        i3++;
                                                    }
                                                }
                                            }
                                        }
                                        i3 = o89.G9;
                                        o89Var.N7 = i3;
                                        if (str != null) {
                                            if (o89Var.r != null) {
                                                o89Var.r = null;
                                                o89Var.s = 1.0f;
                                            }
                                            int i7 = 0;
                                            while (true) {
                                                String[] strArr4 = ve0.a;
                                                if (i7 >= strArr4.length) {
                                                    i7 = o89.G9;
                                                } else if (!str.equals(strArr4[i7])) {
                                                    i7++;
                                                }
                                            }
                                            o89Var.n = o89.t(i7);
                                            n19 n19Var = o89Var.c;
                                            if (n19Var != null) {
                                                ((a89) n19Var.b).Z();
                                            }
                                        }
                                        o89Var.invalidate();
                                    }
                                    e89Var = a89Var.e;
                                    if (e89Var != null && !e89Var.F) {
                                        if (e89Var.E) {
                                            e89Var.j();
                                            break;
                                        } else if (!e89Var.y) {
                                            TLRPC.ShareTheme shareTheme = e89Var.I;
                                            if ((shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) && (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) != 0) {
                                                e89Var.a(shareTheme);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            if (ve0.a(arrayList3)) {
                            }
                            e89Var = a89Var.e;
                            if (e89Var != null) {
                            }
                        }
                    }
                    str = null;
                    i2 = o89Var.N7;
                    if (i2 >= 0) {
                    }
                    str2 = null;
                    if (ve0.a(arrayList3)) {
                    }
                    e89Var = a89Var.e;
                    if (e89Var != null) {
                    }
                }
                break;
            case 20:
                o89 o89Var2 = (o89) this.c;
                l89 l89Var = (l89) this.b;
                Bitmap bitmap2 = (Bitmap) this.d;
                if (!l89Var.G && bitmap2 != null) {
                    l89Var.D = bitmap2;
                    o89Var2.invalidate();
                    break;
                }
                break;
            case 21:
                t86 t86Var = (t86) this.c;
                gi9 gi9Var = (gi9) this.b;
                String str7 = (String) this.d;
                if (t86Var != null) {
                    try {
                        if (((d96) t86Var).b.compareTo(s86.c) >= 0) {
                            gi9Var.a();
                            break;
                        }
                    } catch (d51 e2) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str7), e2);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + gi9Var);
            case 22:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str8 = (String) this.b;
                try {
                    androidx.car.app.utils.e.d(str8.concat(" onSuccess"), new ic8(iOnDoneCallback, ((gi9) this.d).a(), str8, b));
                    break;
                } catch (d51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e3);
                    return;
                } catch (RuntimeException e4) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str8, e4);
                    bqb.f(e4);
                    return;
                }
            case 23:
                jl9 jl9Var = (jl9) this.c;
                HashMap hashMap = (HashMap) this.b;
                g05 g05Var = (g05) this.d;
                jl9Var.getClass();
                ArrayList arrayList4 = new ArrayList();
                al9 al9Var = jl9Var.d;
                ArrayList arrayList5 = al9Var.g;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj = arrayList5.get(i8);
                    i8++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document3 = stargiftattributemodel.document;
                    if (document3 != null) {
                        c05 c05Var = new c05();
                        long j = document3.id;
                        c05Var.a = j;
                        c05Var.b = stargiftattributemodel.name;
                        c05Var.d = document3;
                        Integer num = (Integer) al9Var.n.get(Long.valueOf(j));
                        c05Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        c05Var.f = h3b.u1(stargiftattributemodel.rarity, numArr);
                        c05Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        c05Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList4.add(c05Var);
                    }
                }
                g05Var.D0(arrayList4);
                break;
            case 24:
                jl9 jl9Var2 = (jl9) this.c;
                wz5 wz5Var2 = (wz5) this.b;
                c8[] c8VarArr = (c8[]) this.d;
                al9 al9Var2 = jl9Var2.d;
                wz5Var2.G0 = true;
                mi2 mi2Var = jl9Var2.L;
                if (mi2Var != null) {
                    mi2Var.a(al9Var2.p(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(al9Var2.s);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(al9Var2.t);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(al9Var2.u);
                    break;
                }
                break;
            case 25:
                al9 al9Var3 = (al9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                String str9 = (String) this.d;
                HashMap hashMap2 = al9Var3.n;
                HashMap hashMap3 = al9Var3.p;
                HashMap hashMap4 = al9Var3.o;
                ArrayList arrayList6 = al9Var3.i;
                ArrayList arrayList7 = al9Var3.h;
                ArrayList arrayList8 = al9Var3.g;
                int i9 = al9Var3.a;
                ArrayList arrayList9 = al9Var3.e;
                al9Var3.B = -1;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    xi7.s1(i9).k4(resalestargifts.users, false);
                    xi7.s1(i9).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList9.clear();
                        al9Var3.v = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList10 = resalestargifts.gifts;
                    int size3 = arrayList10.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        TL_stars.StarGift starGift = arrayList10.get(i10);
                        i10++;
                        TL_stars.StarGift starGift2 = starGift;
                        String str10 = str9;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                            if (h3b.y1(i9, tL_starGiftUnique) || ((al9Var3.x || al9Var3.y) && b18.o(tL_starGiftUnique))) {
                                al9Var3.v++;
                            } else {
                                arrayList9.add(tL_starGiftUnique);
                            }
                        }
                        str9 = str10;
                    }
                    String str11 = str9;
                    al9Var3.f = Math.max(arrayList9.size(), resalestargifts.count - al9Var3.v);
                    al9Var3.A = arrayList9.size() >= al9Var3.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    al9Var3.r = resalestargifts.next_offset;
                    al9Var3.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList11 = resalestargifts.attributes;
                    if (arrayList11 != null && !arrayList11.isEmpty()) {
                        arrayList8.clear();
                        arrayList7.clear();
                        arrayList6.clear();
                        arrayList8.addAll(s5b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList7.addAll(s5b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList6.addAll(s5b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        al9Var3.j = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str11)) {
                        hashMap4.clear();
                        hashMap3.clear();
                        hashMap2.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList12 = resalestargifts.counters;
                        int size4 = arrayList12.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList12.get(i11);
                            i11++;
                            TL_stars.starGiftAttributeCounter stargiftattributecounter2 = stargiftattributecounter;
                            TL_stars.StarGiftAttributeId starGiftAttributeId = stargiftattributecounter2.attribute;
                            if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdBackdrop) {
                                hashMap4.put(Integer.valueOf(starGiftAttributeId.backdrop_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdPattern) {
                                hashMap3.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdModel) {
                                hashMap2.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            }
                        }
                    }
                    glc glcVar2 = al9Var3.d;
                    if (glcVar2 != null) {
                        glcVar2.a(Boolean.valueOf(z2));
                        break;
                    }
                }
                break;
            case 26:
                kj5 kj5Var = (kj5) this.c;
                float[] fArr = (float[]) this.b;
                nm9 nm9Var = (nm9) this.d;
                hf9 hf9Var = kj5Var.j1;
                float w = j07.w((hf9Var.computeVerticalScrollRange() - hf9Var.computeVerticalScrollExtent()) - hf9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != w) {
                    fArr[0] = w;
                    nm9Var.invalidate();
                    break;
                }
                break;
            case 27:
                jq9 jq9Var = (jq9) this.c;
                wz5 wz5Var3 = (wz5) this.b;
                rt9 rt9Var = (rt9) this.d;
                if (jq9Var.s4 == wz5Var3) {
                    jq9Var.s4 = null;
                    if (jq9Var.L3 && jq9Var.r4 == rt9Var && !rt9Var.I.isEmpty()) {
                        jq9Var.P2();
                        break;
                    }
                }
                break;
            case 28:
                jq9 jq9Var2 = (jq9) this.c;
                vl0 vl0Var = (vl0) this.b;
                vl0 vl0Var2 = (vl0) this.d;
                ArrayList arrayList13 = jq9Var2.y4;
                xp9 xp9Var = jq9Var2.w3;
                if (xp9Var != null && vl0Var != null && vl0Var2 != null) {
                    int indexOf = arrayList13.indexOf(vl0Var);
                    int indexOf2 = arrayList13.indexOf(vl0Var2);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        while (i5 < arrayList13.size()) {
                            vl0 vl0Var3 = (vl0) arrayList13.get(i5);
                            long j2 = vl0Var3.t;
                            if (j2 != 0) {
                                xp9Var.W(i5, hu9.l((TL_iv.RichText) jq9Var2.v3.get(Long.valueOf(j2))));
                            } else {
                                xp9Var.W(i5, fu9.y(vl0Var3.b));
                            }
                            i5++;
                        }
                        xp9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                        break;
                    }
                }
                break;
            default:
                ((jq9) this.c).k5((vl0) this.b, (String) this.d);
                break;
        }
    }

    public /* synthetic */ wd8(qe8 qe8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 2;
        this.c = qe8Var;
        this.b = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ wd8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
