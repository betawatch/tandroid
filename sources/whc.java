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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class whc {
    public static final gdf a;
    public static final dp6 b;

    static {
        wcf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new bic();
        } else if (i >= 28) {
            a = new aic();
        } else if (i >= 26) {
            a = new zhc();
        } else {
            if (i >= 24) {
                if (yhc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new yhc();
                }
            }
            a = new xhc();
        }
        b = new dp6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r2.equals(r7) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, yr4 yr4Var, Resources resources, int i, String str, int i2, int i3, ir irVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        byte b2 = 11;
        if (yr4Var instanceof bs4) {
            bs4 bs4Var = (bs4) yr4Var;
            String str2 = bs4Var.e;
            Typeface typeface2 = null;
            boolean z = false;
            Object[] objArr = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                new Handler(Looper.getMainLooper()).post(new dk9(irVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = bs4Var.d == 0;
            int i4 = bs4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            zz8 zz8Var = new zz8((byte) 21);
            zz8Var.b = irVar;
            rr4 rr4Var = bs4Var.b;
            rr4 rr4Var2 = bs4Var.a;
            if (rr4Var != null) {
                Object[] objArr3 = {rr4Var2, rr4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {rr4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            jk0 jk0Var = new jk0(handler, (byte) 3);
            u37 u37Var = new u37(zz8Var, jk0Var, z, b2);
            if (objArr2 != true) {
                String a3 = xr4.a(i3, unmodifiableList);
                Typeface typeface3 = (Typeface) xr4.a.a(a3);
                if (typeface3 != null) {
                    jk0Var.execute(new l1e(zz8Var, typeface3, b4));
                    typeface2 = typeface3;
                } else {
                    vr4 vr4Var = new vr4((Object) u37Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (xr4.c) {
                        lva lvaVar = xr4.d;
                        ArrayList arrayList3 = (ArrayList) lvaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(vr4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(vr4Var);
                            lvaVar.put(a3, arrayList4);
                            ur4 ur4Var = new ur4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = xr4.b;
                            vr4 vr4Var2 = new vr4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            b02 b02Var = new b02();
                            b02Var.b = ur4Var;
                            b02Var.c = vr4Var2;
                            b02Var.d = handler2;
                            threadPoolExecutor.execute(b02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    gi6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                rr4 rr4Var3 = (rr4) unmodifiableList.get(0);
                dp6 dp6Var = xr4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{rr4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = xr4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                Typeface typeface4 = (Typeface) xr4.a.a(a4);
                if (typeface4 != null) {
                    jk0Var.execute(new l1e(zz8Var, typeface4, b4));
                    typeface2 = typeface4;
                } else if (i4 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = new Object[]{rr4Var3}[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    wr4 b5 = xr4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    u37Var.M(b5);
                    typeface2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    wr4 wr4Var = (wr4) xr4.b.submit(new ur4(a4, context, rr4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    u37Var.M(wr4Var);
                                    typeface2 = wr4Var.a;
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
                        ((jk0) u37Var.c).execute(new pw((zz8) u37Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (zr4) yr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new dk9(irVar, a2, b2));
            } else {
                irVar.e();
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
