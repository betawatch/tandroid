// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xsc {
    public static final rqf a;
    public static final wv6 b;

    static {
        iqf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new ctc();
        } else if (i >= 28) {
            a = new btc();
        } else if (i >= 26) {
            a = new atc();
        } else {
            if (i >= 24) {
                if (zsc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new zsc();
                }
            }
            a = new ysc();
        }
        b = new wv6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, zw4 zw4Var, Resources resources, int i, String str, int i2, int i3, js jsVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 28;
        if (zw4Var instanceof cx4) {
            cx4 cx4Var = (cx4) zw4Var;
            String str2 = cx4Var.e;
            a2 = null;
            byte b3 = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                new Handler(Looper.getMainLooper()).post(new bh9(jsVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = cx4Var.d == 0;
            int i4 = cx4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            zp8 zp8Var = new zp8((byte) 28);
            zp8Var.b = jsVar;
            sw4 sw4Var = cx4Var.b;
            sw4 sw4Var2 = cx4Var.a;
            if (sw4Var != null) {
                Object[] objArr = {sw4Var2, sw4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {sw4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            ul0 ul0Var = new ul0(handler, (byte) 3);
            ab7 ab7Var = new ab7((Object) zp8Var, (Object) ul0Var, (byte) 12);
            if (!z) {
                String a3 = yw4.a(i3, unmodifiableList);
                typeface2 = (Typeface) yw4.a.a(a3);
                if (typeface2 != null) {
                    ul0Var.execute(new mee(zp8Var, typeface2, b5));
                } else {
                    ww4 ww4Var = new ww4(ab7Var, b3);
                    synchronized (yw4.c) {
                        f5b f5bVar = yw4.d;
                        ArrayList arrayList3 = (ArrayList) f5bVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(ww4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ww4Var);
                            f5bVar.put(a3, arrayList4);
                            vw4 vw4Var = new vw4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = yw4.b;
                            ww4 ww4Var2 = new ww4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            x12 x12Var = new x12();
                            x12Var.b = vw4Var;
                            x12Var.c = ww4Var2;
                            x12Var.d = handler2;
                            threadPoolExecutor.execute(x12Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    wo6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                sw4 sw4Var3 = (sw4) unmodifiableList.get(0);
                wv6 wv6Var = yw4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{sw4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = yw4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) yw4.a.a(a4);
                if (typeface2 != null) {
                    ul0Var.execute(new mee(zp8Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {sw4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    xw4 b6 = yw4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    ab7Var.J(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    xw4 xw4Var = (xw4) yw4.b.submit(new vw4(a4, context, sw4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    ab7Var.J(xw4Var);
                                    a2 = xw4Var.a;
                                } catch (ExecutionException e) {
                                    throw new RuntimeException(e);
                                }
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        }
                    } catch (InterruptedException unused2) {
                        ((ul0) ab7Var.c).execute(new rx((zp8) ab7Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (ax4) zw4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new bh9(jsVar, a2, b2));
            } else {
                jsVar.f();
            }
        }
        if (a2 != null) {
            b.b(b(resources, i, str, i2, i3), a2);
        }
        return a2;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
