// default package

import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yc9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:170|171|172|173|(1:175)|185|186|187|(3:235|236|(12:238|239|(2:230|231)|191|(1:193)|194|195|196|(1:(1:199))(7:201|202|203|204|205|206|207)|200|177|(1:183)(2:181|182)))|189|(0)|191|(0)|194|195|196|(0)(0)|200|177|(2:179|183)(1:184)) */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x040a, code lost:
    
        if (r0 == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x04d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x04d5, code lost:
    
        zf4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0484 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x043f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.view.View] */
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
        TLRPC.PhotoSize y;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        switch (this.a) {
            case 0:
                RLottieNative rLottieNative = (RLottieNative) this.b;
                RLottieNative rLottieNative2 = (RLottieNative) this.c;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                    return;
                }
                return;
            case 1:
                ce9 ce9Var = (ce9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = ce9Var.r;
                ce9Var.n.addAll(arrayList);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    be9 be9Var = (be9) obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList2.size()) {
                            TLObject tLObject = ((be9) arrayList2.get(i2)).a;
                            long j = tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : 0L;
                            TLObject tLObject2 = be9Var.a;
                            if (j != (tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L)) {
                                i2++;
                            } else if (be9Var.c > 0) {
                                ((be9) arrayList2.get(i2)).c = be9Var.c;
                            }
                        } else {
                            arrayList2.add(be9Var);
                        }
                    }
                }
                dw2 dw2Var = ce9Var.x;
                if (dw2Var != null) {
                    dw2Var.accept(arrayList);
                }
                ce9Var.a();
                return;
            case 2:
                wf9 wf9Var = (wf9) this.b;
                tf9 tf9Var = (tf9) this.c;
                wf9Var.getClass();
                ((mr5) wf9Var.w).d(tf9Var.a, true, 0.0f, 0.0f);
                tf9Var.X.c(false);
                wf9Var.Q = null;
                wf9Var.R = false;
                wf9Var.S = null;
                return;
            case 3:
                ml9 ml9Var = (ml9) this.b;
                Runnable runnable = (Runnable) this.c;
                kl9 kl9Var = ml9Var.d;
                if (kl9Var == null || !kl9Var.f) {
                    return;
                }
                kl9Var.a();
                runnable.run();
                return;
            case 4:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                lm9 lm9Var = (lm9) viewArr[0];
                lm9Var.b = null;
                lm9Var.c = tL_reportResultChooseOption;
                lm9Var.d = null;
                lm9Var.f.g3.O(false);
                return;
            case 5:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                lm9 lm9Var2 = (lm9) viewArr2[0];
                lm9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                lm9Var2.c = null;
                lm9Var2.d = null;
                lm9Var2.f.g3.O(false);
                return;
            case 6:
                ((lm9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 7:
                Runnable runnable2 = (Runnable) this.b;
                j41 j41Var = (j41) this.c;
                runnable2.run();
                j41Var.c(wi6.M0(2131754481, null)).j();
                return;
            case 8:
                e eVar = (e) this.b;
                ay9 ay9Var = (ay9) this.c;
                j41.b0(eVar).c(wi6.M0(2131754481, null)).j();
                bm.g3(ay9Var);
                return;
            case 9:
                qm9 qm9Var = (qm9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    iic.a().d.a(qm9Var.h.a.b(fx8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 10:
                ((i15) this.c).E0(((ho9) this.b).d0());
                return;
            case 11:
                i15 i15Var = (i15) this.b;
                Runnable runnable3 = (Runnable) this.c;
                if (i15Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 12:
                ho9 ho9Var = (ho9) this.b;
                if (ho9Var.J == ((yc9) this.c)) {
                    ho9Var.J = null;
                }
                ho9Var.b0();
                return;
            case 13:
                ho9 ho9Var2 = (ho9) this.b;
                ho9Var2.d.w((vn9) this.c);
                ho9Var2.E0();
                return;
            case 14:
                ((xw7) this.b).n((en9) this.c, xw7.L3);
                return;
            case 15:
                ((i35) this.c).a(f85.c(((jn9) this.b).a) ? new s4d() : new hub());
                return;
            case 16:
                ((ir) this.b).k((Typeface) this.c);
                return;
            case 17:
                ((w43) this.b).onResult((yz4) this.c);
                return;
            case 18:
                pp9 pp9Var = (pp9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                pp9Var.X1 = false;
                pp9Var.Y1 = 0;
                l61 l61Var = pp9Var.W1;
                l61Var.setLoading(false);
                if (!(tLObject3 instanceof TLRPC.TL_composedRichMessageWithAI)) {
                    bm.E3(4.0f, l61Var, null);
                    return;
                }
                TL_iv.RichMessage richMessage = ((TLRPC.TL_composedRichMessageWithAI) tLObject3).result;
                if (richMessage == null) {
                    bm.E3(4.0f, l61Var, null);
                    return;
                }
                pp9Var.Z1 = richMessage;
                pp9Var.T1.set(richMessage);
                l61Var.i(wi6.M0(2131754046, null), true, true);
                pp9Var.U0();
                jmc jmcVar = pp9Var.Q1;
                if (jmcVar != null) {
                    jmcVar.O(true);
                    return;
                }
                return;
            case 19:
                ht9 ht9Var = (ht9) this.b;
                Uri uri = (Uri) this.c;
                try {
                    str = bm.V0(uri);
                } catch (Exception e) {
                    zf4.g(e, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean u = xr1.u(str);
                    str3 = str;
                    break;
                }
                try {
                    query = ht9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                    zf4.g(e, true);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    String replace = str2.replace('/', '_').replace('\\', '_');
                    openInputStream = ht9Var.getContext().getContentResolver().openInputStream(uri);
                    if (openInputStream == null) {
                    }
                    str3 = r5;
                    if (TextUtils.isEmpty(str3)) {
                    }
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
                                    zf4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace2 = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = ht9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream == null) {
                                    }
                                    str3 = r5;
                                    if (TextUtils.isEmpty(str3)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + hqa.p();
                            }
                            String replace22 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = ht9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream == null) {
                                try {
                                    File file = new File(uf4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace22);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        bm.D(openInputStream, fileOutputStream);
                                        fileOutputStream.close();
                                        String absolutePath = file.getAbsolutePath();
                                        openInputStream.close();
                                        r5 = absolutePath;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            str3 = r5;
                            if (TextUtils.isEmpty(str3) && xr1.u(str3)) {
                                bm.g3(new yc9(ht9Var, str3, (byte) 20));
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        try {
                            query.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                str2 = null;
                if (query != null) {
                }
                if (TextUtils.isEmpty(str2)) {
                }
                String replace222 = str2.replace('/', '_').replace('\\', '_');
                openInputStream = ht9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream == null) {
                }
                str3 = r5;
                if (TextUtils.isEmpty(str3)) {
                    return;
                } else {
                    return;
                }
            case 20:
                ((ht9) this.b).f2((String) this.c);
                return;
            case 21:
                ht9 ht9Var2 = (ht9) this.b;
                tr9 tr9Var = (tr9) this.c;
                long j2 = tr9Var.a;
                int i3 = tr9Var.d;
                int i4 = tr9Var.c;
                ArrayList arrayList3 = ht9Var2.t3;
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList3.size()) {
                        i5 = -1;
                    } else if (((vl0) arrayList3.get(i5)).a != j2) {
                        i5++;
                    }
                }
                if (i5 >= 0) {
                    KeyEvent.Callback m = ht9Var2.f3.m(i5);
                    if (m instanceof dx9) {
                        dx9 dx9Var = (dx9) m;
                        dx9Var.A();
                        wq9 editText = dx9Var.getEditText();
                        int length = editText.length();
                        editText.setSelection(Math.max(0, Math.min(i4, length)), Math.max(0, Math.min(i3, length)));
                        return;
                    }
                    if (!(m instanceof qw9)) {
                        if (m instanceof cq9) {
                            wq9 captionEditText = ((cq9) m).getCaptionEditText();
                            captionEditText.P();
                            int length2 = captionEditText.length();
                            captionEditText.setSelection(Math.max(0, Math.min(i4, length2)), Math.max(0, Math.min(i3, length2)));
                            return;
                        }
                        return;
                    }
                    qw9 qw9Var = (qw9) m;
                    wq9 n = qw9Var.n(tr9Var.b);
                    if (n == null) {
                        n = qw9Var.n(0);
                    }
                    if (n != null) {
                        n.P();
                        int length3 = n.length();
                        n.setSelection(Math.max(0, Math.min(i4, length3)), Math.max(0, Math.min(i3, length3)));
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ys9 ys9Var = (ys9) this.b;
                vl0 vl0Var = (vl0) this.c;
                r5 = vl0Var != null ? ys9Var.e.K1(vl0Var) : null;
                if (r5 instanceof dx9) {
                    dx9 dx9Var2 = (dx9) r5;
                    dx9Var2.A();
                    dx9Var2.getEditText().setSelection(dx9Var2.getEditText().length());
                    return;
                }
                return;
            case 23:
                ku9 ku9Var = (ku9) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                boolean z = ku9Var.e;
                boolean z2 = ku9Var.d;
                ju9 ju9Var = ku9Var.s;
                if (ku9Var.x) {
                    return;
                }
                ku9Var.E = 0;
                if (ku9Var.c || z2 || z) {
                    if ((tLObject4 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject4).document) != null) {
                        if (!z) {
                            if (z2) {
                                ku9Var.y = true;
                                ku9Var.e();
                                ju9Var.f(document);
                                return;
                            } else {
                                ku9Var.y = true;
                                ku9Var.e();
                                ju9Var.d(document);
                                return;
                            }
                        }
                        int i6 = ku9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            ku9Var.y = true;
                            ku9Var.e();
                            ju9Var.a();
                            return;
                        }
                        ku9Var.y = true;
                        ku9Var.e();
                        if (!TextUtils.isEmpty(ku9Var.G) && fc7.g3(document) && (y = uf4.y(document.thumbs, xw7.q5, false, null, false)) != null) {
                            uf4.I(i6).h0(ku9Var.G, y);
                            File file2 = new File(ku9Var.G);
                            uf4.I(i6);
                            bm.F(file2, uf4.M(y, null, true, true));
                        }
                        ju9Var.e(document);
                        return;
                    }
                } else if ((tLObject4 instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject4).photo) != null) {
                    ku9Var.y = true;
                    ku9Var.e();
                    ju9Var.c(photo);
                    return;
                }
                ku9Var.y = true;
                ku9Var.e();
                ju9Var.a();
                return;
            case 24:
                ku9 ku9Var2 = (ku9) this.b;
                String str4 = (String) this.c;
                if (ku9Var2.x || ku9Var2.y) {
                    return;
                }
                ku9Var2.a(str4);
                return;
            case 25:
                tw9 m2 = ((qw9) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m2 != null) {
                    wq9 wq9Var = m2.a;
                    wq9Var.P();
                    wq9Var.setSelection(wq9Var.length());
                    return;
                }
                return;
            case 26:
                rx9 rx9Var = (rx9) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                if (tLObject5 != null) {
                    if (tLObject5 instanceof TL_account.TL_savedRingtonesNotModified) {
                        rx9Var.f(true);
                    } else if (tLObject5 instanceof TL_account.TL_savedRingtones) {
                        TL_account.TL_savedRingtones tL_savedRingtones = (TL_account.TL_savedRingtones) tLObject5;
                        ArrayList<TLRPC.Document> arrayList4 = tL_savedRingtones.ringtones;
                        ArrayList arrayList5 = rx9Var.e;
                        if (!rx9Var.f) {
                            rx9Var.f(false);
                            rx9Var.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size2 = arrayList5.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayList5.get(i7);
                            i7++;
                            qx9 qx9Var = (qx9) obj2;
                            if (qx9Var.b != null && (document2 = qx9Var.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), qx9Var.b);
                            }
                        }
                        arrayList5.clear();
                        SharedPreferences d = rx9Var.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList4.size());
                        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                            TLRPC.Document document4 = arrayList4.get(i8);
                            String str5 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i8, Utilities.f(serializedData.toByteArray()));
                            if (str5 != null) {
                                edit.putString("tone_local_path" + i8, str5);
                            }
                            qx9 qx9Var2 = new qx9();
                            qx9Var2.a = document4;
                            qx9Var2.b = str5;
                            int i9 = rx9Var.d;
                            rx9Var.d = i9 + 1;
                            qx9Var2.c = i9;
                            arrayList5.add(qx9Var2);
                        }
                        edit.apply();
                        xw7.f(rx9Var.c).k(xw7.m5, new Object[0]);
                        SharedPreferences.Editor edit2 = rx9Var.d().edit();
                        long j3 = tL_savedRingtones.hash;
                        rx9.g = j3;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j3);
                        long currentTimeMillis = System.currentTimeMillis();
                        rx9.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    rx9Var.b();
                    return;
                }
                return;
            case 27:
                rx9 rx9Var2 = (rx9) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    qx9 qx9Var3 = (qx9) arrayList6.get(i10);
                    if (qx9Var3 != null && ((TextUtils.isEmpty(qx9Var3.b) || !new File(qx9Var3.b).exists()) && (document3 = qx9Var3.a) != null)) {
                        uf4.I(rx9Var2.c);
                        File L = uf4.L(document3);
                        if (L == null || !L.exists()) {
                            bm.g3(new yc9(rx9Var2, document3, (byte) 28));
                        }
                    }
                }
                return;
            case 28:
                rx9 rx9Var3 = (rx9) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                uf4.I(rx9Var3.c).a0(document5, document5, 0, 0);
                return;
            default:
                sx9 sx9Var = (sx9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i11 = sx9Var.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    xw7.e().k(xw7.X4, 4, wi6.a0("TooLongError", null, 2131743517, new Object[0]), wi6.a0("ErrorRingtoneDurationTooLong", null, 2131751060, Integer.valueOf(pk7.u1(i11).n4.h1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    xw7.e().k(xw7.X4, 4, wi6.a0("TooLargeError", null, 2131743518, new Object[0]), wi6.a0("ErrorRingtoneSizeTooBig", null, 2131751058, Integer.valueOf(pk7.u1(i11).n4.g1.f() / 1024)));
                    return;
                } else {
                    xw7.e().k(xw7.X4, 4, wi6.a0("InvalidFormatError", null, 2131748853, new Object[0]), wi6.M0(2131751059, null));
                    return;
                }
        }
    }
}
