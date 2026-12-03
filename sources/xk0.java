// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ xk0(int i, File file, String str, pd pdVar, boolean[] zArr, String str2, pic picVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = pdVar;
        this.f = zArr;
        this.h = str2;
        this.n = picVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e5 A[Catch: Exception -> 0x0333, TryCatch #4 {Exception -> 0x0333, blocks: (B:34:0x010a, B:53:0x01d7, B:55:0x01dd, B:56:0x01e0, B:140:0x02e1, B:142:0x02e5, B:146:0x02f1, B:173:0x02dc, B:179:0x016d, B:181:0x0180, B:186:0x018e, B:187:0x01c8, B:189:0x01d3, B:191:0x01b1, B:194:0x0167), top: B:33:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[Catch: all -> 0x02c5, SYNTHETIC, TRY_LEAVE, TryCatch #14 {all -> 0x02c5, blocks: (B:87:0x02c4, B:86:0x02c1, B:137:0x029c, B:82:0x02bc), top: B:60:0x01ec, inners: #11 }] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONObject jSONObject;
        c cVar;
        byte[] bArr;
        byte[] bArr2;
        String str;
        boolean z;
        File file;
        char c;
        char c2;
        boolean[] zArr;
        Uri fromFile;
        Throwable th;
        Throwable th2;
        long j;
        ul4 l;
        switch (this.a) {
            case 0:
                bl0 bl0Var = (bl0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                zr5 zr5Var = (zr5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!bl0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, bl0Var.l, zr5Var);
                            int i2 = zr5Var.b;
                            synchronized (bl0Var.h) {
                                al0 al0Var = new al0(i);
                                al0Var.c = (int) randomAccessFile.length();
                                arrayList.add(al0Var);
                                randomAccessFile.write(zr5Var.a, 0, i2);
                                al0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        ue4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        zr5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                pd pdVar = (pd) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.f;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.h;
                String str2 = (String) this.n;
                String str3 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    pdVar.dismiss();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (tLObject != null) {
                    yg7.s1(i3).i4(authorizationform.users, false);
                    a68 a68Var = new a68(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    a68Var.D1 = true;
                    if (ol.P1()) {
                        externalActionActivity.d.b(-1, a68Var);
                    } else {
                        externalActionActivity.c.b(-1, a68Var);
                    }
                    if (!ol.P1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (ol.P1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                l65 l65Var = (l65) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                e95 e95Var = (e95) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(l65Var, f95.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f = f95.f(l65Var, str4, bArr3);
                        l65Var.close();
                        bArr = f;
                        cVar = cVar2;
                        bArr2 = bArr3;
                        str = null;
                    } catch (Exception e3) {
                        e = e3;
                        String h = r85.h("widget sign data", e);
                        l65Var.close();
                        cVar = cVar2;
                        bArr = null;
                        bArr2 = bArr3;
                        str = h;
                        ol.d3(new ue7((Object) jSONObject, (Object) str, (Object) e95Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    ol.d3(new ue7((Object) jSONObject, (Object) str, (Object) e95Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th4) {
                    l65Var.close();
                    throw th4;
                }
            case 3:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str6 = (String) this.d;
                pd pdVar2 = (pd) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                pic picVar = (pic) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr3;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.g0(r1, file2, null);
                            r5 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr3;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, ol.q0(0, pe4.E(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, ol.q0(1, pe4.E(file2)));
                            } else {
                                File file5 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                file5.mkdirs();
                                File file6 = new File(file5, str6);
                                if (file6.exists()) {
                                    int lastIndexOf = str6.lastIndexOf(46);
                                    for (int i5 = 0; i5 < 10; i5++) {
                                        file6 = new File(file5, lastIndexOf != -1 ? str6.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + str6.substring(lastIndexOf) : str6 + "(" + (i5 + 1) + ")");
                                        if (file6.exists()) {
                                        }
                                    }
                                }
                                file = file6;
                            }
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            long currentTimeMillis = System.currentTimeMillis() - 500;
                            try {
                                try {
                                    FileInputStream fileInputStream = new FileInputStream(file2);
                                    try {
                                        try {
                                            FileChannel channel = fileInputStream.getChannel();
                                            try {
                                                FileChannel channel2 = new FileOutputStream(file).getChannel();
                                                try {
                                                    try {
                                                        long size = channel.size();
                                                        try {
                                                            if (ol.H1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                                if (pdVar2 != null) {
                                                                    ol.d3(new bd(pdVar2, (byte) 5));
                                                                }
                                                                if (channel2 != null) {
                                                                    try {
                                                                        channel2.close();
                                                                    } catch (Throwable th5) {
                                                                        th2 = th5;
                                                                        c = 0;
                                                                        if (channel != null) {
                                                                            throw th2;
                                                                        }
                                                                        try {
                                                                            channel.close();
                                                                            throw th2;
                                                                        } catch (Throwable th6) {
                                                                            th2.addSuppressed(th6);
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                }
                                                                try {
                                                                    channel.close();
                                                                    fileInputStream.close();
                                                                    return;
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    c = 0;
                                                                    try {
                                                                        fileInputStream.close();
                                                                        throw th;
                                                                    } catch (Throwable th8) {
                                                                        th.addSuppressed(th8);
                                                                        throw th;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            ue4.g(th9, true);
                                                        }
                                                        long j2 = 0;
                                                        while (j2 < size && !zArr2[r5]) {
                                                            c = r5;
                                                            long j3 = currentTimeMillis;
                                                            try {
                                                                channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                                long j4 = j2;
                                                                if (pdVar2 == null || j3 > System.currentTimeMillis() - 500) {
                                                                    j = 4096;
                                                                    currentTimeMillis = j3;
                                                                } else {
                                                                    long currentTimeMillis2 = System.currentTimeMillis();
                                                                    j = 4096;
                                                                    ol.d3(new en3((Object) pdVar2, (int) ((j4 / size) * 100.0f), (byte) 22));
                                                                    currentTimeMillis = currentTimeMillis2;
                                                                }
                                                                j2 = j4 + j;
                                                                r5 = c;
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                Throwable th11 = th;
                                                                if (channel2 == null) {
                                                                    throw th11;
                                                                }
                                                                try {
                                                                    channel2.close();
                                                                    throw th11;
                                                                } catch (Throwable th12) {
                                                                    th11.addSuppressed(th12);
                                                                    throw th11;
                                                                }
                                                            }
                                                        }
                                                        c = r5;
                                                        if (channel2 != null) {
                                                            channel2.close();
                                                        }
                                                        channel.close();
                                                        fileInputStream.close();
                                                        c2 = 1;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        c = 0;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th2 = th;
                                                    if (channel != null) {
                                                    }
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                c = 0;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        c = 0;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    c = 0;
                                    ue4.g(e, true);
                                    c2 = c;
                                    if (zArr2[c]) {
                                    }
                                    if (r5 == 0) {
                                    }
                                    fromFile = Uri.fromFile(file);
                                    r1 = zArr;
                                    if (r5 != 0) {
                                        ol.d3(new ir6(picVar, fromFile, (byte) 1));
                                    }
                                    if (pdVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                ue4.g(e, true);
                                c2 = c;
                                if (zArr2[c]) {
                                }
                                if (r5 == 0) {
                                }
                                fromFile = Uri.fromFile(file);
                                r1 = zArr;
                                if (r5 != 0) {
                                }
                                if (pdVar2 != null) {
                                }
                            }
                            if (zArr2[c]) {
                                file.delete();
                                r5 = c;
                            } else {
                                r5 = c2;
                            }
                            if (r5 == 0) {
                                zArr = zArr3;
                            } else if (r1 == 2) {
                                zArr = zArr3;
                                ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file.getName(), file.getName(), false, str7, file.getAbsolutePath(), file.length(), true);
                            } else {
                                zArr = zArr3;
                                ol.d(file.getAbsoluteFile());
                            }
                            fromFile = Uri.fromFile(file);
                            r1 = zArr;
                        }
                        if (r5 != 0 && picVar != null) {
                            ol.d3(new ir6(picVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        ue4.g(e, z);
                        if (pdVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = zArr3;
                    ue4.g(e, z);
                    if (pdVar2 != null) {
                    }
                }
                if (pdVar2 != null) {
                    ol.d3(new gr6(pdVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                zq8 zq8Var = (zq8) this.f;
                cj0 cj0Var = (cj0) this.h;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    qj.c0(i6, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : ol.v0();
                aj0 h2 = aj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                m17 m17Var = new m17((byte) 7, false);
                m17Var.V(aj0.l);
                zq8Var.a();
                String str8 = zq8Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    nf6.i("offerToken can not be empty");
                    return;
                } else {
                    m17Var.c = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(m17Var.t()), cj0Var, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                rtb rtbVar = (rtb) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i7, (Object) rtbVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    d65 d65Var = new d65(D, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    D.D0(d65Var);
                    l = new ul4(d65Var, (byte) 25);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ xk0(bl0 bl0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, zr5 zr5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = bl0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = zr5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    public /* synthetic */ xk0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ xk0(ExternalActionActivity externalActionActivity, pd pdVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = pdVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ xk0(Runnable[] runnableArr, TextView[] textViewArr, int i, rtb rtbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = rtbVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
