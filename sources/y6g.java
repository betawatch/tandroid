// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import android.webkit.WebView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y6g implements WebMessageListenerBoundaryInterface, fe9, uda, u9, OnSuccessListener, tig, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public y6g(int i, byte[] bArr) {
        this.a = (byte) 8;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int b(CharSequence charSequence) {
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

    public static int g(int i, String str) {
        int m = m(i);
        int b = b(str);
        return n(b) + b + m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void j(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            scg.c(39, i2 - 1, "Unpaired surrogate at index ");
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
                                    array[i] = (byte) ((codePoint2 >>> 18) | 240);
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

    public static int l(long j) {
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

    public static int m(int i) {
        return n(i << 3);
    }

    public static int n(int i) {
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

    @Override // uda
    public final /* bridge */ /* synthetic */ void E(tca tcaVar, boolean z) {
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void V(tca tcaVar, int i) {
    }

    @Override // tig
    public final void a(Bitmap bitmap) {
        ii6 ii6Var = pti.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int e = (int) zo6.e(f, 9.0f, 16.0f, 0.5f);
            float f2 = (e - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, e, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((pti) this.b).e(0, bitmap2);
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vgg vggVar = (vgg) ((dhg) obj).k();
                fre freVar = (fre) this.b;
                Parcel c = vggVar.c();
                yfg.b(c, freVar);
                try {
                    vggVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 3:
                lhg lhgVar = (lhg) this.b;
                khg khgVar = new khg((TaskCompletionSource) obj2);
                gig gigVar = (gig) ((mhg) obj).k();
                String str = lhgVar.l;
                Parcel e = gigVar.e();
                int i = rhg.a;
                e.writeStrongBinder(khgVar);
                e.writeString(str);
                gigVar.f(e, 2);
                return;
            case 4:
                dx5 dx5Var = (dx5) this.b;
                pjg pjgVar = (pjg) obj;
                pjgVar.getClass();
                gjg gjgVar = new gjg((TaskCompletionSource) obj2, b);
                try {
                    bqi bqiVar = (bqi) pjgVar.k();
                    Bundle B = pjgVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = pug.a;
                    obtain.writeInt(1);
                    dx5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gjgVar);
                    try {
                        bqiVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    jci.a(Status.h, Boolean.FALSE, gjgVar.c);
                    return;
                }
            default:
                qui quiVar = (qui) obj;
                pkg pkgVar = (pkg) quiVar.k();
                isg isgVar = ((psg) this.b).l;
                Parcel R = pkgVar.R();
                ytg.d(R, isgVar);
                pkgVar.W(R, 18);
                pkg pkgVar2 = (pkg) quiVar.k();
                pkgVar2.W(pkgVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    public final void c(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        i(i, 2);
        try {
            int n = n(str.length());
            if (n != n(str.length() * 3)) {
                f(b(str));
                j(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < n) {
                throw new el2(position + n, byteBuffer.limit());
            }
            byteBuffer.position(position + n);
            j(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            f((position2 - position) - n);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            el2 el2Var = new el2(byteBuffer.position(), byteBuffer.limit());
            el2Var.initCause(e);
            throw el2Var;
        }
    }

    public final void d(int i, byte[] bArr) {
        i(i, 2);
        f(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new el2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    public final void e(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new el2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    public final void f(int i) {
        while ((i & (-128)) != 0) {
            e((i & ws7.K1) | 128);
            i >>>= 7;
        }
        e(i);
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void g0(tca tcaVar, int i) {
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // uda
    public final void h(tca tcaVar, int i) {
        ii6 ii6Var = nrg.i;
        ii6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        nrg nrgVar = (nrg) this.b;
        byte b = nrgVar.e;
        if (b != 0) {
            if (nrgVar.h != null) {
                ii6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), nrgVar.h);
                Iterator it = new HashSet(nrgVar.b).iterator();
                while (it.hasNext()) {
                    h0i h0iVar = (h0i) it.next();
                    byte b2 = nrgVar.e;
                    switch (h0iVar.a) {
                        case 0:
                            n5i.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            n5i n5iVar = (n5i) h0iVar.b;
                            n5iVar.c();
                            ehi b3 = n5iVar.c.b(n5iVar.g);
                            sgi m = tgi.m(b3.d());
                            m.c();
                            tgi.v((tgi) m.b, b2);
                            b3.e((tgi) m.a());
                            n5iVar.a.a((ghi) b3.a(), ws7.H3);
                            n5iVar.i = false;
                            n5iVar.g = null;
                            break;
                    }
                }
            } else {
                ii6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            ii6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (nrgVar.e == 2) {
            return;
        }
        nrgVar.c();
    }

    public final void i(int i, int i2) {
        f((i << 3) | i2);
    }

    public final void k(long j) {
        while (((-128) & j) != 0) {
            e((((int) j) & ws7.K1) | 128);
            j >>>= 7;
        }
        e((int) j);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        oe1.h((oe1) ((mjg) this.b).c, "launchApplication", task);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        yy yyVar;
        yy yyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) uz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        w6b[] w6bVarArr = new w6b[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            w6b w6bVar = new w6b((byte) 9);
            w6bVar.b = (WebMessagePortBoundaryInterface) uz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            w6bVarArr[i] = w6bVar;
        }
        if (i8g.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) uz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                yyVar = new yy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    yyVar2 = null;
                    if (yyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) uz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((e8g) this.b).k(webView, yyVar2, uri, z, (vy5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new ul(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                yyVar = new yy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            yyVar = new yy(webMessageBoundaryInterface.getData());
        }
        yyVar2 = yyVar;
        if (yyVar2 == null) {
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        qii qiiVar;
        sei b;
        ke1 ke1Var = (ke1) this.b;
        Bundle bundle = (Bundle) obj;
        if (rjh.j) {
            Context context = ke1Var.a;
            fd4 fd4Var = ke1Var.f;
            rjh rjhVar = new rjh(context, fd4Var, ke1Var.c, ke1Var.j, ke1Var.g);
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
            String r = of4.r(packageName, ".client_cast_analytics_data");
            rjhVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            ocf.b(context);
            rjhVar.g = ocf.a().c(y61.e).a("CAST_SENDER_SDK", new y44("proto"), hsi.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                rjhVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(r, 0);
            if (i != 0) {
                wqe b2 = xqe.b();
                b2.a = new nxf(fd4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new sa4[]{lsg.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = fd4Var.e(0, b2.a());
                nti ntiVar = new nti();
                ntiVar.b = rjhVar;
                ntiVar.c = packageName;
                ntiVar.a = i;
                ntiVar.d = sharedPreferences;
                e.addOnSuccessListener(ntiVar);
            }
            if (z) {
                z6i.h(sharedPreferences);
                ii6 ii6Var = qii.i;
                synchronized (qii.class) {
                    qiiVar = qii.k;
                    if (qiiVar == null) {
                        qiiVar = new qii(sharedPreferences, rjhVar, packageName);
                        qii.k = qiiVar;
                    }
                }
                String str = qiiVar.c;
                SharedPreferences sharedPreferences2 = qiiVar.b;
                HashSet hashSet = qiiVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = qiiVar.g;
                hashSet2.clear();
                qiiVar.h = 0L;
                String str2 = qii.j;
                if (str2.equals(string) && str.equals(string2)) {
                    qiiVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                sei b3 = qii.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = qii.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    qiiVar.c(hashSet3);
                    qiiVar.e.post(qiiVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    qiiVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                qii.a(sei.h);
            }
        }
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void r(tca tcaVar) {
    }

    @Override // u9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = mug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            mug.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void x(tca tcaVar, int i) {
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void y(tca tcaVar) {
    }

    @Override // uda
    public final /* bridge */ /* synthetic */ void y0(tca tcaVar, String str) {
    }

    @Override // uda
    public final void z0(tca tcaVar, String str) {
        bx6 bx6Var;
        ii6 ii6Var = nrg.i;
        nrg nrgVar = (nrg) this.b;
        byte b = 1;
        ii6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(nrgVar.e));
        if (nrgVar.a.H && nrgVar.e == 2) {
            if (nrgVar.h == null) {
                ii6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ie9 a = nrgVar.a();
                if (a == null) {
                    ii6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ii6Var.b("resume SessionState to current session", new Object[0]);
                    zda zdaVar = nrgVar.h;
                    if (zdaVar != null && (bx6Var = zdaVar.a) != null) {
                        ie9.k.b("resume SessionState", new Object[0]);
                        z6i.e("Must be called from the main thread.");
                        if (a.w()) {
                            ie9.x(new gng(a, bx6Var, b));
                        } else {
                            ie9.t();
                        }
                    }
                }
            }
        }
        nrgVar.c();
    }

    public /* synthetic */ y6g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
