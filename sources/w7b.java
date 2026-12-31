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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w7b(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z77 z77Var;
        int j1;
        e0d e0dVar;
        mfc mfcVar;
        TLRPC.Photo photo;
        boolean contains;
        fac facVar;
        int i;
        int i2;
        nu1 nu1Var = null;
        byte b = 1;
        r7 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                t8b t8bVar = (t8b) this.c;
                TLObject tLObject = (TLObject) this.b;
                jxb jxbVar = (jxb) this.d;
                int i3 = t8bVar.a;
                t8bVar.R = true;
                if (loa.d(flb.b, tLObject)) {
                    t8bVar.S = null;
                    ws7.f(i3).k(ws7.e3, new Object[0]);
                    break;
                } else if (tLObject instanceof ftd) {
                    t8bVar.S = new ez(1, ((ftd) tLObject).count_remains, -1L);
                    ws7.f(i3).k(ws7.e3, new Object[0]);
                    break;
                } else {
                    t8bVar.m(jxbVar);
                    break;
                }
            case 1:
                f8b f8bVar = (f8b) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                Runnable runnable = (Runnable) this.d;
                i8b i8bVar = f8bVar.q;
                ArrayList arrayList = f8bVar.G;
                ArrayList arrayList2 = f8bVar.i;
                ArrayList arrayList3 = f8bVar.H;
                f8bVar.F = 0;
                f8bVar.C = false;
                f8bVar.D = true;
                f8bVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject2 instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject2).objects;
                    int size = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList5.get(i4);
                        i4++;
                        arrayList4.add((wmb) obj);
                    }
                } else if (tLObject2 instanceof ehd) {
                    ehd ehdVar = (ehd) tLObject2;
                    arrayList.clear();
                    arrayList.addAll(ehdVar.lang_codes);
                    arrayList4.addAll(ehdVar.media);
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    wmb wmbVar = (wmb) obj2;
                    ArrayList arrayList7 = arrayList4;
                    z77 z77Var2 = new z77(f8bVar.c, new e8b(f8bVar, f8bVar.d, wmbVar));
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList6.size()) {
                            z77Var = null;
                        } else if (gg7.t0(((z77) arrayList6.get(i6)).l.media, wmbVar.media)) {
                            z77Var = (z77) arrayList6.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    e0d e0dVar2 = z77Var2.l;
                    fac facVar2 = z77Var2.k;
                    if (z77Var == null) {
                        j1 = f8bVar.I;
                        f8bVar.I = j1 + 1;
                    } else {
                        j1 = z77Var.j1();
                    }
                    facVar2.id = j1;
                    e0dVar2.id = j1;
                    z77Var2.j = f8bVar;
                    z77Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(z77Var2.j1()));
                    arrayList2.add(z77Var2);
                    arrayList4 = arrayList7;
                }
                pm.r(i8bVar);
                pm.h3(i8bVar);
                if (runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            case 2:
                f8b f8bVar2 = (f8b) this.c;
                e8b e8bVar = (e8b) this.b;
                se7 se7Var = (se7) this.d;
                ArrayList arrayList8 = f8bVar2.i;
                for (int i7 = 0; i7 < arrayList8.size(); i7++) {
                    z77 z77Var3 = (z77) arrayList8.get(i7);
                    if (z77Var3 != null && (e0dVar = z77Var3.l) != null && (mfcVar = e0dVar.media) != null) {
                        mfc mfcVar2 = e8bVar.media;
                        TLRPC.Document document = mfcVar2.document;
                        if (document != null) {
                            TLRPC.Document document2 = mfcVar.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                se7Var.a((e8b) e0dVar);
                                break;
                            }
                        }
                        TLRPC.Photo photo2 = mfcVar2.photo;
                        if (photo2 != null && (photo = mfcVar.photo) != null && photo.id == photo2.id) {
                            se7Var.a((e8b) e0dVar);
                            break;
                        }
                    }
                }
                se7Var.a(null);
                break;
            case 3:
                qab qabVar = (qab) this.c;
                io3 io3Var = (io3) this.b;
                long[] jArr = (long[]) this.d;
                if (qabVar.E != null && qabVar.J != null) {
                    if (DictationAsr.O(io3Var)) {
                        DictationAsr.h0(jArr);
                        qabVar.E.p(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.N(io3Var)) {
                        qabVar.B();
                        break;
                    }
                }
                break;
            case 4:
                String[] strArr = (String[]) this.c;
                int[][] iArr = (int[][]) this.b;
                cva cvaVar = (cva) this.d;
                for (int i8 = 0; i8 < strArr.length; i8++) {
                    String str = strArr[i8];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i8], 0L);
                    }
                }
                pm.h3(cvaVar);
                break;
            case 5:
                String str2 = (String) this.c;
                int[][] iArr2 = (int[][]) this.b;
                cva cvaVar2 = (cva) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                pm.h3(cvaVar2);
                break;
            case 6:
                ncb ncbVar = (ncb) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                gg7 gg7Var = (gg7) this.d;
                tcb tcbVar = ncbVar.d0;
                ncbVar.w.setLoading(false);
                if (tLObject3 != null) {
                    int i9 = tcb.W1;
                    ArrayList D0 = tcbVar.D0();
                    for (int i10 = 0; i10 < D0.size(); i10++) {
                        s8d s8dVar = (s8d) D0.get(i10);
                        if (s8dVar != null && (contains = ncbVar.c.contains(Long.valueOf(s8dVar.id))) != s8dVar.close_friend) {
                            s8dVar.close_friend = contains;
                            int i11 = s8dVar.flags2;
                            s8dVar.flags2 = contains ? i11 | 4 : i11 & (-5);
                            gg7Var.n4(s8dVar, false, false);
                        }
                    }
                }
                tcbVar.A0();
                if (tcbVar.S1) {
                    tcbVar.B0(new rcb(1, tcbVar.a, (ArrayList) null), new lb8(tcbVar, b), false);
                    break;
                } else {
                    tcbVar.A0();
                    tcbVar.k1.C(0);
                    break;
                }
            case 7:
                neb nebVar = (neb) this.c;
                ((bbb) this.b).O0 = (File) this.d;
                kdb kdbVar = nebVar.h1;
                if (kdbVar != null) {
                    kdbVar.b.j3.O(false);
                    break;
                }
                break;
            case 8:
                neb nebVar2 = (neb) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), nebVar2.F0.getMatrix(), true);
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
                pm.h3(runnable2);
                break;
            case 9:
                web webVar = (web) this.c;
                l8b l8bVar = (l8b) this.b;
                ArrayList arrayList9 = (ArrayList) this.d;
                efb efbVar = webVar.d;
                efbVar.r0.D(efbVar.h, l8bVar.d, arrayList9);
                break;
            case 10:
                ((MediaBrowserService.Result) ((q56) this.b).b).sendResult(((bre) this.c).d((String) this.d));
                break;
            case 11:
                ((en7) this.c).q((String) this.b, (Bundle) this.d);
                break;
            case 12:
                zue zueVar = (zue) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                zue zueVar2 = (zue) this.d;
                if (tLObject4 instanceof mbd) {
                    mbd mbdVar = (mbd) tLObject4;
                    zueVar.k0 = le4.t(null, mbdVar.document);
                    ws7.f(zueVar.I).a(zueVar, ws7.a2);
                    ws7.f(zueVar.I).a(zueVar, ws7.b2);
                    le4.I(zueVar2.I).a0(mbdVar.document, mbdVar, 1, 1);
                    break;
                } else {
                    zueVar.r();
                    break;
                }
            case 13:
                ((uxe) this.c).j0((jxb) this.d, (jzd) this.b);
                break;
            case 14:
                uxe uxeVar = (uxe) this.c;
                String str3 = (String) this.b;
                jxb jxbVar2 = (jxb) this.d;
                uxeVar.y = 0;
                String str4 = uxeVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (jxbVar2 == null || (!"THEME_SLUG_INVALID".equals(jxbVar2.text) && !"THEME_SLUG_OCCUPIED".equals(jxbVar2.text))) {
                        uxeVar.m0(ave.q6, rf6.a0("SetUrlAvailable", null, 2131745031, str3));
                        break;
                    } else {
                        uxeVar.m0(ave.j7, rf6.M0(2131745029, null));
                        break;
                    }
                }
                break;
            case 15:
                f fVar = (f) this.c;
                zue zueVar3 = (zue) this.b;
                zueVar3.f = !zueVar3.b((File) this.d, zueVar3.c);
                pm.h3(new mwe((Object) fVar, (Object) zueVar3, (byte) 3));
                break;
            case 16:
                zze zzeVar = (zze) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList10 = zzeVar.d;
                if (tLObject5 instanceof tkd) {
                    arrayList10.clear();
                    arrayList10.addAll(((tkd) tLObject5).timezones);
                    SerializedData serializedData = new SerializedData(tLObject5.getObjectSize());
                    tLObject5.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ws7.f(zzeVar.a).k(ws7.x3, new Object[0]);
                }
                zzeVar.c = true;
                zzeVar.b = false;
                break;
            case 17:
                l0f l0fVar = (l0f) this.c;
                wu1 wu1Var = (wu1) this.b;
                p1d p1dVar = (p1d) this.d;
                z77 z77Var4 = l0fVar.K;
                int i12 = p1dVar.id;
                if (z77Var4 != null && (facVar = z77Var4.k) != null && (facVar.media instanceof kgc)) {
                    z77.E0(facVar);
                    nu1Var = new nu1();
                    nu1Var.a = z77Var4;
                    nu1Var.b = -1;
                    nu1Var.c = -1;
                    nu1Var.g = true;
                    nu1Var.d = i12;
                    nu1Var.f();
                }
                wu1Var.vc(z77Var4, nu1Var);
                l0fVar.b(false);
                break;
            case 18:
                a4f a4fVar = (a4f) this.c;
                ArrayList arrayList11 = (ArrayList) this.b;
                knd kndVar = (knd) this.d;
                ArrayList arrayList12 = a4fVar.h;
                arrayList12.clear();
                ArrayList arrayList13 = a4fVar.f;
                arrayList13.clear();
                arrayList12.addAll(arrayList11);
                arrayList13.addAll(kndVar.chats);
                a4fVar.d.f();
                byte b2 = 2;
                if (a4fVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    a4fVar.H = ofFloat;
                    ofFloat.addUpdateListener(new fbb(a4fVar, (byte) 11));
                    a4fVar.H.setDuration(100L);
                    a4fVar.H.start();
                } else {
                    a4fVar.I = 1.0f;
                }
                pm.r(a4fVar.M);
                if (a4fVar.J.getVisibility() == 0) {
                    a4fVar.J.animate().alpha(0.0f).setListener(new x3f(a4fVar, b2)).start();
                    break;
                }
                break;
            case 19:
                l6f l6fVar = (l6f) this.c;
                ArrayList arrayList14 = (ArrayList) this.b;
                Runnable runnable3 = (Runnable) this.d;
                l6fVar.s.e(arrayList14, l6fVar.a);
                runnable3.run();
                break;
            case 20:
                i6f i6fVar = (i6f) this.c;
                String str5 = (String) this.d;
                TLObject tLObject6 = (TLObject) this.b;
                ArrayList arrayList15 = i6fVar.j0;
                if (str5.equals(i6fVar.h0)) {
                    int i13 = i6fVar.q0;
                    i6fVar.v0 = false;
                    i6fVar.r0 = false;
                    if (tLObject6 instanceof pnd) {
                        pnd pndVar = (pnd) tLObject6;
                        for (int i14 = 0; i14 < pndVar.messages.size(); i14++) {
                            fac facVar3 = pndVar.messages.get(i14);
                            i = ((e) i6fVar.z0).currentAccount;
                            z77 z77Var5 = new z77(i, facVar3, false, false);
                            z77Var5.a6(str5, true);
                            arrayList15.add(z77Var5);
                        }
                        i6fVar.M();
                        if (arrayList15.size() < pndVar.count && !pndVar.messages.isEmpty()) {
                            z = true;
                        }
                        i6fVar.s0 = z;
                    } else {
                        i6fVar.s0 = false;
                    }
                    if (i6fVar.q0 == 0) {
                        i6fVar.t0.e(i6fVar.r0, true);
                    }
                    i6fVar.u0.b(i13);
                    break;
                }
                break;
            case 21:
                v9f v9fVar = (v9f) this.c;
                tr5 tr5Var = (tr5) this.b;
                b94 b94Var = (b94) this.d;
                dig digVar = v9fVar.e;
                wd9 g = tr5Var.g();
                f17 f17Var = v9fVar.d;
                String str6 = (String) f17Var.c;
                String str7 = (String) f17Var.d;
                dc3 dc3Var = (dc3) digVar.a;
                c94 c94Var = dc3Var.o;
                kwh.a(c94Var, g, str6, str7);
                w6b w6bVar = dc3Var.h;
                c94Var.q = b94Var;
                w6bVar.f(c94Var.a(), b94Var);
                break;
            case 22:
                ecf ecfVar = (ecf) this.c;
                e0d e0dVar3 = (e0d) this.b;
                qci qciVar = (qci) this.d;
                e0dVar3.detectedLng = "und";
                ecfVar.getMessagesController().S1().k.h(e0dVar3.dialogId, e0dVar3);
                ecfVar.S.remove(qciVar);
                break;
            case 23:
                ddf ddfVar = (ddf) this.c;
                jxb jxbVar3 = (jxb) this.d;
                TLObject tLObject7 = (TLObject) this.b;
                SparseArray sparseArray = ddfVar.f;
                ArrayList arrayList16 = ddfVar.e;
                ArrayList arrayList17 = ddfVar.n;
                SparseArray sparseArray2 = ddfVar.d;
                ddfVar.r = false;
                if (jxbVar3 != null || !(tLObject7 instanceof zmd)) {
                    ddfVar.s = true;
                    break;
                } else {
                    ArrayList<szc> arrayList18 = ((zmd) tLObject7).sets;
                    if (arrayList18.size() < 40) {
                        ddfVar.s = true;
                    }
                    if (!arrayList18.isEmpty()) {
                        if (arrayList17.isEmpty()) {
                            int i15 = ddfVar.x;
                            ddfVar.x = i15 + 1;
                            sparseArray2.put(i15, -1);
                        }
                        arrayList17.addAll(arrayList18);
                        int size3 = arrayList16.size();
                        for (int i16 = 0; i16 < arrayList18.size(); i16++) {
                            szc szcVar = arrayList18.get(i16);
                            if (!szcVar.covers.isEmpty() || szcVar.cover != null) {
                                arrayList16.add(szcVar);
                                sparseArray.put(ddfVar.x, szcVar);
                                int i17 = ddfVar.x;
                                ddfVar.x = i17 + 1;
                                int i18 = size3 + 1;
                                sparseArray2.put(i17, Integer.valueOf(size3));
                                if (szcVar.covers.isEmpty()) {
                                    sparseArray2.put(ddfVar.x, szcVar.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(szcVar.covers.size() / ddfVar.w);
                                    for (int i19 = 0; i19 < szcVar.covers.size(); i19++) {
                                        sparseArray2.put(ddfVar.x + i19, szcVar.covers.get(i19));
                                    }
                                }
                                int i20 = 0;
                                while (true) {
                                    int i21 = ddfVar.w * i2;
                                    int i22 = ddfVar.x;
                                    if (i20 < i21) {
                                        sparseArray.put(i22 + i20, szcVar);
                                        i20++;
                                    } else {
                                        ddfVar.x = i21 + i22;
                                        size3 = i18;
                                    }
                                }
                            }
                        }
                        ddfVar.f();
                        break;
                    }
                }
                break;
            case 24:
                jjf jjfVar = (jjf) this.c;
                ArrayList arrayList19 = (ArrayList) this.b;
                ArrayList arrayList20 = (ArrayList) this.d;
                sz9 sz9Var = jjfVar.f;
                if (jjfVar.n) {
                    jjfVar.h = null;
                    jjfVar.d = arrayList19;
                    jjfVar.e = arrayList20;
                    sz9Var.f(arrayList19, null);
                    if (jjfVar.n && !sz9Var.e()) {
                        jjfVar.w.f.e(false, true);
                    }
                    jjfVar.f();
                    break;
                }
                break;
            case 25:
                ib6 ib6Var = (ib6) this.c;
                wea weaVar = (wea) this.b;
                try {
                    try {
                        weaVar.o(((uy) this.d).apply(hyh.a(ib6Var)));
                        break;
                    } catch (Throwable th) {
                        weaVar.n(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    weaVar.n(e);
                    return;
                } catch (CancellationException unused2) {
                    weaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    weaVar.n(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    weaVar.n(e);
                    return;
                }
            case 26:
                wea weaVar2 = (wea) this.c;
                mj6 mj6Var = (mj6) this.b;
                yda ydaVar = (yda) this.d;
                try {
                    if (!(weaVar2.a instanceof h2)) {
                        mj6Var.run();
                        weaVar2.m(ydaVar);
                        break;
                    }
                } catch (Throwable th2) {
                    weaVar2.n(th2);
                    return;
                }
                break;
            case 27:
                int[] iArr3 = (int[]) this.c;
                yjf[] yjfVarArr = (yjf[]) this.b;
                Runnable runnable4 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i23 = iArr3[0] + 1;
                iArr3[0] = i23;
                if (i23 == yjfVarArr.length) {
                    runnable4.run();
                    break;
                }
                break;
            case 28:
                ((VideoAds) this.c).lambda$show$3((c41) this.b, (cwc) this.d);
                break;
            default:
                ((VideoAds) this.c).lambda$show$5((c41) this.b, (boolean[]) this.d);
                break;
        }
    }

    public /* synthetic */ w7b(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
