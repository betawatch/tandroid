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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class vcc {
    public static final o7f a;
    public static final ql6 b;

    static {
        d7f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new adc();
        } else if (i >= 28) {
            a = new zcc();
        } else if (i >= 26) {
            a = new ycc();
        } else {
            if (i >= 24) {
                if (xcc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new xcc();
                }
            }
            a = new wcc();
        }
        b = new ql6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, bq4 bq4Var, Resources resources, int i, String str, int i2, int i3, hq hqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 21;
        if (bq4Var instanceof eq4) {
            eq4 eq4Var = (eq4) bq4Var;
            String str2 = eq4Var.e;
            a2 = null;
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
                new Handler(Looper.getMainLooper()).post(new f49(hqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = eq4Var.d == 0;
            int i4 = eq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            ic9 ic9Var = new ic9((byte) 20);
            ic9Var.b = hqVar;
            up4 up4Var = eq4Var.b;
            up4 up4Var2 = eq4Var.a;
            if (up4Var != null) {
                Object[] objArr3 = {up4Var2, up4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {up4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            kj0 kj0Var = new kj0(handler, (byte) 3);
            u07 u07Var = new u07(ic9Var, kj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = aq4.a(i3, unmodifiableList);
                typeface2 = (Typeface) aq4.a.a(a3);
                if (typeface2 != null) {
                    kj0Var.execute(new dwd(ic9Var, typeface2, b4));
                } else {
                    yp4 yp4Var = new yp4((Object) u07Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (aq4.c) {
                        uqa uqaVar = aq4.d;
                        ArrayList arrayList3 = (ArrayList) uqaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(yp4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(yp4Var);
                            uqaVar.put(a3, arrayList4);
                            xp4 xp4Var = new xp4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = aq4.b;
                            yp4 yp4Var2 = new yp4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            jz1 jz1Var = new jz1();
                            jz1Var.b = xp4Var;
                            jz1Var.c = yp4Var2;
                            jz1Var.d = handler2;
                            threadPoolExecutor.execute(jz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ue6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                up4 up4Var3 = (up4) unmodifiableList.get(0);
                ql6 ql6Var = aq4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{up4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = aq4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) aq4.a.a(a4);
                if (typeface2 != null) {
                    kj0Var.execute(new dwd(ic9Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {up4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    zp4 b5 = aq4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    u07Var.O(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    zp4 zp4Var = (zp4) aq4.b.submit(new xp4(a4, context, up4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    u07Var.O(zp4Var);
                                    a2 = zp4Var.a;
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
                        ((kj0) u07Var.c).execute(new rv((ic9) u07Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (cq4) bq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new f49(hqVar, a2, b2));
            } else {
                hqVar.e();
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
