// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yi9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:227|228|229|230|(1:232)|242|243|244|(3:291|292|(12:294|295|(2:286|287)|248|(1:250)|251|252|253|(1:(1:256))(7:258|259|260|261|262|263|264)|257|234|(1:240)(2:238|239)))|246|(0)|248|(0)|251|252|253|(0)(0)|257|234|(2:236|240)(1:241)) */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x062e, code lost:
    
        if (r2 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06fa, code lost:
    
        lf4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0665 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        String str3;
        InputStream openInputStream;
        Cursor query;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        byte b = 4;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                ((jj9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 1:
                Runnable runnable = (Runnable) this.b;
                m41 m41Var = (m41) this.c;
                runnable.run();
                m41Var.c(jh6.M0(2131754481, null)).j();
                return;
            case 2:
                e eVar = (e) this.b;
                nx9 nx9Var = (nx9) this.c;
                m41.b0(eVar).c(jh6.M0(2131754481, null)).j();
                am.f3(nx9Var);
                return;
            case 3:
                oj9 oj9Var = (oj9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    pdc.a().d.a(oj9Var.h.a.b(ju8.c), 1);
                } catch (Exception unused) {
                }
                return;
            case 4:
                ((g05) this.c).D0(((bl9) this.b).e0());
                return;
            case 5:
                g05 g05Var = (g05) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (g05Var.isShowing()) {
                    runnable2.run();
                    return;
                }
                return;
            case 6:
                bl9 bl9Var = (bl9) this.b;
                if (bl9Var.H == ((yi9) this.c)) {
                    bl9Var.H = null;
                }
                bl9Var.c0();
                return;
            case 7:
                bl9 bl9Var2 = (bl9) this.b;
                bl9Var2.d.v((rk9) this.c);
                bl9Var2.C0();
                return;
            case 8:
                ((ru7) this.b).n((ck9) this.c, ru7.I3);
                return;
            case 9:
                ((i25) this.c).a(c75.c(((hk9) this.b).a) ? new hzc() : new cqb());
                return;
            case 10:
                ((hr) this.b).k((Typeface) this.c);
                return;
            case 11:
                ((n43) this.b).onResult((bz4) this.c);
                return;
            case 12:
                jm9 jm9Var = (jm9) this.b;
                TLObject tLObject = (TLObject) this.c;
                jm9Var.X1 = false;
                jm9Var.Y1 = 0;
                l61 l61Var = jm9Var.W1;
                l61Var.setLoading(false);
                if (!(tLObject instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    am.D3(4.0f, l61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject).result;
                if (richMessage == null) {
                    am.D3(4.0f, l61Var, null);
                    return;
                }
                jm9Var.Z1 = richMessage;
                jm9Var.T1.set(richMessage);
                l61Var.i(jh6.M0(2131754046, null), true, true);
                jm9Var.T0();
                rhc rhcVar = jm9Var.Q1;
                if (rhcVar != null) {
                    rhcVar.O(true);
                    return;
                }
                return;
            case 13:
                cq9 cq9Var = (cq9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = am.U0(uri);
                } catch (Exception e) {
                    lf4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = kq1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = cq9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                }
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str2 = query.getString(0);
                            if (query != null) {
                                try {
                                    query.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    lf4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = cq9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream != null) {
                                    }
                                    str3 = r9;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + uma.p();
                            }
                            String replace2 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = cq9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    File file = new File(gf4.A(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        am.D(openInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        String absolutePath = file.getAbsolutePath();
                                        openInputStream.close();
                                        r9 = absolutePath;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            str3 = r9;
                            if (TextUtils.isEmpty(str3) || !kq1.u(str3)) {
                                return;
                            }
                            am.f3(new yi9(cq9Var, str3, (byte) 14));
                            return;
                        }
                    } finally {
                    }
                }
                str2 = null;
                if (query != null) {
                }
                if (TextUtils.isEmpty(str2)) {
                }
                String replace22 = str2.replace('/', '_').replace('\\', '_');
                openInputStream = cq9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                str3 = r9;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 14:
                ((cq9) this.b).e2((String) this.c);
                return;
            case 15:
                cq9 cq9Var2 = (cq9) this.b;
                lo9 lo9Var = (lo9) this.c;
                long j = lo9Var.a;
                int i = lo9Var.d;
                int i2 = lo9Var.c;
                ArrayList arrayList = cq9Var2.u3;
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                    } else if (((wl0) arrayList.get(i3)).a != j) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    KeyEvent.Callback m = cq9Var2.g3.m(i3);
                    if (m instanceof xt9) {
                        xt9 xt9Var = (xt9) m;
                        xt9Var.A();
                        pn9 editText = xt9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i2, length)), Math.max(0, Math.min(i, length)));
                        return;
                    }
                    if (!(m instanceof kt9)) {
                        if (m instanceof wm9) {
                            pn9 captionEditText = ((wm9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i2, length2)), Math.max(0, Math.min(i, length2)));
                            return;
                        }
                        return;
                    }
                    kt9 kt9Var = (kt9) m;
                    pn9 n = kt9Var.n(lo9Var.b);
                    if (n == null) {
                        n = kt9Var.n(0);
                    }
                    if (n != null) {
                        n.P();
                        int length3 = n.length();
                        n.setSelection(Math.max(0, Math.min(i2, length3)), Math.max(0, Math.min(i, length3)));
                        return;
                    }
                    return;
                }
                return;
            case 16:
                tp9 tp9Var = (tp9) this.b;
                wl0 wl0Var = (wl0) this.c;
                r9 = wl0Var != null ? tp9Var.e.J1(wl0Var) : null;
                if (r9 instanceof xt9) {
                    xt9 xt9Var2 = (xt9) r9;
                    xt9Var2.A();
                    xt9Var2.getEditText().setSelection(xt9Var2.getEditText().length());
                    return;
                }
                return;
            case 17:
                fr9 fr9Var = (fr9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                boolean z = fr9Var.e;
                boolean z2 = fr9Var.d;
                er9 er9Var = fr9Var.s;
                if (fr9Var.x) {
                    return;
                }
                fr9Var.E = 0;
                if (fr9Var.c || z2 || z) {
                    if ((tLObject2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject2).document) != null) {
                        if (!z) {
                            if (z2) {
                                fr9Var.y = true;
                                fr9Var.e();
                                er9Var.f(document);
                                return;
                            } else {
                                fr9Var.y = true;
                                fr9Var.e();
                                er9Var.d(document);
                                return;
                            }
                        }
                        int i4 = fr9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            fr9Var.y = true;
                            fr9Var.e();
                            er9Var.a();
                            return;
                        }
                        fr9Var.y = true;
                        fr9Var.e();
                        if (!TextUtils.isEmpty(fr9Var.G) && ca7.X2(document) && (x = gf4.x(document.thumbs, ru7.q5, false, null, false)) != null) {
                            gf4.H(i4).g0(fr9Var.G, x);
                            File file2 = new File(fr9Var.G);
                            gf4.H(i4);
                            am.F(file2, gf4.L(x, null, true, true));
                        }
                        er9Var.e(document);
                        return;
                    }
                } else if ((tLObject2 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo) != null) {
                    fr9Var.y = true;
                    fr9Var.e();
                    er9Var.c(photo);
                    return;
                }
                fr9Var.y = true;
                fr9Var.e();
                er9Var.a();
                return;
            case 18:
                fr9 fr9Var2 = (fr9) this.b;
                String str4 = (String) this.c;
                if (fr9Var2.x || fr9Var2.y) {
                    return;
                }
                fr9Var2.a(str4);
                return;
            case 19:
                nt9 m2 = ((kt9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    pn9 pn9Var = m2.a;
                    pn9Var.P();
                    pn9Var.setSelection(pn9Var.length());
                    return;
                }
                return;
            case 20:
                ku9 ku9Var = (ku9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                if (tLObject3 != null) {
                    if (tLObject3 instanceof TL_account.TL_savedRingtonesNotModified) {
                        ku9Var.f(true);
                    } else if (tLObject3 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject3;
                        ArrayList<TLRPC.Document> arrayList2 = tL_savedRingtones.ringtones;
                        ArrayList arrayList3 = ku9Var.e;
                        if (!ku9Var.f) {
                            ku9Var.f(false);
                            ku9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            ju9 ju9Var = (ju9) obj;
                            if (ju9Var.b != null && (document2 = ju9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), ju9Var.b);
                            }
                        }
                        arrayList3.clear();
                        SharedPreferences d = ku9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList2.size());
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.Document document4 = arrayList2.get(i6);
                            String str5 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i6, Utilities.f(serializedData.toByteArray()));
                            if (str5 != null) {
                                edit.putString("tone_local_path" + i6, str5);
                            }
                            ju9 ju9Var2 = new ju9();
                            ju9Var2.a = document4;
                            ju9Var2.b = str5;
                            int i7 = ku9Var.d;
                            ku9Var.d = i7 + 1;
                            ju9Var2.c = i7;
                            arrayList3.add(ju9Var2);
                        }
                        edit.apply();
                        ru7.f(ku9Var.c).k(ru7.j5, new Object[0]);
                        SharedPreferences.Editor edit2 = ku9Var.d().edit();
                        long j2 = tL_savedRingtones.hash;
                        ku9.g = j2;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j2);
                        long currentTimeMillis = System.currentTimeMillis();
                        ku9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    ku9Var.b();
                    return;
                }
                return;
            case 21:
                ku9 ku9Var2 = (ku9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    ju9 ju9Var3 = (ju9) arrayList4.get(i8);
                    if (ju9Var3 != null && ((TextUtils.isEmpty(ju9Var3.b) || !new File(ju9Var3.b).exists()) && (document3 = ju9Var3.a) != null)) {
                        gf4.H(ku9Var2.c);
                        File K = gf4.K(document3);
                        if (K == null || !K.exists()) {
                            am.f3(new yi9(ku9Var2, document3, (byte) 22));
                        }
                    }
                }
                return;
            case 22:
                ku9 ku9Var3 = (ku9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                gf4.H(ku9Var3.c).Z(document5, document5, 0, 0);
                return;
            case 23:
                mu9 mu9Var = (mu9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = mu9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    ru7.e().k(ru7.U4, 4, jh6.a0("TooLongError", null, 2131743614, new Object[0]), jh6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(li7.s1(i9).n4.c1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    ru7.e().k(ru7.U4, 4, jh6.a0("TooLargeError", null, 2131743615, new Object[0]), jh6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(li7.s1(i9).n4.b1.f() / 1024)));
                    return;
                } else {
                    ru7.e().k(ru7.U4, 4, jh6.a0("InvalidFormatError", null, 2131748911, new Object[0]), jh6.M0(2131751062, null));
                    return;
                }
            case 24:
                cv9 cv9Var = (cv9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                cv9Var.f();
                fv9 fv9Var = cv9Var.w;
                if (fv9Var != null) {
                    long p = fv9Var.p();
                    lv9 lv9Var = cv9Var.v;
                    if (lv9Var != null && p != Long.MAX_VALUE) {
                        lv9Var.q = Math.max(0L, p) * 1000;
                        Handler handler = lv9Var.u;
                        if (handler != null) {
                            handler.removeCallbacks(lv9Var.y0);
                        }
                    }
                }
                cv9Var.k();
                fv9 fv9Var2 = cv9Var.w;
                if (fv9Var2 != null) {
                    fv9Var2.u();
                    cv9Var.w = null;
                }
                if (cv9Var.y0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                cv9Var.j.b("release waits for camera open results: pending=" + cv9Var.y0);
                cv9Var.z0 = handlerThread;
                return;
            case 25:
                ((cv9) this.b).a0((pw9) this.c);
                return;
            case 26:
                lv9 lv9Var2 = (lv9) this.b;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.c;
                lv9Var2.getClass();
                try {
                    try {
                        lv9Var2.f();
                        lv9Var2.r0 = true;
                    } finally {
                        countDownLatch2.countDown();
                    }
                } catch (RuntimeException e4) {
                    lv9Var2.x0 = e4;
                    lv9Var2.i();
                }
                return;
            case 27:
                hd1 hd1Var = (hd1) this.b;
                ex9 ex9Var = (ex9) this.c;
                bw9 bw9Var = hd1Var.a;
                if (ex9Var.getWidth() <= 0) {
                    bw9Var.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new b59(hd1Var, (byte) 29)).start();
                    return;
                }
                float width = ex9Var.getWidth() / bw9Var.getWidth();
                ValueAnimator valueAnimator = hd1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hd1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                hd1Var.x.addUpdateListener(new tm(hd1Var, bw9Var.getScaleX(), width, ((ex9Var.getWidth() / 2.0f) + ex9Var.getX()) - ((bw9Var.getWidth() / 2.0f) + bw9Var.getX()), ((ex9Var.getHeight() / 2.0f) + ex9Var.getY()) - ((bw9Var.getHeight() / 2.0f) + bw9Var.getY()), (byte) 4));
                hd1Var.x.addListener(new hj8((Object) hd1Var, (Object) ex9Var, (byte) 13));
                hd1Var.x.setDuration(320L);
                hd1Var.x.setInterpolator(r63.h);
                hd1Var.w = ex9Var;
                hd1Var.x.start();
                return;
            case 28:
                uj9 uj9Var = (uj9) this.b;
                pw9 pw9Var = (pw9) this.c;
                ww9 ww9Var = (ww9) uj9Var.b;
                ww9Var.S++;
                ww9Var.z = true;
                ww9Var.m.b("camera switch started: target=" + pw9Var);
                r rVar = (r) ww9Var.d.b;
                FrameLayout frameLayout = rVar.y;
                rVar.v0++;
                ValueAnimator valueAnimator2 = rVar.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    rVar.e0.cancel();
                    rVar.e0 = null;
                }
                rVar.q0 = true;
                rVar.r0 = false;
                rVar.s0 = false;
                rVar.t0 = false;
                rVar.u0 = SystemClock.elapsedRealtime();
                ew5 ew5Var = rVar.F;
                rVar.t(false);
                Bitmap bitmap = rVar.w0;
                if (bitmap != null) {
                    ew5Var.setImageBitmap(bitmap);
                    rVar.p0 = true;
                    ew5Var.animate().cancel();
                    ew5Var.setAlpha(1.0f);
                }
                frameLayout.animate().cancel();
                frameLayout.setRotationY(0.0f);
                frameLayout.setCameraDistance(frameLayout.getMeasuredHeight() * 8.0f);
                int i10 = rVar.v0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rVar.e0 = ofFloat;
                ofFloat.setDuration(580L);
                rVar.e0.setInterpolator(r63.h);
                rVar.e0.addUpdateListener(new ly0(rVar, i10, b2));
                rVar.e0.addListener(new co(rVar, i10, b));
                rVar.e0.start();
                lf4.b("RoundVideo camera flip started: facing=" + pw9Var + ", minimumDurationMs=580");
                rVar.z();
                ww9Var.o();
                return;
            default:
                tx9 tx9Var = (tx9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (tx9Var.w || tx9Var.P != nativeInstance) {
                    return;
                }
                lf4.b("[LivePlayer] broadcast asks to rejoin");
                tx9Var.Z = true;
                tx9Var.P.resetGroupInstance(true, false);
                return;
        }
    }
}
