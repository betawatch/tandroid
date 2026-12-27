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
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class znb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ znb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        TLRPC.Message message;
        int i;
        int i2;
        fx1 fx1Var = null;
        byte b = 1;
        r6 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                aob aobVar = (aob) this.b;
                ynb ynbVar = (ynb) this.c;
                ho7 ho7Var = (ho7) this.d;
                ArrayList arrayList = aobVar.i;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hh7 hh7Var = (hh7) arrayList.get(i3);
                    if (hh7Var != null && (storyItem = hh7Var.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = ynbVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                ho7Var.a((ynb) storyItem);
                                break;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            ho7Var.a((ynb) storyItem);
                            break;
                        }
                    }
                }
                ho7Var.a(null);
                break;
            case 1:
                kqb kqbVar = (kqb) this.b;
                xs3 xs3Var = (xs3) this.c;
                long[] jArr = (long[]) this.d;
                if (kqbVar.E != null && kqbVar.J != null) {
                    if (DictationAsr.O(xs3Var)) {
                        DictationAsr.h0(jArr);
                        kqbVar.E.n(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.N(xs3Var)) {
                        kqbVar.v();
                        break;
                    }
                }
                break;
            case 2:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                nab nabVar = (nab) this.d;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    String str = strArr[i4];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i4], 0L);
                    }
                }
                an.h3(nabVar);
                break;
            case 3:
                String str2 = (String) this.b;
                int[][] iArr2 = (int[][]) this.c;
                nab nabVar2 = (nab) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                an.h3(nabVar2);
                break;
            case 4:
                lsb lsbVar = (lsb) this.b;
                TLObject tLObject = (TLObject) this.c;
                wp7 wp7Var = (wp7) this.d;
                qsb qsbVar = lsbVar.d0;
                lsbVar.w.setLoading(false);
                if (tLObject != null) {
                    int i5 = qsb.W1;
                    ArrayList E0 = qsbVar.E0();
                    for (int i6 = 0; i6 < E0.size(); i6++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i6);
                        if (user != null && (contains = lsbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i7 = user.flags2;
                            user.flags2 = contains ? i7 | 4 : i7 & (-5);
                            wp7Var.p4(user, false, false);
                        }
                    }
                }
                qsbVar.B0();
                if (qsbVar.S1) {
                    qsbVar.C0(new osb(1, qsbVar.a, (ArrayList) null), new tl8(qsbVar, b), false);
                    break;
                } else {
                    qsbVar.B0();
                    qsbVar.k1.E(0);
                    break;
                }
                break;
            case 5:
                nub nubVar = (nub) this.b;
                ((vqb) this.c).O0 = (File) this.d;
                itb itbVar = nubVar.h1;
                if (itbVar != null) {
                    itbVar.b.j3.O(false);
                    break;
                }
                break;
            case 6:
                nub nubVar2 = (nub) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), nubVar2.F0.getMatrix(), true);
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
                an.h3(runnable);
                break;
            case 7:
                xub xubVar = (xub) this.b;
                gob gobVar = (gob) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                gvb gvbVar = xubVar.d;
                gvbVar.r0.D(gvbVar.h, gobVar.d, arrayList2);
                break;
            case 8:
                ((MediaBrowserService.Result) ((as6) this.c).b).sendResult(((hmd) this.b).d((String) this.d));
                break;
            case 9:
                ((gmd) this.b).q((String) this.c, (Bundle) this.d);
                break;
            case 10:
                eqd eqdVar = (eqd) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                eqd eqdVar2 = (eqd) this.d;
                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                    eqdVar.k0 = gk4.t(null, tL_wallPaper.document);
                    q28.f(eqdVar.I).a(eqdVar, q28.a2);
                    q28.f(eqdVar.I).a(eqdVar, q28.b2);
                    gk4.I(eqdVar2.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                } else {
                    eqdVar.r();
                    break;
                }
            case 11:
                ((jtd) this.b).k0((TLRPC.TL_error) this.c, (ztc) this.d);
                break;
            case 12:
                jtd jtdVar = (jtd) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                jtdVar.y = 0;
                String str4 = jtdVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error == null || (!"THEME_SLUG_INVALID".equals(tL_error.text) && !"THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        jtdVar.n0(fqd.q6, oo6.a0("SetUrlAvailable", null, 2131745064, str3));
                        break;
                    } else {
                        jtdVar.n0(fqd.j7, oo6.M0(2131745062, null));
                        break;
                    }
                }
                break;
            case 13:
                f fVar = (f) this.b;
                eqd eqdVar3 = (eqd) this.c;
                eqdVar3.f = !eqdVar3.b((File) this.d, eqdVar3.c);
                an.h3(new yob(fVar, eqdVar3, (byte) 28));
                break;
            case 14:
                ovd ovdVar = (ovd) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList3 = ovdVar.d;
                if (tLObject3 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.TL_help_timezonesList) tLObject3).timezones);
                    SerializedData serializedData = new SerializedData(tLObject3.getObjectSize());
                    tLObject3.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    q28.f(ovdVar.a).k(q28.x3, new Object[0]);
                }
                ovdVar.c = true;
                ovdVar.b = false;
                break;
            case 15:
                bwd bwdVar = (bwd) this.b;
                qx1 qx1Var = (qx1) this.c;
                i8c i8cVar = (i8c) this.d;
                hh7 hh7Var2 = bwdVar.K;
                int i8 = i8cVar.id;
                if (hh7Var2 != null && (message = hh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    hh7.E0(message);
                    fx1Var = new fx1();
                    fx1Var.a = hh7Var2;
                    fx1Var.b = -1;
                    fx1Var.c = -1;
                    fx1Var.g = true;
                    fx1Var.d = i8;
                    fx1Var.f();
                }
                qx1Var.tc(hh7Var2, fx1Var);
                bwdVar.b(false);
                break;
            case 16:
                rzd rzdVar = (rzd) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                blc blcVar = (blc) this.d;
                ArrayList arrayList5 = rzdVar.h;
                arrayList5.clear();
                ArrayList arrayList6 = rzdVar.f;
                arrayList6.clear();
                arrayList5.addAll(arrayList4);
                arrayList6.addAll(blcVar.chats);
                rzdVar.d.f();
                byte b2 = 2;
                if (rzdVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    rzdVar.H = ofFloat;
                    ofFloat.addUpdateListener(new zqb(rzdVar, (byte) 11));
                    rzdVar.H.setDuration(100L);
                    rzdVar.H.start();
                } else {
                    rzdVar.I = 1.0f;
                }
                an.r(rzdVar.M);
                if (rzdVar.J.getVisibility() == 0) {
                    rzdVar.J.animate().alpha(0.0f).setListener(new nzd(rzdVar, b2)).start();
                    break;
                }
                break;
            case 17:
                h2e h2eVar = (h2e) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                h2eVar.s.e(arrayList7, h2eVar.a);
                runnable2.run();
                break;
            case 18:
                d2e d2eVar = (d2e) this.b;
                String str5 = (String) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList arrayList8 = d2eVar.j0;
                if (str5.equals(d2eVar.h0)) {
                    int i9 = d2eVar.q0;
                    d2eVar.v0 = false;
                    d2eVar.r0 = false;
                    if (tLObject4 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                        for (int i10 = 0; i10 < messages_messages.messages.size(); i10++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i10);
                            i = ((e) d2eVar.z0).currentAccount;
                            hh7 hh7Var3 = new hh7(i, message2, false, false);
                            hh7Var3.Y5(str5, true);
                            arrayList8.add(hh7Var3);
                        }
                        d2eVar.N();
                        if (arrayList8.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        d2eVar.s0 = z;
                    } else {
                        d2eVar.s0 = false;
                    }
                    if (d2eVar.q0 == 0) {
                        d2eVar.t0.e(d2eVar.r0, true);
                    }
                    d2eVar.u0.b(i9);
                    break;
                }
                break;
            case 19:
                u5e u5eVar = (u5e) this.b;
                p06 p06Var = (p06) this.c;
                pe4 pe4Var = (pe4) this.d;
                jb5 jb5Var = u5eVar.e;
                up9 g = p06Var.g();
                fa7 fa7Var = u5eVar.d;
                String str6 = (String) fa7Var.c;
                String str7 = (String) fa7Var.d;
                ng3 ng3Var = (ng3) jb5Var.a;
                qe4 qe4Var = ng3Var.o;
                prg.a(qe4Var, g, str6, str7);
                qr8 qr8Var = ng3Var.h;
                qe4Var.q = pe4Var;
                qr8Var.Z0(qe4Var.a(), pe4Var);
                break;
            case 20:
                z7e z7eVar = (z7e) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                x7e x7eVar = (x7e) this.d;
                storyItem2.detectedLng = "und";
                z7eVar.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                z7eVar.O.remove(x7eVar);
                break;
            case 21:
                a9e a9eVar = (a9e) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                SparseArray sparseArray = a9eVar.f;
                ArrayList arrayList9 = a9eVar.e;
                ArrayList arrayList10 = a9eVar.n;
                SparseArray sparseArray2 = a9eVar.d;
                a9eVar.r = false;
                if (tL_error2 != null || !(tLObject5 instanceof rkc)) {
                    a9eVar.s = true;
                    break;
                } else {
                    ArrayList<TLRPC.StickerSetCovered> arrayList11 = ((rkc) tLObject5).sets;
                    if (arrayList11.size() < 40) {
                        a9eVar.s = true;
                    }
                    if (!arrayList11.isEmpty()) {
                        if (arrayList10.isEmpty()) {
                            int i11 = a9eVar.x;
                            a9eVar.x = i11 + 1;
                            sparseArray2.put(i11, -1);
                        }
                        arrayList10.addAll(arrayList11);
                        int size = arrayList9.size();
                        for (int i12 = 0; i12 < arrayList11.size(); i12++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList11.get(i12);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList9.add(stickerSetCovered);
                                sparseArray.put(a9eVar.x, stickerSetCovered);
                                int i13 = a9eVar.x;
                                a9eVar.x = i13 + 1;
                                int i14 = size + 1;
                                sparseArray2.put(i13, Integer.valueOf(size));
                                if (stickerSetCovered.covers.isEmpty()) {
                                    sparseArray2.put(a9eVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / a9eVar.w);
                                    for (int i15 = 0; i15 < stickerSetCovered.covers.size(); i15++) {
                                        sparseArray2.put(a9eVar.x + i15, stickerSetCovered.covers.get(i15));
                                    }
                                }
                                int i16 = 0;
                                while (true) {
                                    int i17 = a9eVar.w * i2;
                                    int i18 = a9eVar.x;
                                    if (i16 < i17) {
                                        sparseArray.put(i18 + i16, stickerSetCovered);
                                        i16++;
                                    } else {
                                        a9eVar.x = i17 + i18;
                                        size = i14;
                                    }
                                }
                            }
                        }
                        a9eVar.f();
                        break;
                    }
                }
                break;
            case 22:
                pfe pfeVar = (pfe) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                pca pcaVar = pfeVar.f;
                if (pfeVar.n) {
                    pfeVar.h = null;
                    pfeVar.d = arrayList12;
                    pfeVar.e = arrayList13;
                    pcaVar.f(arrayList12, null);
                    if (pfeVar.n && !pcaVar.e()) {
                        pfeVar.w.f.e(false, true);
                    }
                    pfeVar.f();
                    break;
                }
                break;
            case 23:
                vk6 vk6Var = (vk6) this.b;
                wsa wsaVar = (wsa) this.c;
                try {
                    try {
                        wsaVar.n(((nz) this.d).apply(wtg.a(vk6Var)));
                        break;
                    } catch (Throwable th) {
                        wsaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    wsaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    wsaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    wsaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    Throwable th2 = e3;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    wsaVar.m(th2);
                    return;
                }
            case 24:
                wsa wsaVar2 = (wsa) this.b;
                bt6 bt6Var = (bt6) this.c;
                vra vraVar = (vra) this.d;
                try {
                    if (!(wsaVar2.a instanceof h2)) {
                        bt6Var.run();
                        wsaVar2.l(vraVar);
                        break;
                    }
                } catch (Throwable th3) {
                    wsaVar2.m(th3);
                    return;
                }
                break;
            case 25:
                int[] iArr3 = (int[]) this.b;
                ege[] egeVarArr = (ege[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i19 = iArr3[0] + 1;
                iArr3[0] = i19;
                if (i19 == egeVarArr.length) {
                    runnable3.run();
                    break;
                }
                break;
            case 26:
                ((VideoAds) this.b).lambda$show$3((p51) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                break;
            case 27:
                ((VideoAds) this.b).lambda$show$5((p51) this.c, (boolean[]) this.d);
                break;
            case 28:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                break;
            default:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                break;
        }
    }
}
