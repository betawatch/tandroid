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
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zo7(jl8 jl8Var, View view, kl9 kl9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = jl8Var;
        this.d = view;
        this.e = kl9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        byte b;
        dv6 dv6Var;
        boolean z;
        Integer num;
        int i;
        int i2;
        int i3;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        int i4;
        int i5;
        byte[] bArr;
        byte[] bArr2;
        String[] split;
        byte b2 = 3;
        byte b3 = 27;
        byte b4 = 2;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                ap7 ap7Var = (ap7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i6 = ap7Var.a;
                ArrayList arrayList2 = ap7Var.e;
                if (iArr[0] == ap7Var.f) {
                    ap7Var.c = false;
                    ap7Var.f = -1;
                    if (tLObject instanceof yjc) {
                        yjc yjcVar = (yjc) tLObject;
                        wp7.w1(i6).j4(yjcVar.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(yjcVar.chats);
                        ap7Var.g = yjcVar instanceof akc ? yjcVar.count : yjcVar.chats.size();
                        ap7Var.d = arrayList2.size() >= ap7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        ap7Var.d = true;
                    }
                    q28 f = q28.f(i6);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ap7Var.b);
                    objArr[c] = ap7Var;
                    f.k(q28.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((ms7) this.c).s1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((q08) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                ege egeVar = (ege) this.d;
                HashSet hashSet = (HashSet) this.e;
                an.x1(editTextBoldCursor);
                if (!z3 || egeVar == null) {
                    return;
                }
                egeVar.a(hashSet);
                return;
            case 4:
                y08 y08Var = (y08) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                jp1 jp1Var = (jp1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof aic) {
                    aic aicVar = (aic) tLObject2;
                    y08Var.a().q4(aicVar.users, false);
                    y08Var.a().j4(aicVar.chats, false);
                    long n = cm3.n(aicVar.peer);
                    obj = n >= 0 ? y08Var.a().b2(Long.valueOf(n)) : y08Var.a().O0(Long.valueOf(-n));
                } else {
                    y08Var.getClass();
                }
                jp1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                o48 o48Var = (o48) this.c;
                dv6 dv6Var2 = (dv6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = o48Var.b;
                dv6 dv6Var3 = o48Var.c;
                dv6 dv6Var4 = o48Var.f;
                int i7 = o48Var.M;
                o48Var.getAccountInstance().d();
                Integer num4 = 0;
                int i8 = 0;
                while (i8 < dv6Var2.m()) {
                    long j = dv6Var2.j(i8);
                    SparseArray sparseArray = (SparseArray) dv6Var3.f(j);
                    if (sparseArray == null) {
                        dv6Var = dv6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                        b = b5;
                    } else {
                        ArrayList arrayList5 = (ArrayList) dv6Var2.f(j);
                        int size = arrayList5.size();
                        b = b5;
                        int i9 = 0;
                        while (i9 < size) {
                            dv6 dv6Var5 = dv6Var2;
                            int intValue = ((Integer) arrayList5.get(i9)).intValue();
                            boolean z6 = z5;
                            hh7 hh7Var = (hh7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (hh7Var == null || hh7Var.J || (z6 && !hh7Var.I)) {
                                i2 = i8;
                                i3 = i9;
                                arrayList = arrayList5;
                            } else {
                                i2 = i8;
                                long E0 = hh7.E0(hh7Var.k);
                                Integer num6 = (Integer) dv6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i3 = i9;
                                    o48Var.e.l(E0);
                                    Integer num8 = num7;
                                    arrayList = arrayList5;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    i3 = i9;
                                    Integer num9 = num7;
                                    arrayList = arrayList5;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!o48Var.getMessagesController().r2(E0)) {
                                        boolean z22 = o48Var.getMessagesController().z2(E0);
                                        int i10 = o48Var.M;
                                        if (z22) {
                                            int i11 = i10 - (num10.intValue() > 0 ? b : (byte) 0);
                                            o48Var.M = i11;
                                            o48Var.M = i11 + (num3.intValue() > 0 ? b : (byte) 0);
                                        } else {
                                            int intValue3 = i10 - num10.intValue();
                                            o48Var.M = intValue3;
                                            o48Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    dv6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    dv6Var4.l(E0);
                                    o48Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(hh7Var);
                                o48Var.a.remove(hh7Var);
                                if (o48.y(hh7Var)) {
                                    o48Var.N--;
                                }
                                arrayList3.add(hh7Var);
                            }
                            i9 = i3 + 1;
                            num4 = num5;
                            dv6Var2 = dv6Var5;
                            z5 = z6;
                            i8 = i2;
                            arrayList5 = arrayList;
                        }
                        dv6Var = dv6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                        if (sparseArray.size() == 0) {
                            dv6Var3.l(j);
                        }
                    }
                    i8 = i + 1;
                    b5 = b;
                    num4 = num;
                    dv6Var2 = dv6Var;
                    z5 = z;
                }
                byte b6 = b5;
                if (!arrayList3.isEmpty()) {
                    an.h3(new e48(o48Var, arrayList3, b6));
                }
                if (i7 != o48Var.M) {
                    if (o48Var.O) {
                        o48Var.Q(o48Var.P > o48Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        o48Var.Z(o48Var.O);
                    }
                    an.h3(new i48(o48Var, dv6Var4.m(), (byte) 1));
                }
                o48Var.O = false;
                if (o48Var.V) {
                    o48Var.S(o48Var.t());
                    return;
                }
                return;
            case 6:
                cd8 cd8Var = (cd8) this.c;
                rz rzVar = (rz) this.d;
                rz rzVar2 = (rz) this.e;
                boolean z7 = this.b;
                byte b7 = 0;
                cd8Var.f.f(new ad8(cd8Var, rzVar, b7));
                cd8Var.f.f(new ad8(cd8Var, rzVar2, b7));
                cd8Var.E = z7;
                return;
            case 7:
                hg8 hg8Var = (hg8) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                rg8 rg8Var = hg8Var.e;
                rg8Var.h1 = passwordsettings.email;
                if (z8) {
                    rg8Var.i1 = rg8Var.T0;
                }
                byte[] bArr5 = rg8Var.g1;
                byte[] bArr6 = rg8Var.i1;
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
                if (rg8.a1(bArr3, Long.valueOf(rg8Var.f1)) && bArr4.length != 0 && rg8Var.f1 != 0) {
                    if (rg8Var.c != 0) {
                        hg8Var.a();
                        return;
                    }
                    tqc tqcVar = new tqc();
                    i5 = ((e) rg8Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(tqcVar, new eg8(hg8Var, b5));
                    return;
                }
                if (z8) {
                    i4 = ((e) rg8Var).currentAccount;
                    aee.h(i4).t();
                    rg8Var.R0 = (byte) 0;
                    rg8Var.d2();
                    return;
                }
                TL_account.authorizationForm authorizationform = rg8Var.H;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    rg8Var.H.errors.clear();
                }
                byte[] bArr10 = rg8Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new h98(hg8Var, hg8Var.b, hg8Var.d, b2));
                    return;
                } else {
                    hg8Var.b();
                    return;
                }
            case 8:
                hg8 hg8Var2 = (hg8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                rg8 rg8Var2 = hg8Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    rg8Var2.N = password;
                    TwoStepVerificationActivity.n0(password);
                    rg8Var2.M1(z9);
                    return;
                }
                return;
            case 9:
                hg8 hg8Var3 = (hg8) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                y6c y6cVar = passwordsettings2.secure_settings;
                rg8 rg8Var3 = hg8Var3.e;
                if (y6cVar != null) {
                    rg8Var3.g1 = y6cVar.secure_secret;
                    rg8Var3.f1 = y6cVar.secure_secret_id;
                    o6c o6cVar = y6cVar.secure_algo;
                    if (o6cVar instanceof q6c) {
                        bArr = ((q6c) o6cVar).salt;
                        rg8Var3.i1 = Utilities.s(bArr, an.k1(str), bArr);
                    } else {
                        if (o6cVar instanceof p6c) {
                            p6c p6cVar = (p6c) o6cVar;
                            byte[] bArr11 = p6cVar.salt;
                            rg8Var3.i1 = Utilities.m(an.k1(str), p6cVar.salt);
                            bArr2 = bArr11;
                            an.h3(new zo7((Object) hg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (o6cVar instanceof r6c) {
                            an.h3(new e28(hg8Var3, (byte) 15));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    o6c o6cVar2 = rg8Var3.N.new_secure_algo;
                    if (o6cVar2 instanceof p6c) {
                        p6c p6cVar2 = (p6c) o6cVar2;
                        byte[] bArr12 = p6cVar2.salt;
                        rg8Var3.i1 = Utilities.m(an.k1(str), p6cVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    rg8Var3.g1 = null;
                    rg8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                an.h3(new zo7((Object) hg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                return;
            case 10:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z11 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.e0 = password2;
                    TwoStepVerificationActivity.n0(password2);
                    pVar.O0(z11);
                    return;
                }
                return;
            case 11:
                jl8 jl8Var = (jl8) this.c;
                View view = (View) this.d;
                kl9 kl9Var = (kl9) this.e;
                boolean z12 = this.b;
                fm8 fm8Var = jl8Var.a;
                dl.X(fm8Var.g2, fm8Var.f1, 1, new qy1(jl8Var, z12, kl9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                ry9 ry9Var = (ry9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                hz9.k(eVar, z13, new hk8(ry9Var, trim, b3));
                return;
            case 13:
                y5a y5aVar = (y5a) this.c;
                r4a r4aVar = (r4a) this.d;
                boolean z14 = this.b;
                u5a u5aVar = (u5a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    r4aVar.g();
                    long h = r4aVar.h();
                    y5aVar.o.b("active output finalized: size=" + r4aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + y5a.i(nanoTime));
                    y5aVar.k();
                    long j2 = (long) y5aVar.t;
                    boolean z15 = h > j2;
                    if (z14 && !z15) {
                        y5aVar.d(u5aVar, r4aVar.a, h, true);
                        return;
                    }
                    File file = r4aVar.a;
                    try {
                        try {
                            y5aVar.D(file, r4aVar, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                            l4h.c(file);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            l4h.c(file);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e) {
                    y5aVar.i.post(new k5a(y5aVar, e, b4));
                    return;
                }
            case 14:
                uoa uoaVar = (uoa) this.c;
                k5 k5Var = (k5) this.d;
                woa woaVar = (woa) this.e;
                boolean z16 = this.b;
                uoaVar.a = xoa.B(k5Var.a).z(woaVar.c, woaVar.a, woaVar.x);
                if (z16 && woaVar.r) {
                    new File(woaVar.c).delete();
                }
                uoaVar.c.countDown();
                return;
            case 15:
                ura uraVar = (ura) this.c;
                n43 n43Var = (n43) this.d;
                ac4 ac4Var = (ac4) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                uraVar.b.e(n43Var, ac4Var.a, z17);
                return;
            case 16:
                rmb rmbVar = (rmb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                df dfVar = (df) this.d;
                cnb cnbVar = rmbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    c57.e0(aee.w0).N1(tL_messages_stickerSet, true);
                    if (z18) {
                        c57.e0(aee.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        cnbVar.L1 = tL_messages_stickerSet;
                        cnbVar.H0();
                        cnbVar.P0();
                    }
                }
                dfVar.dismiss();
                return;
            case 17:
                vqb vqbVar = (vqb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                vqbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(vqbVar.Z0));
                } catch (Exception e2) {
                    lk4.g(e2, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(vqbVar.Z0));
                        } catch (Exception e3) {
                            lk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                an.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                eqd eqdVar = (eqd) this.d;
                boolean z20 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    fqd.d0 = fqd.cm.get(fqd.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (eqdVar.c != null) {
                                new File(eqdVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        eqdVar.c = null;
                        fqd.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        fqd.e0 = str2;
                        String absolutePath = w0f.d(str2).getAbsolutePath();
                        try {
                            String str3 = eqdVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(eqdVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        eqdVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(fqd.e0);
                            eqdVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i12 = 0; i12 < split.length; i12++) {
                                    if ("blur".equals(split[i12])) {
                                        eqdVar.h = true;
                                    } else if ("motion".equals(split[i12])) {
                                        eqdVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            eqdVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    eqdVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && an.U1(queryParameter2.charAt(6))) {
                                        eqdVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && an.U1(queryParameter2.charAt(13))) {
                                        eqdVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && an.U1(queryParameter2.charAt(20))) {
                                        eqdVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    eqdVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th3) {
                            lk4.g(th3, true);
                        }
                    }
                    if (!z20 && fqd.M == null) {
                        fqd.K = eqdVar;
                        if ((fqd.I == fqd.J) != false) {
                            fqd.T = 2000;
                            fqd.U = SystemClock.elapsedRealtime();
                            an.i3(new i07(b4), 2100L);
                        }
                    }
                    fqd.I = eqdVar;
                    fqd.s1(false, false);
                } catch (Exception e4) {
                    lk4.g(e4, true);
                }
                if (fqd.M == null && !fqd.Q) {
                    wp7.w1(eqdVar.I).P4(eqdVar, eqdVar.i(false), z20, false);
                }
                b1Var.run();
                return;
            case 19:
                ((mae) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ zo7(rmb rmbVar, TLObject tLObject, boolean z, df dfVar) {
        this.a = (byte) 16;
        this.c = rmbVar;
        this.e = tLObject;
        this.b = z;
        this.d = dfVar;
    }

    public /* synthetic */ zo7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ zo7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ zo7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ zo7(EditTextBoldCursor editTextBoldCursor, boolean z, ege egeVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = egeVar;
        this.e = hashSet;
    }
}
