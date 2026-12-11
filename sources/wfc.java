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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class wfc {
    public static final bbf a;
    public static final fo6 b;

    static {
        qaf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new bgc();
        } else if (i >= 28) {
            a = new agc();
        } else if (i >= 26) {
            a = new zfc();
        } else {
            if (i >= 24) {
                if (yfc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new yfc();
                }
            }
            a = new xfc();
        }
        b = new fo6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, jr4 jr4Var, Resources resources, int i, String str, int i2, int i3, hr hrVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 10;
        if (jr4Var instanceof mr4) {
            mr4 mr4Var = (mr4) jr4Var;
            String str2 = mr4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new yi9(hrVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = mr4Var.d == 0;
            int i4 = mr4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            q79 q79Var = new q79((byte) 22);
            q79Var.b = hrVar;
            cr4 cr4Var = mr4Var.b;
            cr4 cr4Var2 = mr4Var.a;
            if (cr4Var != null) {
                Object[] objArr3 = {cr4Var2, cr4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {cr4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            jk0 jk0Var = new jk0(handler, (byte) 3);
            w27 w27Var = new w27(q79Var, jk0Var, z, (byte) 11);
            if (objArr2 != true) {
                String a3 = ir4.a(i3, unmodifiableList);
                typeface2 = (Typeface) ir4.a.a(a3);
                if (typeface2 != null) {
                    jk0Var.execute(new jzd(q79Var, typeface2, b4));
                } else {
                    gr4 gr4Var = new gr4((Object) w27Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (ir4.c) {
                        aua auaVar = ir4.d;
                        ArrayList arrayList3 = (ArrayList) auaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(gr4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(gr4Var);
                            auaVar.put(a3, arrayList4);
                            fr4 fr4Var = new fr4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = ir4.b;
                            gr4 gr4Var2 = new gr4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            b02 b02Var = new b02();
                            b02Var.b = fr4Var;
                            b02Var.c = gr4Var2;
                            b02Var.d = handler2;
                            threadPoolExecutor.execute(b02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ih6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                cr4 cr4Var3 = (cr4) unmodifiableList.get(0);
                fo6 fo6Var = ir4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{cr4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = ir4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) ir4.a.a(a4);
                if (typeface2 != null) {
                    jk0Var.execute(new jzd(q79Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {cr4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    hr4 b5 = ir4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    w27Var.K(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    hr4 hr4Var = (hr4) ir4.b.submit(new fr4(a4, context, cr4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    w27Var.K(hr4Var);
                                    a2 = hr4Var.a;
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
                        ((jk0) w27Var.c).execute(new ow((q79) w27Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (kr4) jr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new yi9(hrVar, a2, b2));
            } else {
                hrVar.e();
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
