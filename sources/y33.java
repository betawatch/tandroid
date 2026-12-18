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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y33 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final dx5 b;
    public final es c;
    public final lu4 d;
    public final le1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        fr1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        fr1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public y33(Context context, dx5 dx5Var, es esVar, lu4 lu4Var, le1 le1Var) {
        this.a = context;
        this.b = dx5Var;
        this.c = esVar;
        this.d = lu4Var;
        this.e = le1Var;
    }

    public static sa0 c(zjd zjdVar, int i) {
        String str = (String) zjdVar.c;
        String str2 = (String) zjdVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zjdVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        zjd zjdVar2 = (zjd) zjdVar.e;
        if (i >= 8) {
            zjd zjdVar3 = zjdVar2;
            while (zjdVar3 != null) {
                zjdVar3 = (zjd) zjdVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            ild.c("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        sa0 c = (zjdVar2 == null || i3 != 0) ? null : c(zjdVar2, i + 1);
        if (b == 1) {
            return new sa0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            va0 va0Var = new va0();
            va0Var.e = i;
            va0Var.f = (byte) (va0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            va0Var.a = max;
            byte b = (byte) (va0Var.f | 1);
            va0Var.b = str;
            va0Var.c = fileName;
            va0Var.d = j;
            va0Var.f = (byte) (b | 2);
            arrayList.add(va0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static ta0 e() {
        return new ta0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        es esVar = this.c;
        String str = esVar.e;
        if (str == null) {
            ild.c("Null name");
            return null;
        }
        String str2 = esVar.b;
        if (b == 3) {
            return Collections.singletonList(new ra0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final za0 b(int i) {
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
                if (!yq2.h()) {
                }
                long a = yq2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ya0 ya0Var = new ya0();
                ya0Var.a = r5;
                ya0Var.b = r0;
                byte b = (byte) (ya0Var.g | 1);
                ya0Var.c = z2;
                ya0Var.d = i;
                ya0Var.e = j;
                ya0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ya0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ya0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!yq2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = yq2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ya0 ya0Var2 = new ya0();
                ya0Var2.a = valueOf;
                ya0Var2.b = i2;
                byte b2 = (byte) (ya0Var2.g | 1);
                ya0Var2.c = z2;
                ya0Var2.d = i;
                ya0Var2.e = j;
                ya0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ya0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ya0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!yq2.h()) {
            z2 = true;
        }
        long a22 = yq2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ya0 ya0Var22 = new ya0();
        ya0Var22.a = valueOf;
        ya0Var22.b = i2;
        byte b22 = (byte) (ya0Var22.g | 1);
        ya0Var22.c = z2;
        ya0Var22.d = i;
        ya0Var22.e = j;
        ya0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ya0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ya0Var22.a();
    }
}
