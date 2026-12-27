// default package

import android.app.Activity;
import android.app.Dialog;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wm0(bn0 bn0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, l06 l06Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = bn0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = l06Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[Catch: all -> 0x02ad, SYNTHETIC, TRY_LEAVE, TryCatch #10 {all -> 0x02ad, blocks: (B:107:0x02ac, B:106:0x02a9, B:112:0x0291, B:102:0x02a4), top: B:64:0x0202, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0291 A[Catch: all -> 0x02ad, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02ad, blocks: (B:107:0x02ac, B:106:0x02a9, B:112:0x0291, B:102:0x02a4), top: B:64:0x0202, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e5 A[Catch: Exception -> 0x0334, TryCatch #8 {Exception -> 0x0334, blocks: (B:34:0x0110, B:52:0x01de, B:54:0x01e4, B:55:0x01e7, B:116:0x02e1, B:118:0x02e5, B:122:0x02f1, B:164:0x02dc, B:170:0x0172, B:172:0x0185, B:177:0x0193, B:178:0x01cd, B:180:0x01da, B:183:0x01b6, B:185:0x016c), top: B:33:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0325 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r2v13, types: [a05, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v15 */
    /* JADX WARN: Type inference failed for: r34v4, types: [java.io.File] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONObject jSONObject;
        byte[] bArr;
        boolean z;
        ?? file;
        String str;
        ?? r21;
        char c;
        ?? r34;
        char c2;
        char c3;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        Throwable th;
        FileChannel channel;
        long j;
        lb5 n;
        byte b = 8;
        String str2 = null;
        byte b2 = 3;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                bn0 bn0Var = (bn0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                l06 l06Var = (l06) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!bn0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, bn0Var.l, l06Var);
                            int i2 = l06Var.b;
                            synchronized (bn0Var.h) {
                                an0 an0Var = new an0(i);
                                an0Var.c = (int) randomAccessFile.length();
                                arrayList.add(an0Var);
                                randomAccessFile.write(l06Var.a, 0, i2);
                                an0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        mk4.g(th2, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        l06Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                df dfVar = (df) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.f;
                csc cscVar = (csc) this.h;
                String str3 = (String) this.n;
                String str4 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    dfVar.dismiss();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (tLObject != null) {
                    kq7.w1(i3).q4(authorizationform.users, false);
                    rh8 rh8Var = new rh8(5, cscVar.bot_id, cscVar.scope, cscVar.public_key, str3, str4, (String) null, authorizationform, (TL_account.Password) tLObject);
                    rh8Var.G1 = true;
                    if (an.S1()) {
                        externalActionActivity.d.b(-1, rh8Var);
                    } else {
                        externalActionActivity.c.b(-1, rh8Var);
                    }
                    if (!an.S1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (an.S1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i4 = this.b;
                String str5 = (String) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                wz4 wz4Var = (wz4) this.e;
                ?? r2 = (a05) this.f;
                Activity activity = (Activity) this.h;
                krd krdVar = (krd) this.n;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.r;
                TL_wallet.nftItem f = tge.f(i4, str5);
                if (f == null || zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                tge.d(i4, wz4Var);
                en4 en4Var = new en4(wz4Var, f, (byte) 19);
                uz4 uz4Var = new uz4(activity, i4, wz4Var, str5, krdVar, (byte) 0);
                vz4 vz4Var = new vz4(activity, tL_collectibleInfo, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(r2.getContext());
                linearLayout.setOrientation(0);
                int[] iArr = {R.drawable.filled_gift_transfer, R.drawable.filled_user_transfer, R.drawable.filled_gift_sell_on};
                String[] strArr = {qo6.M0(2131742341, null), qo6.M0(2131750432, null), qo6.M0(2131742445, null)};
                Runnable[] runnableArr = {en4Var, uz4Var, vz4Var};
                r2.I = new yf9[3];
                int i5 = 0;
                while (true) {
                    yf9[] yf9VarArr = r2.I;
                    if (i5 >= yf9VarArr.length) {
                        r2.addView(linearLayout, tzg.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
                        r2.J = 9.67f;
                        r2.b();
                        r2.getLayoutParams().height = an.M(268.0f);
                        r2.requestLayout();
                        return;
                    }
                    Runnable runnable = runnableArr[i5];
                    yf9VarArr[i5] = new yf9(r2.getContext());
                    r2.I[i5].a(iArr[i5], strArr[i5], false);
                    yf9 yf9Var = r2.I[i5];
                    yf9Var.b = 11.0f;
                    ((TextView) yf9Var.d).setTranslationY(an.M(-1.0f));
                    yf9 yf9Var2 = r2.I[i5];
                    int[] iArr2 = r2.P;
                    yf9Var2.setBackground(ord.X(gr2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                    r2.I[i5].setOnClickListener(new jr3(runnable, (byte) 4));
                    m6h.b(r2.I[i5], 0.075f, 1.5f);
                    LinearLayout.LayoutParams p = tzg.p(0, 56, 1.0f, e38.D1);
                    p.rightMargin = i5 != r2.I.length + (-1) ? an.M(7.33f) : 0;
                    linearLayout.addView(r2.I[i5], p);
                    i5++;
                }
                break;
            case 3:
                re5 re5Var = (re5) this.c;
                String str6 = (String) this.d;
                byte[] bArr2 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str7 = (String) this.h;
                int i6 = this.b;
                jh5 jh5Var = (jh5) this.n;
                c cVar = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(re5Var, kh5.e(), str6, bArr2, jSONObject2, str7, i6);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f2 = kh5.f(re5Var, str6, bArr2);
                        re5Var.close();
                        bArr = f2;
                    } catch (Exception e3) {
                        e = e3;
                        String h = wg5.h("widget sign data", e);
                        re5Var.close();
                        bArr = null;
                        str2 = h;
                        an.h3(new bo7((Object) jSONObject, (Object) str2, (Object) jh5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    an.h3(new bo7((Object) jSONObject, (Object) str2, (Object) jh5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th3) {
                    re5Var.close();
                    throw th3;
                }
            case 4:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str8 = (String) this.d;
                df dfVar2 = (df) this.e;
                boolean[] zArr3 = (boolean[]) this.f;
                String str9 = (String) this.h;
                qhe qheVar = (qhe) this.n;
                boolean[] zArr4 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr4;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.c0(r1, file2, null);
                            c3 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr4;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, an.q0(0, hk4.F(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, an.q0(1, hk4.F(file2)));
                            } else {
                                File file5 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                file5.mkdirs();
                                file = new File(file5, str8);
                                if (file.exists()) {
                                    int lastIndexOf = str8.lastIndexOf(46);
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < 10) {
                                            if (lastIndexOf != -1) {
                                                str = str8.substring(0, lastIndexOf) + "(" + (i7 + 1) + ")" + str8.substring(lastIndexOf);
                                            } else {
                                                str = str8 + "(" + (i7 + 1) + ")";
                                            }
                                            File file6 = new File(file5, str);
                                            if (file6.exists()) {
                                                i7++;
                                                file = file6;
                                            } else {
                                                file = file6;
                                            }
                                        }
                                    }
                                }
                            }
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            long currentTimeMillis = System.currentTimeMillis() - 500;
                            try {
                                try {
                                    fileInputStream = new FileInputStream(file2);
                                    try {
                                        try {
                                            channel = fileInputStream.getChannel();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            try {
                                                fileInputStream.close();
                                                throw th;
                                            } catch (Throwable th5) {
                                                th.addSuppressed(th5);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = file;
                                        r21 = 0;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    this = file;
                                    r21 = 0;
                                    mk4.g(e, true);
                                    c = r21;
                                    c2 = r21;
                                    r34 = this;
                                    if (zArr3[c2]) {
                                    }
                                    if (c3 != 0) {
                                    }
                                    fromFile = Uri.fromFile(r34);
                                    r1 = zArr;
                                    if (c3 != 0) {
                                        an.h3(new z07(qheVar, fromFile, (byte) 1));
                                    }
                                    if (dfVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                mk4.g(e, true);
                                c = r21;
                                c2 = r21;
                                r34 = this;
                                if (zArr3[c2]) {
                                }
                                if (c3 != 0) {
                                }
                                fromFile = Uri.fromFile(r34);
                                r1 = zArr;
                                if (c3 != 0) {
                                }
                                if (dfVar2 != null) {
                                }
                            }
                            try {
                                FileChannel channel2 = new FileOutputStream((File) file).getChannel();
                                try {
                                    try {
                                        long size = channel.size();
                                        try {
                                            if (an.K1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                if (dfVar2 != null) {
                                                    an.h3(new ge(dfVar2, (byte) 6));
                                                }
                                                if (channel2 != null) {
                                                    channel2.close();
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            mk4.g(th7, true);
                                        }
                                        long j2 = 0;
                                        while (j2 < size) {
                                            if (zArr3[z2 ? 1 : 0]) {
                                                r34 = file;
                                                c2 = z2 ? 1 : 0;
                                                if (channel2 != null) {
                                                    channel2.close();
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                c = 1;
                                                if (zArr3[c2]) {
                                                    c3 = c;
                                                } else {
                                                    r34.delete();
                                                    c3 = c2;
                                                }
                                                if (c3 != 0) {
                                                    zArr = zArr4;
                                                } else if (r1 == 2) {
                                                    zArr = zArr4;
                                                    ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(r34.getName(), r34.getName(), false, str9, r34.getAbsolutePath(), r34.length(), true);
                                                } else {
                                                    zArr = zArr4;
                                                    an.d(r34.getAbsoluteFile());
                                                }
                                                fromFile = Uri.fromFile(r34);
                                                r1 = zArr;
                                            } else {
                                                r21 = z2 ? 1 : 0;
                                                this = file;
                                                try {
                                                    channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                    long j3 = j2;
                                                    if (dfVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                        j = 4096;
                                                    } else {
                                                        long currentTimeMillis2 = System.currentTimeMillis();
                                                        j = 4096;
                                                        an.h3(new f53((Object) dfVar2, (int) ((j3 / size) * 100.0f), (byte) 21));
                                                        currentTimeMillis = currentTimeMillis2;
                                                    }
                                                    j2 = j3 + j;
                                                    file = this;
                                                    z2 = r21;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    Throwable th9 = th;
                                                    if (channel2 != null) {
                                                        throw th9;
                                                    }
                                                    try {
                                                        channel2.close();
                                                        throw th9;
                                                    } catch (Throwable th10) {
                                                        th9.addSuppressed(th10);
                                                        throw th9;
                                                    }
                                                }
                                            }
                                        }
                                        r34 = file;
                                        c2 = z2 ? 1 : 0;
                                        if (channel2 != null) {
                                        }
                                        channel.close();
                                        fileInputStream.close();
                                        c = 1;
                                        if (zArr3[c2]) {
                                        }
                                        if (c3 != 0) {
                                        }
                                        fromFile = Uri.fromFile(r34);
                                        r1 = zArr;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        Throwable th12 = th;
                                        if (channel == null) {
                                            throw th12;
                                        }
                                        try {
                                            channel.close();
                                            throw th12;
                                        } catch (Throwable th13) {
                                            th12.addSuppressed(th13);
                                            throw th12;
                                        }
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    this = file;
                                    r21 = z2;
                                    Throwable th92 = th;
                                    if (channel2 != null) {
                                    }
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                this = file;
                                r21 = 0;
                            }
                        }
                        if (c3 != 0 && qheVar != null) {
                            an.h3(new z07(qheVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        mk4.g(e, z);
                        if (dfVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = zArr4;
                    mk4.g(e, z);
                    if (dfVar2 != null) {
                    }
                }
                if (dfVar2 != null) {
                    an.h3(new y07(dfVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 5:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                t29 t29Var = (t29) this.f;
                lrf lrfVar = (lrf) this.h;
                int i8 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                tcd tcdVar = (tcd) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    dl.c0(i8, tL_error, eVar, tcdVar, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : an.v0();
                vk0 h2 = vk0.h();
                k5 accountInstance = eVar.getAccountInstance();
                sl2 sl2Var = new sl2(b, z2);
                sl2Var.c0(vk0.l);
                t29Var.a();
                String str10 = t29Var.g.a;
                if (TextUtils.isEmpty(str10)) {
                    po6.j("offerToken can not be empty");
                    return;
                } else {
                    sl2Var.c = str10;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(sl2Var.k()), lrfVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i9 = this.b;
                krd krdVar2 = (krd) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr2 = (String[]) this.h;
                boolean[] zArr5 = (boolean[]) this.n;
                byte[] bArr3 = (byte[]) this.r;
                Runnable runnable2 = runnableArr2[0];
                if (runnable2 != null) {
                    runnable2.run();
                }
                e eVar2 = new e((Object) runnableArr2, (Object) textViewArr, i9, (Object) krdVar2, (byte) 11);
                c F = c.F(i9);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    je5 je5Var = new je5(F, walletTransactionPeer.address, nftitem, strArr2[0], eVar2);
                    F.H0(je5Var);
                    n = new lb5(je5Var, b2);
                } else {
                    n = F.n(walletTransactionPeer.address, wallettransaction.amount, strArr2[0], zArr5[0] ? bArr3 : null, eVar2);
                }
                runnableArr2[0] = n;
                return;
        }
    }

    public /* synthetic */ wm0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = serializable;
        this.e = dialog;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.r = obj5;
    }

    public /* synthetic */ wm0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
        this.n = obj6;
        this.r = obj7;
    }

    public /* synthetic */ wm0(ExternalActionActivity externalActionActivity, df dfVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, csc cscVar, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = dfVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = cscVar;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ wm0(Runnable[] runnableArr, TextView[] textViewArr, int i, krd krdVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = krdVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
