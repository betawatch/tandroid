// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class wed implements bf9, ofa, r9, OnSuccessListener, hgd, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public wed(int i, byte[] bArr) {
        this.a = (byte) 6;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int e(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int q(int i, String str) {
        int v = v(i);
        int e = e(str);
        return w(e) + e + v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void s(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        char c = 57343;
        int i2 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i2 < length) {
                char charAt2 = charSequence.charAt(i2);
                char c2 = charAt2;
                if (charAt2 >= 128) {
                    if (charAt2 < 2048) {
                        byteBuffer.put((byte) ((charAt2 >>> 6) | 960));
                    } else {
                        if (charAt2 >= 55296 && 57343 >= charAt2) {
                            int i3 = i2 + 1;
                            if (i3 != charSequence.length()) {
                                char charAt3 = charSequence.charAt(i3);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | ds7.O3));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            g7d.d(39, i2 - 1, "Unpaired surrogate at index ");
                            return;
                        }
                        byteBuffer.put((byte) ((charAt2 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt2 >>> 6) & 63) | 128));
                    }
                    c2 = (charAt2 & '?') | 128;
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        try {
            byte[] array = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int remaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i4 = remaining + arrayOffset;
            while (i2 < length2) {
                int i5 = i2 + arrayOffset;
                if (i5 >= i4 || (charAt = charSequence.charAt(i2)) >= 128) {
                    break;
                }
                array[i5] = (byte) charAt;
                i2++;
            }
            if (i2 == length2) {
                i = arrayOffset + length2;
            } else {
                i = arrayOffset + i2;
                while (i2 < length2) {
                    char charAt4 = charSequence.charAt(i2);
                    if (charAt4 < 128 && i < i4) {
                        array[i] = (byte) charAt4;
                        i++;
                    } else if (charAt4 < 2048 && i <= i4 - 2) {
                        int i6 = i + 1;
                        array[i] = (byte) ((charAt4 >>> 6) | 960);
                        i += 2;
                        array[i6] = (byte) ((charAt4 & '?') | 128);
                    } else {
                        if ((charAt4 >= 55296 && c >= charAt4) || i > i4 - 3) {
                            if (i > i4 - 4) {
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Failed writing ");
                                sb.append(charAt4);
                                sb.append(" at index ");
                                sb.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb.toString());
                            }
                            int i7 = i2 + 1;
                            if (i7 != charSequence.length()) {
                                char charAt5 = charSequence.charAt(i7);
                                if (Character.isSurrogatePair(charAt4, charAt5)) {
                                    int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                    array[i] = (byte) ((codePoint2 >>> 18) | ds7.O3);
                                    array[i + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i8 = i + 3;
                                    array[i + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i += 4;
                                    array[i8] = (byte) ((codePoint2 & 63) | 128);
                                    i2 = i7;
                                } else {
                                    i2 = i7;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder(39);
                            sb2.append("Unpaired surrogate at index ");
                            sb2.append(i2 - 1);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        array[i] = (byte) ((charAt4 >>> '\f') | 480);
                        int i9 = i + 2;
                        array[i + 1] = (byte) (((charAt4 >>> 6) & 63) | 128);
                        i += 3;
                        array[i9] = (byte) ((charAt4 & '?') | 128);
                    }
                    i2++;
                    c = 57343;
                }
            }
            byteBuffer.position(i - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int u(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int v(int i) {
        return w(i << 3);
    }

    public static int w(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    @Override // ofa
    public final void a(hea heaVar, int i) {
        ii6 ii6Var = ipd.i;
        ii6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        ipd ipdVar = (ipd) this.b;
        byte b = ipdVar.e;
        if (b != 0) {
            if (ipdVar.h != null) {
                ii6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), ipdVar.h);
                Iterator it = new HashSet(ipdVar.b).iterator();
                while (it.hasNext()) {
                    fye fyeVar = (fye) it.next();
                    byte b2 = ipdVar.e;
                    switch (fyeVar.a) {
                        case 0:
                            l3f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            l3f l3fVar = (l3f) fyeVar.b;
                            l3fVar.c();
                            eff b3 = l3fVar.c.b(l3fVar.g);
                            tef m = uef.m(b3.d());
                            m.c();
                            uef.v((uef) m.b, b2);
                            b3.e((uef) m.a());
                            l3fVar.a.a((gff) b3.a(), ds7.G3);
                            l3fVar.i = false;
                            l3fVar.g = null;
                            break;
                    }
                }
            } else {
                ii6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            ii6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (ipdVar.e == 2) {
            return;
        }
        ipdVar.c();
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 0:
                zed zedVar = (zed) this.b;
                yed yedVar = new yed((TaskCompletionSource) obj2);
                ufd ufdVar = (ufd) ((afd) obj).k();
                String str = zedVar.l;
                Parcel e = ufdVar.e();
                int i = ffd.a;
                e.writeStrongBinder(yedVar);
                e.writeString(str);
                ufdVar.f(e, 2);
                return;
            case 1:
                kx5 kx5Var = (kx5) this.b;
                ehd ehdVar = (ehd) obj;
                ehdVar.getClass();
                vgd vgdVar = new vgd((TaskCompletionSource) obj2, b);
                try {
                    dof dofVar = (dof) ehdVar.k();
                    Bundle B = ehdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = jsd.a;
                    obtain.writeInt(1);
                    kx5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vgdVar);
                    try {
                        dofVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    p6f.a(Status.h, Boolean.FALSE, vgdVar.c);
                    return;
                }
            case 2:
                ssf ssfVar = (ssf) obj;
                hid hidVar = (hid) ssfVar.k();
                dqd dqdVar = ((kqd) this.b).l;
                Parcel R = hidVar.R();
                srd.d(R, dqdVar);
                hidVar.W(R, 18);
                hid hidVar2 = (hid) ssfVar.k();
                hidVar2.W(hidVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                j3f j3fVar = new j3f((TaskCompletionSource) obj2, b);
                xid xidVar = (xid) ((mgf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = xidVar.R();
                srd.d(R2, j3fVar);
                R2.writeStringArray(strArr);
                xidVar.W(R2, 6);
                return;
        }
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void b(hea heaVar) {
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void c(hea heaVar, int i) {
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void d(hea heaVar) {
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void f(hea heaVar, boolean z) {
    }

    @Override // hgd
    public final void g(Bitmap bitmap) {
        ii6 ii6Var = rrf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) my6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((rrf) this.b).e(0, bitmap2);
    }

    @Override // r9
    public final void h(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = gsd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            gsd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void i(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        r(i, 2);
        try {
            int w = w(str.length());
            if (w != w(str.length() * 3)) {
                p(e(str));
                s(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < w) {
                throw new nm2(position + w, byteBuffer.limit());
            }
            byteBuffer.position(position + w);
            s(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            p((position2 - position) - w);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            nm2 nm2Var = new nm2(byteBuffer.position(), byteBuffer.limit());
            nm2Var.initCause(e);
            throw nm2Var;
        }
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void j(hea heaVar, int i) {
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void k(hea heaVar, int i) {
    }

    public final void l(int i, byte[] bArr) {
        r(i, 2);
        p(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new nm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    @Override // ofa
    public final /* bridge */ /* synthetic */ void m(hea heaVar, String str) {
    }

    public final void n(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new nm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    @Override // ofa
    public final void o(hea heaVar, String str) {
        gx6 gx6Var;
        ii6 ii6Var = ipd.i;
        ipd ipdVar = (ipd) this.b;
        byte b = 1;
        ii6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(ipdVar.e));
        if (ipdVar.a.E && ipdVar.e == 2) {
            if (ipdVar.h == null) {
                ii6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ef9 a = ipdVar.a();
                if (a == null) {
                    ii6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ii6Var.b("resume SessionState to current session", new Object[0]);
                    tfa tfaVar = ipdVar.h;
                    if (tfaVar != null && (gx6Var = tfaVar.a) != null) {
                        ef9.k.b("resume SessionState", new Object[0]);
                        u2f.e("Must be called from the main thread.");
                        if (a.w()) {
                            ef9.x(new zkd(a, gx6Var, b));
                        } else {
                            ef9.t();
                        }
                    }
                }
            }
        }
        ipdVar.c();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        me1.h((me1) ((bhd) this.b).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        qgf qgfVar;
        scf b;
        ie1 ie1Var = (ie1) this.b;
        Bundle bundle = (Bundle) obj;
        if (ohe.j) {
            Context context = ie1Var.a;
            id4 id4Var = ie1Var.f;
            ohe oheVar = new ohe(context, id4Var, ie1Var.c, ie1Var.j, ie1Var.g);
            int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (!z) {
                    return;
                }
                i = 0;
                z = true;
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String o = ig4.o(packageName, ".client_cast_analytics_data");
            oheVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            fbc.b(context);
            oheVar.g = fbc.a().c(o61.e).a("CAST_SENDER_SDK", new q54("proto"), wgf.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                oheVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                spb b2 = tpb.b();
                b2.a = new wed(id4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new ab4[]{vpd.c};
                b2.b = false;
                b2.d = (char) 8426;
                id4Var.e(0, b2.a()).addOnSuccessListener(new prf(oheVar, packageName, i, sharedPreferences));
            }
            if (z) {
                u2f.h(sharedPreferences);
                ii6 ii6Var = qgf.i;
                synchronized (qgf.class) {
                    qgfVar = qgf.k;
                    if (qgfVar == null) {
                        qgfVar = new qgf(sharedPreferences, oheVar, packageName);
                        qgf.k = qgfVar;
                    }
                }
                String str = qgfVar.c;
                SharedPreferences sharedPreferences2 = qgfVar.b;
                HashSet hashSet = qgfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = qgfVar.g;
                hashSet2.clear();
                qgfVar.h = 0L;
                String str2 = qgf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    qgfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                scf b3 = qgf.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = qgf.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    qgfVar.c(hashSet3);
                    qgfVar.e.post(qgfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    qgfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                qgf.a(scf.h);
            }
        }
    }

    public final void p(int i) {
        while ((i & (-128)) != 0) {
            n((i & ds7.K1) | 128);
            i >>>= 7;
        }
        n(i);
    }

    public final void r(int i, int i2) {
        p((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            n((((int) j) & ds7.K1) | 128);
            j >>>= 7;
        }
        n((int) j);
    }

    public /* synthetic */ wed(id4 id4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    public /* synthetic */ wed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
