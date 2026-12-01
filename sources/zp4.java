// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class zp4 {
    public static final pl6 a = new pl6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final vqa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new rg9());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new vqa(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((tp4) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0016, B:11:0x001a, B:16:0x004a, B:17:0x0050, B:19:0x0056, B:21:0x005c, B:24:0x0069, B:26:0x008a, B:27:0x0093, B:30:0x006e, B:31:0x0071, B:32:0x0072, B:35:0x0085, B:38:0x009a, B:39:0x009d, B:41:0x0027, B:43:0x002f, B:45:0x0032, B:47:0x0036, B:49:0x0042, B:57:0x009e, B:34:0x007f, B:23:0x0063), top: B:2:0x0007, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0016, B:11:0x001a, B:16:0x004a, B:17:0x0050, B:19:0x0056, B:21:0x005c, B:24:0x0069, B:26:0x008a, B:27:0x0093, B:30:0x006e, B:31:0x0071, B:32:0x0072, B:35:0x0085, B:38:0x009a, B:39:0x009d, B:41:0x0027, B:43:0x002f, B:45:0x0032, B:47:0x0036, B:49:0x0042, B:57:0x009e, B:34:0x007f, B:23:0x0063), top: B:2:0x0007, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0016, B:11:0x001a, B:16:0x004a, B:17:0x0050, B:19:0x0056, B:21:0x005c, B:24:0x0069, B:26:0x008a, B:27:0x0093, B:30:0x006e, B:31:0x0071, B:32:0x0072, B:35:0x0085, B:38:0x009a, B:39:0x009d, B:41:0x0027, B:43:0x002f, B:45:0x0032, B:47:0x0036, B:49:0x0042, B:57:0x009e, B:34:0x007f, B:23:0x0063), top: B:2:0x0007, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0016, B:11:0x001a, B:16:0x004a, B:17:0x0050, B:19:0x0056, B:21:0x005c, B:24:0x0069, B:26:0x008a, B:27:0x0093, B:30:0x006e, B:31:0x0071, B:32:0x0072, B:35:0x0085, B:38:0x009a, B:39:0x009d, B:41:0x0027, B:43:0x002f, B:45:0x0032, B:47:0x0036, B:49:0x0042, B:57:0x009e, B:34:0x007f, B:23:0x0063), top: B:2:0x0007, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yp4 b(String str, Context context, List list, int i) {
        yp4 yp4Var;
        int i2;
        Typeface b2;
        pl6 pl6Var = a;
        e7f.a("getFontSync");
        try {
            Typeface typeface = (Typeface) pl6Var.a(str);
            if (typeface != null) {
                yp4Var = new yp4(typeface);
            } else {
                try {
                    eq4 a2 = sp4.a(context, list);
                    List list2 = a2.b;
                    boolean z = a2.c;
                    if (z) {
                        if (z) {
                            i2 = -2;
                            if (i2 != 0) {
                                yp4Var = new yp4(i2);
                            } else if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                                fq4[] fq4VarArr = (fq4[]) list2.get(0);
                                p7f p7fVar = xcc.a;
                                e7f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    b2 = xcc.a.b(context, fq4VarArr, i);
                                    Trace.endSection();
                                    if (b2 == null) {
                                        pl6Var.b(str, b2);
                                        yp4Var = new yp4(b2);
                                    } else {
                                        yp4Var = new yp4(-3);
                                    }
                                } finally {
                                }
                            } else {
                                p7f p7fVar2 = xcc.a;
                                e7f.a("TypefaceCompat.createFromFontInfoWithFallback");
                                try {
                                    b2 = xcc.a.c(context, list2, i);
                                    Trace.endSection();
                                    if (b2 == null) {
                                    }
                                } finally {
                                }
                            }
                        }
                        i2 = -3;
                        if (i2 != 0) {
                        }
                    } else {
                        fq4[] fq4VarArr2 = (fq4[]) list2.get(0);
                        if (fq4VarArr2 == null || fq4VarArr2.length == 0) {
                            i2 = 1;
                        } else {
                            int length = fq4VarArr2.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    i2 = 0;
                                    break;
                                }
                                int i4 = fq4VarArr2[i3].e;
                                if (i4 == 0) {
                                    i3++;
                                } else if (i4 >= 0) {
                                    i2 = i4;
                                }
                            }
                            i2 = -3;
                        }
                        if (i2 != 0) {
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    yp4Var = new yp4(-1);
                }
            }
            return yp4Var;
        } catch (Throwable th) {
            throw th;
        }
    }
}
