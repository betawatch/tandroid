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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ zl0(int i, File file, String str, ee eeVar, boolean[] zArr, String str2, yvc yvcVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = eeVar;
        this.f = zArr;
        this.h = str2;
        this.n = yvcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[Catch: all -> 0x02b0, SYNTHETIC, TRY_LEAVE, TryCatch #10 {all -> 0x02b0, blocks: (B:107:0x02af, B:106:0x02ac, B:112:0x0292, B:102:0x02a7), top: B:65:0x01fa, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0292 A[Catch: all -> 0x02b0, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02b0, blocks: (B:107:0x02af, B:106:0x02ac, B:112:0x0292, B:102:0x02a7), top: B:65:0x01fa, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ec A[Catch: Exception -> 0x033a, TryCatch #16 {Exception -> 0x033a, blocks: (B:34:0x0109, B:53:0x01d6, B:55:0x01dc, B:56:0x01df, B:116:0x02e8, B:118:0x02ec, B:122:0x02f8, B:164:0x02e3, B:170:0x016c, B:172:0x017f, B:177:0x018d, B:178:0x01c7, B:180:0x01d2, B:182:0x01b0, B:185:0x0166), top: B:33:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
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
        File file2;
        char c;
        char c2;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        long j;
        cp4 l;
        switch (this.a) {
            case 0:
                em0 em0Var = (em0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                mz5 mz5Var = (mz5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!em0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, em0Var.l, mz5Var);
                            int i2 = mz5Var.b;
                            synchronized (em0Var.h) {
                                dm0 dm0Var = new dm0(i);
                                dm0Var.c = (int) randomAccessFile.length();
                                arrayList.add(dm0Var);
                                randomAccessFile.write(mz5Var.a, 0, i2);
                                dm0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        pj4.g(th2, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        mz5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                ee eeVar = (ee) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.f;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.h;
                String str2 = (String) this.n;
                String str3 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    eeVar.dismiss();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (tLObject != null) {
                    ep7.s1(i3).k4(authorizationform.users, false);
                    lg8 lg8Var = new lg8(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    lg8Var.G1 = true;
                    if (cm.R1()) {
                        externalActionActivity.d.b(-1, lg8Var);
                    } else {
                        externalActionActivity.c.b(-1, lg8Var);
                    }
                    if (!cm.R1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.d0();
                    if (cm.R1()) {
                        externalActionActivity.d.d0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                pd5 pd5Var = (pd5) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                lg5 lg5Var = (lg5) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(pd5Var, mg5.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Throwable th3) {
                        pd5Var.close();
                        throw th3;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f = mg5.f(pd5Var, str4, bArr3);
                    pd5Var.close();
                    bArr = f;
                    cVar = cVar2;
                    bArr2 = bArr3;
                    str = null;
                } catch (Exception e3) {
                    e = e3;
                    String h = wf5.h("widget sign data", e);
                    pd5Var.close();
                    cVar = cVar2;
                    bArr = null;
                    bArr2 = bArr3;
                    str = h;
                    cm.f3(new wm7((Object) jSONObject, (Object) str, (Object) lg5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                cm.f3(new wm7((Object) jSONObject, (Object) str, (Object) lg5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 3:
                ?? r1 = this.b;
                File file3 = (File) this.c;
                String str6 = (String) this.d;
                ee eeVar2 = (ee) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                yvc yvcVar = (yvc) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr3;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.c0(r1, file3, null);
                            r6 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr3;
                        } else {
                            if (r1 == 0) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, cm.q0(0, kj4.E(file3)));
                            } else if (r1 == 1) {
                                File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file5.mkdirs();
                                file = new File(file5, cm.q0(1, kj4.E(file3)));
                            } else {
                                File file6 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                file6.mkdirs();
                                File file7 = new File(file6, str6);
                                if (file7.exists()) {
                                    int lastIndexOf = str6.lastIndexOf(46);
                                    for (int i5 = 0; i5 < 10; i5++) {
                                        file7 = new File(file6, lastIndexOf != -1 ? str6.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + str6.substring(lastIndexOf) : str6 + "(" + (i5 + 1) + ")");
                                        if (file7.exists()) {
                                        }
                                    }
                                }
                                file = file7;
                            }
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            long currentTimeMillis = System.currentTimeMillis() - 500;
                            try {
                                try {
                                    fileInputStream = new FileInputStream(file3);
                                    try {
                                        try {
                                            channel = fileInputStream.getChannel();
                                            try {
                                                channel2 = new FileOutputStream(file).getChannel();
                                            } catch (Throwable th4) {
                                                th = th4;
                                                fileInputStream2 = fileInputStream;
                                                c = 0;
                                                file2 = file;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th;
                                            try {
                                                fileInputStream2.close();
                                                throw th;
                                            } catch (Throwable th6) {
                                                th.addSuppressed(th6);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        fileInputStream2 = fileInputStream;
                                        c = 0;
                                        file2 = file;
                                        th = th;
                                        fileInputStream2.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    c = 0;
                                    file2 = file;
                                    pj4.g(e, true);
                                    c2 = c;
                                    if (zArr2[c]) {
                                    }
                                    if (r6 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file2);
                                    r1 = zArr;
                                    if (r6 != 0) {
                                        cm.f3(new vz6(yvcVar, fromFile, (byte) 1));
                                    }
                                    if (eeVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                pj4.g(e, true);
                                c2 = c;
                                if (zArr2[c]) {
                                }
                                if (r6 != 0) {
                                }
                                fromFile = Uri.fromFile(file2);
                                r1 = zArr;
                                if (r6 != 0) {
                                }
                                if (eeVar2 != null) {
                                }
                            }
                            try {
                                try {
                                    long size = channel.size();
                                    try {
                                        if (cm.J1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                            if (eeVar2 != null) {
                                                cm.f3(new fd(eeVar2, (byte) 6));
                                            }
                                            if (channel2 != null) {
                                                channel2.close();
                                            }
                                            channel.close();
                                            fileInputStream.close();
                                            return;
                                        }
                                    } catch (Throwable th8) {
                                        pj4.g(th8, true);
                                    }
                                    long j2 = 0;
                                    while (j2 < size) {
                                        if (zArr2[r6]) {
                                            FileInputStream fileInputStream3 = fileInputStream;
                                            c = r6;
                                            file2 = file;
                                            if (channel2 != null) {
                                                channel2.close();
                                            }
                                            channel.close();
                                            fileInputStream3.close();
                                            c2 = 1;
                                            if (zArr2[c]) {
                                                r6 = c2;
                                            } else {
                                                file2.delete();
                                                r6 = c;
                                            }
                                            if (r6 != 0) {
                                                zArr = zArr3;
                                            } else if (r1 == 2) {
                                                zArr = zArr3;
                                                ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file2.getName(), file2.getName(), false, str7, file2.getAbsolutePath(), file2.length(), true);
                                            } else {
                                                zArr = zArr3;
                                                cm.d(file2.getAbsoluteFile());
                                            }
                                            fromFile = Uri.fromFile(file2);
                                            r1 = zArr;
                                        } else {
                                            c = r6;
                                            fileInputStream2 = fileInputStream;
                                            file2 = file;
                                            try {
                                                channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                long j3 = j2;
                                                if (eeVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                    j = 4096;
                                                } else {
                                                    currentTimeMillis = System.currentTimeMillis();
                                                    j = 4096;
                                                    cm.f3(new k43((Object) eeVar2, (int) ((j3 / size) * 100.0f), (byte) 22));
                                                }
                                                j2 = j3 + j;
                                                fileInputStream = fileInputStream2;
                                                r6 = c;
                                                file = file2;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                Throwable th10 = th;
                                                if (channel2 != null) {
                                                    throw th10;
                                                }
                                                try {
                                                    channel2.close();
                                                    throw th10;
                                                } catch (Throwable th11) {
                                                    th10.addSuppressed(th11);
                                                    throw th10;
                                                }
                                            }
                                        }
                                    }
                                    FileInputStream fileInputStream32 = fileInputStream;
                                    c = r6;
                                    file2 = file;
                                    if (channel2 != null) {
                                    }
                                    channel.close();
                                    fileInputStream32.close();
                                    c2 = 1;
                                    if (zArr2[c]) {
                                    }
                                    if (r6 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file2);
                                    r1 = zArr;
                                } catch (Throwable th12) {
                                    th = th12;
                                    Throwable th13 = th;
                                    if (channel == null) {
                                        throw th13;
                                    }
                                    try {
                                        channel.close();
                                        throw th13;
                                    } catch (Throwable th14) {
                                        th13.addSuppressed(th14);
                                        throw th13;
                                    }
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                fileInputStream2 = fileInputStream;
                                c = r6;
                                file2 = file;
                                Throwable th102 = th;
                                if (channel2 != null) {
                                }
                            }
                        }
                        if (r6 != 0 && yvcVar != null) {
                            cm.f3(new vz6(yvcVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        pj4.g(e, z);
                        if (eeVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = zArr3;
                    pj4.g(e, z);
                    if (eeVar2 != null) {
                    }
                }
                if (eeVar2 != null) {
                    cm.f3(new uz6(eeVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                k19 k19Var = (k19) this.f;
                p5e p5eVar = (p5e) this.h;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    ek.c0(i6, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : cm.v0();
                yj0 h2 = yj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                o97 o97Var = new o97();
                o97Var.W(yj0.l);
                k19Var.a();
                String str8 = k19Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    nn6.k("offerToken can not be empty");
                    return;
                } else {
                    o97Var.b = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(o97Var.o()), p5eVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                f6c f6cVar = (f6c) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                e eVar2 = new e((Object) runnableArr, (Object) textViewArr, i7, (Object) f6cVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    hd5 hd5Var = new hd5(D, walletTransactionPeer.address, nftitem, strArr[0], eVar2);
                    D.E0(hd5Var);
                    l = new cp4(hd5Var, (byte) 28);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, eVar2);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ zl0(em0 em0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, mz5 mz5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = em0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = mz5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    public /* synthetic */ zl0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ zl0(ExternalActionActivity externalActionActivity, ee eeVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = eeVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ zl0(Runnable[] runnableArr, TextView[] textViewArr, int i, f6c f6cVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = f6cVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
