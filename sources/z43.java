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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z43 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final gy5 b;
    public final et c;
    public final at4 d;
    public final jf1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        bs1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        bs1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public z43(Context context, gy5 gy5Var, et etVar, at4 at4Var, jf1 jf1Var) {
        this.a = context;
        this.b = gy5Var;
        this.c = etVar;
        this.d = at4Var;
        this.e = jf1Var;
    }

    public static sb0 c(fld fldVar, int i) {
        String str = (String) fldVar.c;
        String str2 = (String) fldVar.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fldVar.d;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        fld fldVar2 = (fld) fldVar.e;
        if (i >= 8) {
            fld fldVar3 = fldVar2;
            while (fldVar3 != null) {
                fldVar3 = (fld) fldVar3.e;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            pod.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        sb0 c = (fldVar2 == null || i3 != 0) ? null : c(fldVar2, i + 1);
        if (b == 1) {
            return new sb0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            vb0 vb0Var = new vb0();
            vb0Var.e = i;
            vb0Var.f = (byte) (vb0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            vb0Var.a = max;
            byte b = (byte) (vb0Var.f | 1);
            vb0Var.b = str;
            vb0Var.c = fileName;
            vb0Var.d = j;
            vb0Var.f = (byte) (b | 2);
            arrayList.add(vb0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static tb0 e() {
        return new tb0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        et etVar = this.c;
        String str = etVar.e;
        if (str == null) {
            pod.j("Null name");
            return null;
        }
        String str2 = etVar.b;
        if (b == 3) {
            return Collections.singletonList(new rb0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zb0 b(int i) {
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
                if (!zr2.h()) {
                }
                long a = zr2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                yb0 yb0Var = new yb0();
                yb0Var.a = r5;
                yb0Var.b = r0;
                byte b = (byte) (yb0Var.g | 1);
                yb0Var.c = z2;
                yb0Var.d = i;
                yb0Var.e = j;
                yb0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                yb0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return yb0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!zr2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = zr2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                yb0 yb0Var2 = new yb0();
                yb0Var2.a = valueOf;
                yb0Var2.b = i2;
                byte b2 = (byte) (yb0Var2.g | 1);
                yb0Var2.c = z2;
                yb0Var2.d = i;
                yb0Var2.e = j;
                yb0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                yb0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return yb0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!zr2.h()) {
            z2 = true;
        }
        long a22 = zr2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        yb0 yb0Var22 = new yb0();
        yb0Var22.a = valueOf;
        yb0Var22.b = i2;
        byte b22 = (byte) (yb0Var22.g | 1);
        yb0Var22.c = z2;
        yb0Var22.d = i;
        yb0Var22.e = j;
        yb0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        yb0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return yb0Var22.a();
    }
}
