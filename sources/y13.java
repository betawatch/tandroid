// default package

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ms5 b;
    public final ps c;
    public final jf4 d;
    public final wd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        mq1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        mq1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public y13(Context context, ms5 ms5Var, ps psVar, jf4 jf4Var, wd1 wd1Var) {
        this.a = context;
        this.b = ms5Var;
        this.c = psVar;
        this.d = jf4Var;
        this.e = wd1Var;
    }

    public static ab0 c(fha fhaVar, int i) {
        String str = (String) fhaVar.c;
        String str2 = (String) fhaVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fhaVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        fha fhaVar2 = (fha) fhaVar.e;
        if (i >= 8) {
            fha fhaVar3 = fhaVar2;
            while (fhaVar3 != null) {
                fhaVar3 = (fha) fhaVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            i1g.h("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        ab0 c = (fhaVar2 == null || i3 != 0) ? null : c(fhaVar2, i + 1);
        if (b == 1) {
            return new ab0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        vce.b(du2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            db0 db0Var = new db0();
            db0Var.e = i;
            db0Var.f = (byte) (db0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            db0Var.a = max;
            byte b = (byte) (db0Var.f | 1);
            db0Var.b = str;
            db0Var.c = fileName;
            db0Var.d = j;
            db0Var.f = (byte) (b | 2);
            arrayList.add(db0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static bb0 e() {
        return new bb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ps psVar = this.c;
        String str = psVar.e;
        if (str == null) {
            i1g.h("Null name");
            return null;
        }
        String str2 = psVar.b;
        if (b == 3) {
            return Collections.singletonList(new za0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        vce.b(du2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hb0 b(int i) {
        boolean z;
        Float f2;
        long j;
        Intent registerReceiver;
        int intExtra;
        int intExtra2;
        Context context = this.a;
        boolean z2 = false;
        try {
            registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (IllegalStateException e) {
            e = e;
            z = false;
        }
        if (registerReceiver != null) {
            int intExtra3 = registerReceiver.getIntExtra("status", -1);
            z = intExtra3 != -1 && (intExtra3 == 2 || intExtra3 == 5);
            try {
                intExtra = registerReceiver.getIntExtra("level", -1);
                intExtra2 = registerReceiver.getIntExtra("scale", -1);
            } catch (IllegalStateException e2) {
                e = e2;
                Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                f2 = null;
                if (f2 != null) {
                }
                if (z) {
                }
                if (!ep2.h()) {
                }
                long a = ep2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                gb0 gb0Var = new gb0();
                gb0Var.a = r5;
                gb0Var.b = r0;
                byte b = (byte) (gb0Var.g | 1);
                gb0Var.c = z2;
                gb0Var.d = i;
                gb0Var.e = j;
                gb0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                gb0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return gb0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!ep2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = ep2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                gb0 gb0Var2 = new gb0();
                gb0Var2.a = valueOf;
                gb0Var2.b = i2;
                byte b2 = (byte) (gb0Var2.g | 1);
                gb0Var2.c = z2;
                gb0Var2.d = i;
                gb0Var2.e = j;
                gb0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                gb0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return gb0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!ep2.h()) {
            z2 = true;
        }
        long a22 = ep2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        gb0 gb0Var22 = new gb0();
        gb0Var22.a = valueOf;
        gb0Var22.b = i2;
        byte b22 = (byte) (gb0Var22.g | 1);
        gb0Var22.c = z2;
        gb0Var22.d = i;
        gb0Var22.e = j;
        gb0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        gb0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return gb0Var22.a();
    }
}
