// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yob(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh7 vh7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        TLRPC.Message message;
        int i;
        int i2;
        gx1 gx1Var = null;
        r6 = false;
        boolean z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                zob zobVar = (zob) this.b;
                TLObject tLObject = (TLObject) this.c;
                Runnable runnable = (Runnable) this.d;
                cpb cpbVar = zobVar.q;
                ArrayList arrayList = zobVar.G;
                ArrayList arrayList2 = zobVar.i;
                ArrayList arrayList3 = zobVar.H;
                zobVar.F = 0;
                zobVar.C = false;
                zobVar.D = true;
                zobVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject).objects;
                    int size = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList5.get(i3);
                        i3++;
                        arrayList4.add((q1c) obj);
                    }
                } else if (tLObject instanceof mic) {
                    mic micVar = (mic) tLObject;
                    arrayList.clear();
                    arrayList.addAll(micVar.lang_codes);
                    arrayList4.addAll(micVar.media);
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    q1c q1cVar = (q1c) obj2;
                    vh7 vh7Var2 = new vh7(zobVar.c, new xob(zobVar, zobVar.d, q1cVar));
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList6.size()) {
                            vh7Var = null;
                        } else if (kq7.t0(((vh7) arrayList6.get(i5)).l.media, q1cVar.media)) {
                            vh7Var = (vh7) arrayList6.get(i5);
                        } else {
                            i5++;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = vh7Var2.l;
                    TLRPC.Message message2 = vh7Var2.k;
                    if (vh7Var == null) {
                        i1 = zobVar.I;
                        zobVar.I = i1 + 1;
                    } else {
                        i1 = vh7Var.i1();
                    }
                    message2.id = i1;
                    storyItem2.id = i1;
                    vh7Var2.j = zobVar;
                    vh7Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(vh7Var2.i1()));
                    arrayList2.add(vh7Var2);
                }
                an.r(cpbVar);
                an.h3(cpbVar);
                if (runnable != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            case 1:
                zob zobVar2 = (zob) this.b;
                xob xobVar = (xob) this.c;
                vo7 vo7Var = (vo7) this.d;
                ArrayList arrayList7 = zobVar2.i;
                for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                    vh7 vh7Var3 = (vh7) arrayList7.get(i6);
                    if (vh7Var3 != null && (storyItem = vh7Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = xobVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                vo7Var.a((xob) storyItem);
                                break;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            vo7Var.a((xob) storyItem);
                            break;
                        }
                    }
                }
                vo7Var.a(null);
                break;
            case 2:
                jrb jrbVar = (jrb) this.b;
                ys3 ys3Var = (ys3) this.c;
                long[] jArr = (long[]) this.d;
                if (jrbVar.E != null && jrbVar.J != null) {
                    if (DictationAsr.O(ys3Var)) {
                        DictationAsr.h0(jArr);
                        jrbVar.E.n(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.N(ys3Var)) {
                        jrbVar.v();
                        break;
                    }
                }
                break;
            case 3:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                nbb nbbVar = (nbb) this.d;
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    String str = strArr[i7];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i7], 0L);
                    }
                }
                an.h3(nbbVar);
                break;
            case 4:
                String str2 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                nbb nbbVar2 = (nbb) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                an.h3(nbbVar2);
                break;
            case 5:
                ktb ktbVar = (ktb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                kq7 kq7Var = (kq7) this.d;
                ptb ptbVar = ktbVar.d0;
                ktbVar.w.setLoading(false);
                if (tLObject2 != null) {
                    int i8 = ptb.W1;
                    ArrayList E0 = ptbVar.E0();
                    for (int i9 = 0; i9 < E0.size(); i9++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i9);
                        if (user != null && (contains = ktbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i10 = user.flags2;
                            user.flags2 = contains ? i10 | 4 : i10 & (-5);
                            kq7Var.p4(user, false, false);
                        }
                    }
                }
                ptbVar.B0();
                if (ptbVar.S1) {
                    ptbVar.C0(new ntb(1, ptbVar.a, (ArrayList) null), new tm8(ptbVar, b), false);
                    break;
                } else {
                    ptbVar.B0();
                    ptbVar.k1.E(0);
                    break;
                }
                break;
            case 6:
                lvb lvbVar = (lvb) this.b;
                ((urb) this.c).O0 = (File) this.d;
                hub hubVar = lvbVar.h1;
                if (hubVar != null) {
                    hubVar.b.j3.O(false);
                    break;
                }
                break;
            case 7:
                lvb lvbVar2 = (lvb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), lvbVar2.F0.getMatrix(), true);
                        bitmap.recycle();
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                        if (createScaledBitmap != null) {
                            if (createScaledBitmap != createBitmap) {
                                createBitmap.recycle();
                            }
                            Utilities.blurBitmap(createScaledBitmap, 7);
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "cthumb.jpg"));
                            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            createScaledBitmap.recycle();
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                }
                an.h3(runnable2);
                break;
            case 8:
                vvb vvbVar = (vvb) this.b;
                fpb fpbVar = (fpb) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ewb ewbVar = vvbVar.d;
                ewbVar.r0.D(ewbVar.h, fpbVar.d, arrayList8);
                break;
            case 9:
                ((MediaBrowserService.Result) ((cs6) this.c).b).sendResult(((qnd) this.b).d((String) this.d));
                break;
            case 10:
                ((pnd) this.b).q((String) this.c, (Bundle) this.d);
                break;
            case 11:
                nrd nrdVar = (nrd) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                nrd nrdVar2 = (nrd) this.d;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    nrdVar.k0 = hk4.t(null, tL_wallPaper.document);
                    e38.f(nrdVar.I).a(nrdVar, e38.a2);
                    e38.f(nrdVar.I).a(nrdVar, e38.b2);
                    hk4.I(nrdVar2.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                } else {
                    nrdVar.r();
                    break;
                }
            case 12:
                ((tud) this.b).k0((TLRPC.TL_error) this.c, (hvc) this.d);
                break;
            case 13:
                tud tudVar = (tud) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                tudVar.y = 0;
                String str4 = tudVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error == null || (!"THEME_SLUG_INVALID".equals(tL_error.text) && !"THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        tudVar.n0(ord.q6, qo6.a0("SetUrlAvailable", null, 2131745064, str3));
                        break;
                    } else {
                        tudVar.n0(ord.j7, qo6.M0(2131745062, null));
                        break;
                    }
                }
                break;
            case 14:
                f fVar = (f) this.b;
                nrd nrdVar3 = (nrd) this.c;
                nrdVar3.f = !nrdVar3.b((File) this.d, nrdVar3.c);
                an.h3(new rud(fVar, nrdVar3, b));
                break;
            case 15:
                bxd bxdVar = (bxd) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList9 = bxdVar.d;
                if (tLObject4 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList9.clear();
                    arrayList9.addAll(((TLRPC.TL_help_timezonesList) tLObject4).timezones);
                    SerializedData serializedData = new SerializedData(tLObject4.getObjectSize());
                    tLObject4.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    e38.f(bxdVar.a).k(e38.x3, new Object[0]);
                }
                bxdVar.c = true;
                bxdVar.b = false;
                break;
            case 16:
                nxd nxdVar = (nxd) this.b;
                rx1 rx1Var = (rx1) this.c;
                q9c q9cVar = (q9c) this.d;
                vh7 vh7Var4 = nxdVar.K;
                int i11 = q9cVar.id;
                if (vh7Var4 != null && (message = vh7Var4.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    vh7.E0(message);
                    gx1Var = new gx1();
                    gx1Var.a = vh7Var4;
                    gx1Var.b = -1;
                    gx1Var.c = -1;
                    gx1Var.g = true;
                    gx1Var.d = i11;
                    gx1Var.f();
                }
                rx1Var.tc(vh7Var4, gx1Var);
                nxdVar.b(false);
                break;
            case 17:
                d1e d1eVar = (d1e) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                jmc jmcVar = (jmc) this.d;
                ArrayList arrayList11 = d1eVar.h;
                arrayList11.clear();
                ArrayList arrayList12 = d1eVar.f;
                arrayList12.clear();
                arrayList11.addAll(arrayList10);
                arrayList12.addAll(jmcVar.chats);
                d1eVar.d.f();
                byte b2 = 2;
                if (d1eVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    d1eVar.H = ofFloat;
                    ofFloat.addUpdateListener(new yrb(d1eVar, (byte) 11));
                    d1eVar.H.setDuration(100L);
                    d1eVar.H.start();
                } else {
                    d1eVar.I = 1.0f;
                }
                an.r(d1eVar.M);
                if (d1eVar.J.getVisibility() == 0) {
                    d1eVar.J.animate().alpha(0.0f).setListener(new z0e(d1eVar, b2)).start();
                    break;
                }
                break;
            case 18:
                u3e u3eVar = (u3e) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                Runnable runnable3 = (Runnable) this.d;
                u3eVar.s.e(arrayList13, u3eVar.a);
                runnable3.run();
                break;
            case 19:
                q3e q3eVar = (q3e) this.b;
                String str5 = (String) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList14 = q3eVar.j0;
                if (str5.equals(q3eVar.h0)) {
                    int i12 = q3eVar.q0;
                    q3eVar.v0 = false;
                    q3eVar.r0 = false;
                    if (tLObject5 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject5;
                        for (int i13 = 0; i13 < messages_messages.messages.size(); i13++) {
                            TLRPC.Message message3 = messages_messages.messages.get(i13);
                            i = ((e) q3eVar.z0).currentAccount;
                            vh7 vh7Var5 = new vh7(i, message3, false, false);
                            vh7Var5.Y5(str5, true);
                            arrayList14.add(vh7Var5);
                        }
                        q3eVar.N();
                        if (arrayList14.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        q3eVar.s0 = z;
                    } else {
                        q3eVar.s0 = false;
                    }
                    if (q3eVar.q0 == 0) {
                        q3eVar.t0.e(q3eVar.r0, true);
                    }
                    q3eVar.u0.b(i12);
                    break;
                }
                break;
            case 20:
                g7e g7eVar = (g7e) this.b;
                r06 r06Var = (r06) this.c;
                qe4 qe4Var = (qe4) this.d;
                kb5 kb5Var = g7eVar.e;
                tq9 g = r06Var.g();
                ta7 ta7Var = g7eVar.d;
                String str6 = (String) ta7Var.c;
                String str7 = (String) ta7Var.d;
                og3 og3Var = (og3) kb5Var.a;
                re4 re4Var = og3Var.o;
                atg.a(re4Var, g, str6, str7);
                qs8 qs8Var = og3Var.h;
                re4Var.q = qe4Var;
                qs8Var.a1(re4Var.a(), qe4Var);
                break;
            case 21:
                l9e l9eVar = (l9e) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                j9e j9eVar = (j9e) this.d;
                storyItem3.detectedLng = "und";
                l9eVar.getMessagesController().S1().k.h(storyItem3.dialogId, storyItem3);
                l9eVar.O.remove(j9eVar);
                break;
            case 22:
                mae maeVar = (mae) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                SparseArray sparseArray = maeVar.f;
                ArrayList arrayList15 = maeVar.e;
                ArrayList arrayList16 = maeVar.n;
                SparseArray sparseArray2 = maeVar.d;
                maeVar.r = false;
                if (tL_error2 != null || !(tLObject6 instanceof zlc)) {
                    maeVar.s = true;
                    break;
                } else {
                    ArrayList<TLRPC.StickerSetCovered> arrayList17 = ((zlc) tLObject6).sets;
                    if (arrayList17.size() < 40) {
                        maeVar.s = true;
                    }
                    if (!arrayList17.isEmpty()) {
                        if (arrayList16.isEmpty()) {
                            int i14 = maeVar.x;
                            maeVar.x = i14 + 1;
                            sparseArray2.put(i14, -1);
                        }
                        arrayList16.addAll(arrayList17);
                        int size3 = arrayList15.size();
                        for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList17.get(i15);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList15.add(stickerSetCovered);
                                sparseArray.put(maeVar.x, stickerSetCovered);
                                int i16 = maeVar.x;
                                maeVar.x = i16 + 1;
                                int i17 = size3 + 1;
                                sparseArray2.put(i16, Integer.valueOf(size3));
                                if (stickerSetCovered.covers.isEmpty()) {
                                    sparseArray2.put(maeVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / maeVar.w);
                                    for (int i18 = 0; i18 < stickerSetCovered.covers.size(); i18++) {
                                        sparseArray2.put(maeVar.x + i18, stickerSetCovered.covers.get(i18));
                                    }
                                }
                                int i19 = 0;
                                while (true) {
                                    int i20 = maeVar.w * i2;
                                    int i21 = maeVar.x;
                                    if (i19 < i20) {
                                        sparseArray.put(i21 + i19, stickerSetCovered);
                                        i19++;
                                    } else {
                                        maeVar.x = i20 + i21;
                                        size3 = i17;
                                    }
                                }
                            }
                        }
                        maeVar.f();
                        break;
                    }
                }
                break;
            case 23:
                bhe bheVar = (bhe) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                oda odaVar = bheVar.f;
                if (bheVar.n) {
                    bheVar.h = null;
                    bheVar.d = arrayList18;
                    bheVar.e = arrayList19;
                    odaVar.f(arrayList18, null);
                    if (bheVar.n && !odaVar.e()) {
                        bheVar.w.f.e(false, true);
                    }
                    bheVar.f();
                    break;
                }
                break;
            case 24:
                xk6 xk6Var = (xk6) this.b;
                wta wtaVar = (wta) this.c;
                try {
                    try {
                        wtaVar.n(((nz) this.d).apply(kvg.a(xk6Var)));
                        break;
                    } catch (Throwable th) {
                        wtaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    wtaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    wtaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    wtaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    wtaVar.m(e);
                    return;
                }
            case 25:
                wta wtaVar2 = (wta) this.b;
                dt6 dt6Var = (dt6) this.c;
                usa usaVar = (usa) this.d;
                try {
                    if (!(wtaVar2.a instanceof h2)) {
                        dt6Var.run();
                        wtaVar2.l(usaVar);
                        break;
                    }
                } catch (Throwable th2) {
                    wtaVar2.m(th2);
                    return;
                }
                break;
            case 26:
                int[] iArr3 = (int[]) this.b;
                qhe[] qheVarArr = (qhe[]) this.c;
                Runnable runnable4 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i22 = iArr3[0] + 1;
                iArr3[0] = i22;
                if (i22 == qheVarArr.length) {
                    runnable4.run();
                    break;
                }
                break;
            case 27:
                ((VideoAds) this.b).lambda$show$3((q51) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                break;
            case 28:
                ((VideoAds) this.b).lambda$show$5((q51) this.c, (boolean[]) this.d);
                break;
            default:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                break;
        }
    }

    public /* synthetic */ yob(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
