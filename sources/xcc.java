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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class xcc {
    public static final p7f a;
    public static final pl6 b;

    static {
        e7f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new cdc();
        } else if (i >= 28) {
            a = new bdc();
        } else if (i >= 26) {
            a = new adc();
        } else {
            if (i >= 24) {
                if (zcc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new zcc();
                }
            }
            a = new ycc();
        }
        b = new pl6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, aq4 aq4Var, Resources resources, int i, String str, int i2, int i3, hq hqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 22;
        if (aq4Var instanceof dq4) {
            dq4 dq4Var = (dq4) aq4Var;
            String str2 = dq4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new b49(hqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = dq4Var.d == 0;
            int i4 = dq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            jc9 jc9Var = new jc9((byte) 20);
            jc9Var.b = hqVar;
            tp4 tp4Var = dq4Var.b;
            tp4 tp4Var2 = dq4Var.a;
            if (tp4Var != null) {
                Object[] objArr3 = {tp4Var2, tp4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {tp4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            kj0 kj0Var = new kj0(handler, (byte) 3);
            t07 t07Var = new t07(jc9Var, kj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = zp4.a(i3, unmodifiableList);
                typeface2 = (Typeface) zp4.a.a(a3);
                if (typeface2 != null) {
                    kj0Var.execute(new ewd(jc9Var, typeface2, b4));
                } else {
                    xp4 xp4Var = new xp4((Object) t07Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (zp4.c) {
                        vqa vqaVar = zp4.d;
                        ArrayList arrayList3 = (ArrayList) vqaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(xp4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(xp4Var);
                            vqaVar.put(a3, arrayList4);
                            wp4 wp4Var = new wp4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = zp4.b;
                            xp4 xp4Var2 = new xp4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            jz1 jz1Var = new jz1();
                            jz1Var.b = wp4Var;
                            jz1Var.c = xp4Var2;
                            jz1Var.d = handler2;
                            threadPoolExecutor.execute(jz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    te6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                tp4 tp4Var3 = (tp4) unmodifiableList.get(0);
                pl6 pl6Var = zp4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{tp4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = zp4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) zp4.a.a(a4);
                if (typeface2 != null) {
                    kj0Var.execute(new ewd(jc9Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {tp4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    yp4 b5 = zp4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    t07Var.O(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    yp4 yp4Var = (yp4) zp4.b.submit(new wp4(a4, context, tp4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    t07Var.O(yp4Var);
                                    a2 = yp4Var.a;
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
                        ((kj0) t07Var.c).execute(new rv((jc9) t07Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (bq4) aq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new b49(hqVar, a2, b2));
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
