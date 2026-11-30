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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vd7(w88 w88Var, View view, k89 k89Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = w88Var;
        this.d = view;
        this.e = k89Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, ps9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [at9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        ik6 ik6Var;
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
                ef7 ef7Var = (ef7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    ef7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ef7Var.z5(i, -updates.chat_id, arrayList2);
                ef7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                ie7 ie7Var = (ie7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = ie7Var.a;
                ArrayList arrayList3 = ie7Var.e;
                if (iArr[0] == ie7Var.f) {
                    ie7Var.c = false;
                    ie7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ef7.s1(i8).c4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        ie7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        ie7Var.d = arrayList3.size() >= ie7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        ie7Var.d = true;
                    }
                    lq7 f = lq7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ie7Var.b);
                    objArr[c] = ie7Var;
                    f.k(lq7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((uh7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                np7 np7Var = (np7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rm1 rm1Var = (rm1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    np7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    np7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = ig3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? np7Var.a().X1(Long.valueOf(n)) : np7Var.a().M0(Long.valueOf(-n));
                } else {
                    np7Var.getClass();
                }
                rm1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                ls7 ls7Var = (ls7) this.c;
                ik6 ik6Var2 = (ik6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = ls7Var.b;
                ik6 ik6Var3 = ls7Var.c;
                ik6 ik6Var4 = ls7Var.f;
                int i9 = ls7Var.J;
                ls7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < ik6Var2.m()) {
                    long j = ik6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) ik6Var3.f(j);
                    if (sparseArray == null) {
                        ik6Var = ik6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) ik6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            ik6 ik6Var5 = ik6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            a77 a77Var = (a77) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (a77Var == null || a77Var.J || (z7 && !a77Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = a77.B0(a77Var.k);
                                Integer num6 = (Integer) ik6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    ls7Var.e.l(B0);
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
                                    if (!ls7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = ls7Var.getMessagesController().v2(B0);
                                        int i12 = ls7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            ls7Var.J = i13;
                                            ls7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            ls7Var.J = intValue3;
                                            ls7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    ik6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    ik6Var4.l(B0);
                                    ls7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(a77Var);
                                ls7Var.a.remove(a77Var);
                                if (ls7.y(a77Var)) {
                                    ls7Var.K--;
                                }
                                arrayList4.add(a77Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            ik6Var2 = ik6Var5;
                            z6 = z7;
                            arrayList6 = arrayList;
                        }
                        ik6Var = ik6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            ik6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    ik6Var2 = ik6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    hl.d3(new as7(ls7Var, arrayList4, (byte) 1));
                }
                if (i9 != ls7Var.J) {
                    if (ls7Var.L) {
                        ls7Var.Q(ls7Var.M > ls7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        ls7Var.Z(ls7Var.L);
                    }
                    hl.d3(new es7(ls7Var, ik6Var4.m(), (byte) 1));
                }
                ls7Var.L = false;
                if (ls7Var.S) {
                    ls7Var.S(ls7Var.t());
                    return;
                }
                return;
            case 5:
                r08 r08Var = (r08) this.c;
                qx qxVar = (qx) this.d;
                qx qxVar2 = (qx) this.e;
                boolean z8 = this.b;
                byte b2 = 0;
                r08Var.f.f(new p08(r08Var, qxVar, b2));
                r08Var.f.f(new p08(r08Var, qxVar2, b2));
                r08Var.E = z8;
                return;
            case 6:
                w38 w38Var = (w38) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                g48 g48Var = w38Var.e;
                g48Var.e1 = passwordsettings.email;
                if (z9) {
                    g48Var.f1 = g48Var.Q0;
                }
                byte[] bArr5 = g48Var.d1;
                byte[] bArr6 = g48Var.f1;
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
                if (g48.R0(bArr3, Long.valueOf(g48Var.c1)) && bArr4.length != 0 && g48Var.c1 != 0) {
                    if (g48Var.c != 0) {
                        w38Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) g48Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new t38(w38Var, (byte) 1));
                    return;
                }
                if (z9) {
                    i5 = ((e) g48Var).currentAccount;
                    wec.h(i5).t();
                    g48Var.O0 = (byte) 0;
                    g48Var.U1();
                    return;
                }
                TL_account.authorizationForm authorizationform = g48Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    g48Var.E.errors.clear();
                }
                byte[] bArr10 = g48Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.c(new qf7((Object) w38Var, (Object) w38Var.b, (Object) w38Var.d, (byte) 24));
                    return;
                } else {
                    w38Var.b();
                    return;
                }
            case 7:
                w38 w38Var2 = (w38) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                g48 g48Var2 = w38Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    g48Var2.K = password;
                    TwoStepVerificationActivity.e0(password);
                    g48Var2.D1(z10);
                    return;
                }
                return;
            case 8:
                w38 w38Var3 = (w38) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z11 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                g48 g48Var3 = w38Var3.e;
                if (tL_secureSecretSettings != null) {
                    g48Var3.d1 = tL_secureSecretSettings.secure_secret;
                    g48Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        g48Var3.f1 = Utilities.s(bArr, hl.h1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            g48Var3.f1 = Utilities.m(hl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            hl.d3(new vd7((Object) w38Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            hl.d3(new qg7(w38Var3, (byte) 25));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = g48Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        g48Var3.f1 = Utilities.m(hl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    g48Var3.d1 = null;
                    g48Var3.c1 = 0L;
                }
                bArr2 = bArr;
                hl.d3(new vd7((Object) w38Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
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
                    TwoStepVerificationActivity.e0(password2);
                    pVar.F0(z12);
                    return;
                }
                return;
            case 10:
                w88 w88Var = (w88) this.c;
                View view = (View) this.d;
                k89 k89Var = (k89) this.e;
                boolean z13 = this.b;
                t98 t98Var = w88Var.a;
                jj.X(t98Var.s2, t98Var.r1, 1, new zv1(w88Var, z13, k89Var, view));
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                bm9 bm9Var = (bm9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                rm9.k(eVar, z14, new rb8((Object) bm9Var, (Object) trim, (byte) 23));
                return;
            case 12:
                at9 at9Var = (at9) this.c;
                tr9 tr9Var = (tr9) this.d;
                boolean z15 = this.b;
                ws9 ws9Var = (ws9) this.e;
                long j2 = at9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    tr9Var.g();
                    h = tr9Var.h();
                    kr9 kr9Var = at9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(tr9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(at9.f(nanoTime));
                    kr9Var.b(r12.toString());
                    at9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = at9Var;
                }
                try {
                    if (!z15 || z2) {
                        File file = tr9Var.a;
                        try {
                            synchronized (tr9Var) {
                                try {
                                    i7 = tr9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                q2f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            at9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            q2f.c(file);
                            at9Var = at9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = tr9Var.a;
                        ?? r0 = at9Var.k;
                        ?? ps9Var = new ps9(at9Var, ws9Var, file3, h, true);
                        r0.execute(ps9Var);
                        at9Var = ps9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new ns9(r12, e, b));
                    return;
                }
            case 13:
                hba hbaVar = (hba) this.c;
                k5 k5Var = (k5) this.d;
                jba jbaVar = (jba) this.e;
                boolean z16 = this.b;
                hbaVar.a = kba.B(k5Var.a).z(jbaVar.c, jbaVar.a, jbaVar.x);
                if (z16 && jbaVar.r) {
                    new File(jbaVar.c).delete();
                }
                hbaVar.c.countDown();
                return;
            case 14:
                yda ydaVar = (yda) this.c;
                i03 i03Var = (i03) this.d;
                r54 r54Var = (r54) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ydaVar.b.e(i03Var, r54Var.a, z17);
                return;
            case 15:
                v0b v0bVar = (v0b) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ArrayList arrayList7 = v0bVar.l;
                int i14 = v0bVar.a;
                if (iArr2[0] == v0bVar.m) {
                    v0bVar.i = false;
                    v0bVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        ef7.s1(i14).j4(tL_payments_savedStarGifts.users, false);
                        ef7.s1(i14).c4(tL_payments_savedStarGifts.chats, false);
                        if (z18) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        v0bVar.k = tL_payments_savedStarGifts.next_offset;
                        v0bVar.n = tL_payments_savedStarGifts.count;
                        v0bVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        v0bVar.j = arrayList7.size() > v0bVar.n || v0bVar.k == null;
                    } else {
                        v0bVar.j = true;
                    }
                    lq7.f(i14).k(lq7.H3, Long.valueOf(v0bVar.b), v0bVar);
                    return;
                }
                return;
            case 16:
                e8b e8bVar = (e8b) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z19 = this.b;
                id idVar = (id) this.e;
                p8b p8bVar = e8bVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    qu6.d0(wec.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        qu6.d0(wec.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        p8bVar.M1 = tL_messages_stickerSet;
                        p8bVar.M0();
                        p8bVar.U0();
                    }
                }
                idVar.dismiss();
                return;
            case 17:
                zbb zbbVar = (zbb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                zbbVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(zbbVar.Z0));
                } catch (Exception e3) {
                    ed4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(zbbVar.Z0));
                        } catch (Exception e4) {
                            ed4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                hl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                wrb wrbVar = (wrb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    xrb.f0 = xrb.km.get(xrb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (wrbVar.c != null) {
                                new File(wrbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        wrbVar.c = null;
                        xrb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        xrb.g0 = str2;
                        String absolutePath = tzc.d(str2).getAbsolutePath();
                        try {
                            String str3 = wrbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(wrbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        wrbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(xrb.g0);
                            wrbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        wrbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        wrbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            wrbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    wrbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && hl.R1(queryParameter2.charAt(6))) {
                                        wrbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && hl.R1(queryParameter2.charAt(13))) {
                                        wrbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && hl.R1(queryParameter2.charAt(20))) {
                                        wrbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    wrbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            ed4.g(th4, true);
                        }
                    }
                    if (!z21 && xrb.M == null) {
                        xrb.K = wrbVar;
                        if (xrb.I == xrb.J) {
                            xrb.T = 2000;
                            xrb.U = SystemClock.elapsedRealtime();
                            hl.e3(new zi6((byte) 4), 2100L);
                        }
                    }
                    xrb.I = wrbVar;
                    xrb.r1(false, false);
                } catch (Exception e5) {
                    ed4.g(e5, true);
                }
                if (xrb.M == null && !xrb.Q) {
                    ef7.s1(wrbVar.F).I4(wrbVar, wrbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 19:
                ((nbc) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ vd7(ef7 ef7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ef7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ vd7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ vd7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
