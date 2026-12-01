// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ we7(aa8 aa8Var, View view, o99 o99Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = aa8Var;
        this.d = view;
        this.e = o99Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, st9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [du9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        fl6 fl6Var;
        boolean z;
        Integer num;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        Integer num2;
        Integer num3;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r12;
        long h;
        boolean z2;
        int i7;
        String[] split;
        byte b = 2;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    fg7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                fg7Var.z5(i, -updates.chat_id, arrayList2);
                fg7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                jf7 jf7Var = (jf7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = jf7Var.a;
                ArrayList arrayList3 = jf7Var.e;
                if (iArr[0] == jf7Var.f) {
                    jf7Var.c = false;
                    jf7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        fg7.s1(i8).c4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        jf7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        jf7Var.d = arrayList3.size() >= jf7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        jf7Var.d = true;
                    }
                    or7 f = or7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(jf7Var.b);
                    objArr[c] = jf7Var;
                    f.k(or7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((vi7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                qq7 qq7Var = (qq7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                dn1 dn1Var = (dn1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    qq7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    qq7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? qq7Var.a().X1(Long.valueOf(n)) : qq7Var.a().M0(Long.valueOf(-n));
                } else {
                    qq7Var.getClass();
                }
                dn1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                pt7 pt7Var = (pt7) this.c;
                fl6 fl6Var2 = (fl6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = pt7Var.b;
                fl6 fl6Var3 = pt7Var.c;
                fl6 fl6Var4 = pt7Var.f;
                int i9 = pt7Var.J;
                pt7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < fl6Var2.m()) {
                    long j = fl6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) fl6Var3.f(j);
                    if (sparseArray == null) {
                        fl6Var = fl6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) fl6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            fl6 fl6Var5 = fl6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            z77 z77Var = (z77) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (z77Var == null || z77Var.J || (z7 && !z77Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = z77.B0(z77Var.k);
                                Integer num6 = (Integer) fl6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    pt7Var.e.l(B0);
                                    Integer num8 = num7;
                                    i4 = size;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    arrayList = arrayList6;
                                    Integer num9 = num7;
                                    i4 = size;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!pt7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = pt7Var.getMessagesController().v2(B0);
                                        int i12 = pt7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            pt7Var.J = i13;
                                            pt7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            pt7Var.J = intValue3;
                                            pt7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    fl6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    fl6Var4.l(B0);
                                    pt7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(z77Var);
                                pt7Var.a.remove(z77Var);
                                if (pt7.y(z77Var)) {
                                    pt7Var.K--;
                                }
                                arrayList4.add(z77Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            fl6Var2 = fl6Var5;
                            z6 = z7;
                            arrayList6 = arrayList;
                        }
                        fl6Var = fl6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            fl6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    fl6Var2 = fl6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    gl.d3(new et7(pt7Var, arrayList4, (byte) 1));
                }
                if (i9 != pt7Var.J) {
                    if (pt7Var.L) {
                        pt7Var.Q(pt7Var.M > pt7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        pt7Var.Z(pt7Var.L);
                    }
                    gl.d3(new it7(pt7Var, fl6Var4.m(), (byte) 1));
                }
                pt7Var.L = false;
                if (pt7Var.S) {
                    pt7Var.S(pt7Var.t());
                    return;
                }
                return;
            case 5:
                w18 w18Var = (w18) this.c;
                px pxVar = (px) this.d;
                px pxVar2 = (px) this.e;
                boolean z8 = this.b;
                byte b2 = 0;
                w18Var.f.f(new u18(w18Var, pxVar, b2));
                w18Var.f.f(new u18(w18Var, pxVar2, b2));
                w18Var.E = z8;
                return;
            case 6:
                a58 a58Var = (a58) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                l58 l58Var = a58Var.e;
                l58Var.e1 = passwordsettings.email;
                if (z9) {
                    l58Var.f1 = l58Var.Q0;
                }
                byte[] bArr5 = l58Var.d1;
                byte[] bArr6 = l58Var.f1;
                if (bArr5 != null && bArr5.length == 32) {
                    byte[] bArr7 = new byte[32];
                    System.arraycopy(bArr6, 0, bArr7, 0, 32);
                    byte[] bArr8 = new byte[16];
                    System.arraycopy(bArr6, 32, bArr8, 0, 16);
                    byte[] bArr9 = new byte[32];
                    System.arraycopy(bArr5, 0, bArr9, 0, 32);
                    Utilities.b(bArr9, bArr7, bArr8, 0, 32, 0, 0);
                    bArr3 = bArr9;
                }
                if (l58.S0(bArr3, Long.valueOf(l58Var.c1)) && bArr4.length != 0 && l58Var.c1 != 0) {
                    if (l58Var.c != 0) {
                        a58Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) l58Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new x48(a58Var, (byte) 1));
                    return;
                }
                if (z9) {
                    i5 = ((e) l58Var).currentAccount;
                    dgc.h(i5).t();
                    l58Var.O0 = (byte) 0;
                    l58Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = l58Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    l58Var.E.errors.clear();
                }
                byte[] bArr10 = l58Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.c(new ah7(a58Var, a58Var.b, a58Var.d, (byte) 24));
                    return;
                } else {
                    a58Var.b();
                    return;
                }
            case 7:
                a58 a58Var2 = (a58) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                l58 l58Var2 = a58Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    l58Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    l58Var2.E1(z10);
                    return;
                }
                return;
            case 8:
                a58 a58Var3 = (a58) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z11 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                l58 l58Var3 = a58Var3.e;
                if (tL_secureSecretSettings != null) {
                    l58Var3.d1 = tL_secureSecretSettings.secure_secret;
                    l58Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        l58Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            l58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            gl.d3(new we7((Object) a58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            gl.d3(new ja7(a58Var3, (byte) 29));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = l58Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        l58Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    l58Var3.d1 = null;
                    l58Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new we7((Object) a58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                return;
            case 9:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z12 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z12);
                    return;
                }
                return;
            case 10:
                aa8 aa8Var = (aa8) this.c;
                View view = (View) this.d;
                o99 o99Var = (o99) this.e;
                boolean z13 = this.b;
                ya8 ya8Var = aa8Var.a;
                ij.X(ya8Var.s2, ya8Var.r1, 1, new lw1(aa8Var, z13, o99Var, view));
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                fn9 fn9Var = (fn9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                vn9.k(eVar, z14, new wc8((Object) fn9Var, (Object) trim, (byte) 23));
                return;
            case 12:
                du9 du9Var = (du9) this.c;
                xs9 xs9Var = (xs9) this.d;
                boolean z15 = this.b;
                zt9 zt9Var = (zt9) this.e;
                long j2 = du9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    xs9Var.g();
                    h = xs9Var.h();
                    os9 os9Var = du9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(xs9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(du9.f(nanoTime));
                    os9Var.b(r12.toString());
                    du9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = du9Var;
                }
                try {
                    if (!z15 || z2) {
                        File file = xs9Var.a;
                        try {
                            synchronized (xs9Var) {
                                try {
                                    i7 = xs9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                u3f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            du9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            u3f.c(file);
                            du9Var = du9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = xs9Var.a;
                        ?? r0 = du9Var.k;
                        ?? st9Var = new st9(du9Var, zt9Var, file3, h, true);
                        r0.execute(st9Var);
                        du9Var = st9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new qt9(r12, e, b));
                    return;
                }
            case 13:
                lca lcaVar = (lca) this.c;
                k5 k5Var = (k5) this.d;
                nca ncaVar = (nca) this.e;
                boolean z16 = this.b;
                lcaVar.a = oca.B(k5Var.a).z(ncaVar.c, ncaVar.a, ncaVar.x);
                if (z16 && ncaVar.r) {
                    new File(ncaVar.c).delete();
                }
                lcaVar.c.countDown();
                return;
            case 14:
                dfa dfaVar = (dfa) this.c;
                b13 b13Var = (b13) this.d;
                m64 m64Var = (m64) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                dfaVar.b.e(b13Var, m64Var.a, z17);
                return;
            case 15:
                a2b a2bVar = (a2b) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ArrayList arrayList7 = a2bVar.l;
                int i14 = a2bVar.a;
                if (iArr2[0] == a2bVar.m) {
                    a2bVar.i = false;
                    a2bVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        fg7.s1(i14).j4(tL_payments_savedStarGifts.users, false);
                        fg7.s1(i14).c4(tL_payments_savedStarGifts.chats, false);
                        if (z18) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        a2bVar.k = tL_payments_savedStarGifts.next_offset;
                        a2bVar.n = tL_payments_savedStarGifts.count;
                        a2bVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        a2bVar.j = arrayList7.size() > a2bVar.n || a2bVar.k == null;
                    } else {
                        a2bVar.j = true;
                    }
                    or7.f(i14).k(or7.H3, Long.valueOf(a2bVar.b), a2bVar);
                    return;
                }
                return;
            case 16:
                j9b j9bVar = (j9b) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z19 = this.b;
                hd hdVar = (hd) this.e;
                u9b u9bVar = j9bVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    nv6.d0(dgc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        nv6.d0(dgc.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        u9bVar.I1 = tL_messages_stickerSet;
                        u9bVar.G0();
                        u9bVar.O0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                ddb ddbVar = (ddb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                ddbVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(ddbVar.Z0));
                } catch (Exception e3) {
                    zd4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(ddbVar.Z0));
                        } catch (Exception e4) {
                            zd4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                gl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                dtb dtbVar = (dtb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    etb.f0 = etb.km.get(etb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (dtbVar.c != null) {
                                new File(dtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        dtbVar.c = null;
                        etb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        etb.g0 = str2;
                        String absolutePath = x0d.d(str2).getAbsolutePath();
                        try {
                            String str3 = dtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(dtbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        dtbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(etb.g0);
                            dtbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        dtbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        dtbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            dtbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    dtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                        dtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                        dtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                        dtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    dtbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            zd4.g(th4, true);
                        }
                    }
                    if (!z21 && etb.M == null) {
                        etb.K = dtbVar;
                        if (etb.I == etb.J) {
                            etb.T = 2000;
                            etb.U = SystemClock.elapsedRealtime();
                            gl.e3(new wj6((byte) 4), 2100L);
                        }
                    }
                    etb.I = dtbVar;
                    etb.r1(false, false);
                } catch (Exception e5) {
                    zd4.g(e5, true);
                }
                if (etb.M == null && !etb.Q) {
                    fg7.s1(dtbVar.F).I4(dtbVar, dtbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 19:
                ((ucc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ we7(fg7 fg7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = fg7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ we7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ we7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
