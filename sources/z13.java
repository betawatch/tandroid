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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final sp5 b;
    public final pr c;
    public final dm4 d;
    public final gd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        cq1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        cq1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public z13(Context context, sp5 sp5Var, pr prVar, dm4 dm4Var, gd1 gd1Var) {
        this.a = context;
        this.b = sp5Var;
        this.c = prVar;
        this.d = dm4Var;
        this.e = gd1Var;
    }

    public static v90 c(gea geaVar, int i) {
        String str = (String) geaVar.b;
        String str2 = (String) geaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) geaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        gea geaVar2 = (gea) geaVar.d;
        if (i >= 8) {
            gea geaVar3 = geaVar2;
            while (geaVar3 != null) {
                geaVar3 = (gea) geaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            g7d.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        v90 c = (geaVar2 == null || i3 != 0) ? null : c(geaVar2, i + 1);
        if (b == 1) {
            return new v90(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            y90 y90Var = new y90();
            y90Var.e = i;
            y90Var.f = (byte) (y90Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            y90Var.a = max;
            byte b = (byte) (y90Var.f | 1);
            y90Var.b = str;
            y90Var.c = fileName;
            y90Var.d = j;
            y90Var.f = (byte) (b | 2);
            arrayList.add(y90Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static w90 e() {
        return new w90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        pr prVar = this.c;
        String str = prVar.e;
        if (str == null) {
            g7d.j("Null name");
            return null;
        }
        String str2 = prVar.b;
        if (b == 3) {
            return Collections.singletonList(new u90(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ca0 b(int i) {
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
                if (!yo2.h()) {
                }
                long a = yo2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ba0 ba0Var = new ba0();
                ba0Var.a = r5;
                ba0Var.b = r0;
                byte b = (byte) (ba0Var.g | 1);
                ba0Var.c = z2;
                ba0Var.d = i;
                ba0Var.e = j;
                ba0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ba0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ba0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!yo2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = yo2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ba0 ba0Var2 = new ba0();
                ba0Var2.a = valueOf;
                ba0Var2.b = i2;
                byte b2 = (byte) (ba0Var2.g | 1);
                ba0Var2.c = z2;
                ba0Var2.d = i;
                ba0Var2.e = j;
                ba0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ba0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ba0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!yo2.h()) {
            z2 = true;
        }
        long a22 = yo2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ba0 ba0Var22 = new ba0();
        ba0Var22.a = valueOf;
        ba0Var22.b = i2;
        byte b22 = (byte) (ba0Var22.g | 1);
        ba0Var22.c = z2;
        ba0Var22.d = i;
        ba0Var22.e = j;
        ba0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ba0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ba0Var22.a();
    }
}
