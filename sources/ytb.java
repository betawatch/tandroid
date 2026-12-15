// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.os.Bundle;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ytb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ytb(VoIPService voIPService, TLRPC.TL_error tL_error, String str) {
        this.a = (byte) 26;
        this.b = voIPService;
        this.d = tL_error;
        this.c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        r5 = 1;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        int i;
        int i2;
        fn fnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fn fnVar2;
        EGLContext eglCreateContext;
        int i3 = 2;
        char c = 2;
        vv1 vv1Var = null;
        vv1Var = null;
        vv1Var = null;
        final byte b = 1;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                ((ztb) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 1:
                uxb uxbVar = (uxb) this.b;
                TLObject tLObject = (TLObject) this.c;
                uxb uxbVar2 = (uxb) this.d;
                if (!(tLObject instanceof TLRPC.TL_wallPaper)) {
                    uxbVar.r();
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                uxbVar.h0 = uf4.s(null, tL_wallPaper.document);
                ov7.f(uxbVar.F).a(uxbVar, ov7.a2);
                ov7.f(uxbVar.F).a(uxbVar, ov7.b2);
                uf4.H(uxbVar2.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                return;
            case 2:
                ((y0c) this.b).d0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 3:
                y0c y0cVar = (y0c) this.b;
                String str = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                y0cVar.y = 0;
                String str2 = y0cVar.E;
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                if (tL_error == null || !("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                    y0cVar.g0(vxb.q6, fi6.a0("SetUrlAvailable", null, 2131745142, str));
                    return;
                } else {
                    y0cVar.g0(vxb.j7, fi6.M0(2131745140, null));
                    return;
                }
            case 4:
                f fVar = (f) this.b;
                uxb uxbVar3 = (uxb) this.c;
                uxbVar3.f = !uxbVar3.b((File) this.d, uxbVar3.c);
                bm.f3(new zrb((Object) fVar, (Object) uxbVar3, (byte) 7));
                return;
            case 5:
                x2c x2cVar = (x2c) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = x2cVar.d;
                if (tLObject2 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject2).timezones);
                    SerializedData serializedData = new SerializedData(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ov7.f(x2cVar.a).k(ov7.u3, new Object[0]);
                }
                x2cVar.c = true;
                x2cVar.b = false;
                return;
            case 6:
                l3c l3cVar = (l3c) this.b;
                gw1 gw1Var = (gw1) this.c;
                TLRPC.TodoItem todoItem = (TLRPC.TodoItem) this.d;
                xa7 xa7Var = l3cVar.H;
                int i4 = todoItem.id;
                if (xa7Var != null && (message = xa7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    xa7.B0(message);
                    vv1Var = new vv1();
                    vv1Var.a = xa7Var;
                    vv1Var.b = -1;
                    vv1Var.c = -1;
                    vv1Var.g = true;
                    vv1Var.d = i4;
                    vv1Var.f();
                }
                gw1Var.dc(xa7Var, vv1Var);
                l3cVar.b(false);
                return;
            case 7:
                c7c c7cVar = (c7c) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.d;
                ArrayList arrayList3 = c7cVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = c7cVar.f;
                arrayList4.clear();
                arrayList3.addAll(arrayList2);
                arrayList4.addAll(tL_messages_inactiveChats.chats);
                c7cVar.d.f();
                if (c7cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c7cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new mjb(c7cVar, (byte) 8));
                    c7cVar.E.setDuration(100L);
                    c7cVar.E.start();
                } else {
                    c7cVar.F = 1.0f;
                }
                bm.r(c7cVar.J);
                if (c7cVar.G.getVisibility() == 0) {
                    c7cVar.G.animate().alpha(0.0f).setListener(new y6c(c7cVar, c)).start();
                    return;
                }
                return;
            case 8:
                s9c s9cVar = (s9c) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable = (Runnable) this.d;
                s9cVar.s.d(arrayList5, s9cVar.a);
                runnable.run();
                return;
            case 9:
                o9c o9cVar = (o9c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ArrayList arrayList6 = o9cVar.g0;
                if (str3.equals(o9cVar.e0)) {
                    int i5 = o9cVar.n0;
                    o9cVar.s0 = false;
                    o9cVar.o0 = false;
                    if (tLObject3 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message2 = messages_messages.messages.get(i6);
                            i = ((e) o9cVar.w0).currentAccount;
                            xa7 xa7Var2 = new xa7(i, message2, false, false);
                            xa7Var2.O5(str3, true);
                            arrayList6.add(xa7Var2);
                        }
                        o9cVar.N();
                        if (arrayList6.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        o9cVar.p0 = z;
                    } else {
                        o9cVar.p0 = false;
                    }
                    if (o9cVar.n0 == 0) {
                        o9cVar.q0.e(o9cVar.o0, true);
                    }
                    o9cVar.r0.b(i5);
                    return;
                }
                return;
            case 10:
                afc afcVar = (afc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                yec yecVar = (yec) this.d;
                storyItem.detectedLng = "und";
                afcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                afcVar.K.remove(yecVar);
                return;
            case 11:
                cgc cgcVar = (cgc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                SparseArray sparseArray = cgcVar.f;
                ArrayList arrayList7 = cgcVar.e;
                ArrayList arrayList8 = cgcVar.n;
                SparseArray sparseArray2 = cgcVar.d;
                cgcVar.r = false;
                if (tL_error2 != null || !(tLObject4 instanceof TLRPC.TL_messages_featuredStickers)) {
                    cgcVar.s = true;
                    return;
                }
                ArrayList<TLRPC.StickerSetCovered> arrayList9 = ((TLRPC.TL_messages_featuredStickers) tLObject4).sets;
                if (arrayList9.size() < 40) {
                    cgcVar.s = true;
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                if (arrayList8.isEmpty()) {
                    int i7 = cgcVar.x;
                    cgcVar.x = i7 + 1;
                    sparseArray2.put(i7, -1);
                }
                arrayList8.addAll(arrayList9);
                int size = arrayList7.size();
                for (int i8 = 0; i8 < arrayList9.size(); i8++) {
                    TLRPC.StickerSetCovered stickerSetCovered = arrayList9.get(i8);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        arrayList7.add(stickerSetCovered);
                        sparseArray.put(cgcVar.x, stickerSetCovered);
                        int i9 = cgcVar.x;
                        cgcVar.x = i9 + 1;
                        int i10 = size + 1;
                        sparseArray2.put(i9, Integer.valueOf(size));
                        if (stickerSetCovered.covers.isEmpty()) {
                            sparseArray2.put(cgcVar.x, stickerSetCovered.cover);
                            i2 = 1;
                        } else {
                            i2 = (int) Math.ceil(stickerSetCovered.covers.size() / cgcVar.w);
                            for (int i11 = 0; i11 < stickerSetCovered.covers.size(); i11++) {
                                sparseArray2.put(cgcVar.x + i11, stickerSetCovered.covers.get(i11));
                            }
                        }
                        int i12 = 0;
                        while (true) {
                            int i13 = cgcVar.w * i2;
                            int i14 = cgcVar.x;
                            if (i12 < i13) {
                                sparseArray.put(i14 + i12, stickerSetCovered);
                                i12++;
                            } else {
                                cgcVar.x = i13 + i14;
                                size = i10;
                            }
                        }
                    }
                }
                cgcVar.f();
                return;
            case 12:
                bmc bmcVar = (bmc) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                m4a m4aVar = bmcVar.f;
                if (bmcVar.n) {
                    bmcVar.h = null;
                    bmcVar.d = arrayList10;
                    bmcVar.e = arrayList11;
                    m4aVar.f(arrayList10, null);
                    if (bmcVar.n && !m4aVar.e()) {
                        bmcVar.w.f.e(false, true);
                    }
                    bmcVar.f();
                    return;
                }
                return;
            case 13:
                le6 le6Var = (le6) this.b;
                jka jkaVar = (jka) this.c;
                try {
                    try {
                        jkaVar.n(((ky) this.d).apply(dye.a(le6Var)));
                        return;
                    } catch (Throwable th) {
                        jkaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    jkaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    jkaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    jkaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    jkaVar.m(e);
                    return;
                }
            case 14:
                jka jkaVar2 = (jka) this.b;
                lo6 lo6Var = (lo6) this.c;
                jja jjaVar = (jja) this.d;
                try {
                    if (jkaVar2.a instanceof i2) {
                        return;
                    }
                    lo6Var.run();
                    jkaVar2.l(jjaVar);
                    return;
                } catch (Throwable th2) {
                    jkaVar2.m(th2);
                    return;
                }
            case 15:
                int[] iArr = (int[]) this.b;
                qmc[] qmcVarArr = (qmc[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i15 = iArr[0] + 1;
                iArr[0] = i15;
                if (i15 == qmcVarArr.length) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                ((VideoAds) this.b).lambda$show$3((e41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 17:
                ((VideoAds) this.b).lambda$show$5((e41) this.c, (boolean[]) this.d);
                return;
            case 18:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 19:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 20:
                jgc jgcVar = (jgc) this.b;
                fs4 fs4Var = (fs4) this.c;
                rc3 rc3Var = (rc3) this.d;
                xpc xpcVar = (xpc) jgcVar.c;
                String str4 = gmc.a;
                o94 o94Var = ((j94) xpcVar).a;
                o94Var.S = fs4Var;
                zc3 zc3Var = o94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1017, new vc3(U, (Object) fs4Var, (Object) rc3Var, (byte) 19));
                return;
            case 21:
                final nk8 nk8Var = (nk8) this.b;
                Uri uri = (Uri) this.c;
                xa7 xa7Var3 = (xa7) this.d;
                nk8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = uf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (uf4.H(intValue).U(uf4.s(null, tL_document))) {
                        File A = uf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, a37.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        uf4.H(intValue);
                        absolutePath = uf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    nk8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    nk8Var.b = fnVar;
                }
                nk8Var.c = fnVar.d[4];
                float f = nk8Var.h;
                if (f != 0.0f) {
                    nk8Var.e(xa7Var3, f, nk8Var.r);
                    nk8Var.h = 0.0f;
                }
                final byte b2 = false ? (byte) 1 : (byte) 0;
                bm.f3(new Runnable() { // from class: bqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        nk8 nk8Var2 = nk8Var;
                        switch (b3) {
                            case 0:
                                nk8Var2.a = true;
                                nk8Var2.e = null;
                                if (nk8Var2.b != null) {
                                    nk8Var2.s = true;
                                    PhotoViewer photoViewer = nk8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                nk8Var2.a = true;
                                nk8Var2.e = null;
                                if (nk8Var2.b != null) {
                                    nk8Var2.s = true;
                                    PhotoViewer photoViewer2 = nk8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 22:
                final nk8 nk8Var2 = (nk8) this.b;
                lpc lpcVar = (lpc) this.c;
                xa7 xa7Var4 = (xa7) this.d;
                nk8Var2.getClass();
                if (lpcVar.b()) {
                    fnVar2 = new fn(new File(lpcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    nk8Var2.b = fnVar2;
                } else {
                    int i16 = wkc.t0;
                    try {
                        i16 = Utilities.z(lpcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                    int i17 = i16;
                    try {
                        obj = uf4.H(i17).H.get(Utilities.z(lpcVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        zf4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = lpcVar.g;
                    if (uf4.H(i17).U(uf4.s(null, document))) {
                        File A2 = uf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, a37.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        uf4.H(i17);
                        absolutePath2 = uf4.L(document, null, false, true).getAbsolutePath();
                    }
                    fn fnVar3 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i17, true);
                    nk8Var2.b = fnVar3;
                    fnVar2 = fnVar3;
                }
                nk8Var2.c = fnVar2.d[4];
                float f2 = nk8Var2.h;
                if (f2 != 0.0f) {
                    nk8Var2.e(xa7Var4, f2, nk8Var2.r);
                    nk8Var2.h = 0.0f;
                }
                bm.f3(new Runnable() { // from class: bqc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        nk8 nk8Var22 = nk8Var2;
                        switch (b3) {
                            case 0:
                                nk8Var22.a = true;
                                nk8Var22.e = null;
                                if (nk8Var22.b != null) {
                                    nk8Var22.s = true;
                                    PhotoViewer photoViewer = nk8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                nk8Var22.a = true;
                                nk8Var22.e = null;
                                if (nk8Var22.b != null) {
                                    nk8Var22.s = true;
                                    PhotoViewer photoViewer2 = nk8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                return;
            case 23:
                htc htcVar = (htc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                koc kocVar = htcVar.f;
                int i18 = htcVar.b;
                htc.g = System.currentTimeMillis();
                if (tLObject5 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject5;
                    ij7.s1(i18).k4(tL_stories_storyViews.users, false);
                    if (!htcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        htcVar.d = 0;
                        htcVar.e = false;
                        return;
                    }
                    ov7.f(i18).k(ov7.A5, new Object[0]);
                }
                htcVar.d = 0;
                if (htcVar.e) {
                    bm.r(kocVar);
                    bm.g3(kocVar, 10000L);
                    return;
                }
                return;
            case 24:
                ((VoIPDebugToSend) this.b).lambda$done$1((File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 25:
                xwb xwbVar = (xwb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                xwbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ei6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context != null ? ((EglBase14.Context) context).getRawContext() : null;
                ntc ntcVar = new ntc();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                ntcVar.d = eGLSurface;
                ntcVar.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                int[] iArr3 = new int[2];
                if (!EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ntcVar.c = eglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                if (!EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                    throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                if (iArr4[0] <= 0) {
                    im4.j("Unable to find any matching EGL config");
                    return;
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    im4.j("eglChooseConfig returned null");
                    return;
                }
                ntcVar.b = eGLConfig;
                int i19 = 0;
                while (true) {
                    if (i19 >= iArr2.length - 1) {
                        break;
                    } else if (iArr2[i19] == 12352) {
                        int i20 = iArr2[i19 + 1];
                        if (i20 != 4) {
                            if (i20 == 64) {
                                i3 = 3;
                            }
                        }
                    } else {
                        i19++;
                    }
                }
                Logging.d("VoIPEglBase", "Using OpenGL ES version " + i3);
                EGLDisplay eGLDisplay = ntcVar.c;
                EGLConfig eGLConfig2 = ntcVar.b;
                if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                    im4.j("Invalid sharedContext");
                    return;
                }
                int[] iArr5 = {12440, i3, 12344};
                if (rawContext == null) {
                    rawContext = EGL14.EGL_NO_CONTEXT;
                }
                synchronized (EglBase.lock) {
                    eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr5, 0);
                }
                if (eglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                ntcVar.a = eglCreateContext;
                xwbVar.r = ntcVar;
                return;
            case 26:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.d, (String) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ze2) this.c, (NativeInstance) this.d);
                return;
            case 28:
                mzc mzcVar = (mzc) this.b;
                q06 q06Var = (q06) this.c;
                q06 q06Var2 = (q06) this.d;
                mzcVar.run();
                q06Var.N(q06Var2);
                return;
            default:
                lmc lmcVar = (lmc) this.b;
                ur7[] ur7VarArr = (ur7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (lmcVar == null) {
                    ur7 ur7Var = ur7VarArr[0];
                    if (ur7Var != null) {
                        ur7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(gw1.da(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ytb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
