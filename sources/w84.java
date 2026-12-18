// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w84 implements z05 {
    public static w84 H;
    public static HashMap I;
    public static final String[] f = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    public static final String[] h = {"goldfish"};
    public static final String[] n = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    public static final String[] r = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    public static final String[] s = {"fstab.andy", "ueventd.andy.rc"};
    public static final String[] w = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc", "/BigNoxGameHD", "/YSLauncher"};
    public static final String[] x = {"/Android/data/com.bluestacks.home", "/Android/data/com.bluestacks.settings"};
    public static final j5[] y;
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;

    static {
        String str = null;
        boolean z = false;
        String str2 = "unknown";
        String str3 = "sdk";
        y = new j5[]{new j5("init.svc.qemud", str, z), new j5("init.svc.qemu-props", str, z), new j5("qemu.hw.mainkeys", str, z), new j5("qemu.sf.fake_camera", str, z), new j5("qemu.sf.lcd_density", str, z), new j5("ro.bootloader", str2, z), new j5("ro.bootmode", str2, z), new j5("ro.hardware", "goldfish", z), new j5("ro.kernel.android.qemud", str, z), new j5("ro.kernel.qemu.gles", str, z), new j5("ro.kernel.qemu", "1", z), new j5("ro.product.device", "generic", z), new j5("ro.product.model", str3, z), new j5("ro.product.name", str3, z), new j5("ro.serialno", null, z)};
    }

    public w84(Context context) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.d = context;
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bignox.app");
        arrayList.add("com.vphone.launcher");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d() {
        boolean z;
        boolean z2 = false;
        if (!Build.BOARD.toLowerCase().contains("nox") && !Build.BOOTLOADER.toLowerCase().contains("nox") && !Build.FINGERPRINT.startsWith("generic")) {
            String str = Build.MODEL;
            if (!str.toLowerCase().contains("google_sdk") && !str.toLowerCase().contains("droid4x") && !str.toLowerCase().contains("emulator") && !str.contains("Android SDK built for x86") && !Build.MANUFACTURER.toLowerCase().contains("genymotion")) {
                String str2 = Build.HARDWARE;
                if (!str2.toLowerCase().contains("goldfish") && !str2.toLowerCase().contains("vbox86") && !str2.toLowerCase().contains("android_x86") && !str2.toLowerCase().contains("nox") && !str2.toLowerCase().contains("ranchu")) {
                    String str3 = Build.PRODUCT;
                    if (!str3.equals("sdk") && !str3.equals("google_sdk") && !str3.equals("sdk_x86") && !str3.equals("vbox86p") && !str3.toLowerCase().contains("nox") && !Build.SERIAL.toLowerCase().contains("nox")) {
                        z = false;
                        if (!z) {
                            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                                z2 = true;
                            }
                            boolean z3 = z | z2;
                            if (!z3) {
                                return z3 | "google_sdk".equals(Build.PRODUCT);
                            }
                        }
                        return true;
                    }
                }
            }
        }
        z = true;
        if (!z) {
        }
        return true;
    }

    public static w84 l(Context context) {
        if (context == null) {
            nn6.k("Context must not be null.");
            return null;
        }
        w84 w84Var = H;
        if (w84Var != null) {
            return w84Var;
        }
        w84 w84Var2 = new w84(context.getApplicationContext());
        H = w84Var2;
        return w84Var2;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        j();
    }

    public final boolean b(int i) {
        SparseArray sparseArray = (SparseArray) this.d;
        boolean z = this.c;
        zw1 zw1Var = (zw1) this.e;
        ArrayList arrayList = zw1Var.P6;
        int i2 = i - zw1Var.G0.N;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return false;
        }
        ug7 ug7Var = (ug7) arrayList.get(i2);
        if (ug7Var.U == ed2.a) {
            return !z ? sparseArray.get(ug7Var.f1(), null) == null : sparseArray.get(ug7Var.f1(), null) != null;
        }
        return false;
    }

    public final boolean c() {
        String str;
        Context context = (Context) this.d;
        ud.b(context, "android.permission.READ_PHONE_STATE");
        if (e(1, f) || e(2, s) || e(3, w) || e(4, x)) {
            return true;
        }
        File[] fileArr = {new File("/proc/tty/drivers"), new File("/proc/cpuinfo")};
        for (int i = 0; i < 2; i++) {
            File file = fileArr[i];
            if (file.exists() && file.canRead()) {
                byte[] bArr = new byte[1024];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (new String(bArr).contains(h[0])) {
                    return true;
                }
            }
        }
        if (e(5, n)) {
            return true;
        }
        if (ud.b(context, "android.permission.INTERNET") == 0) {
            String[] strArr = {"/system/bin/netcfg"};
            StringBuilder sb = new StringBuilder();
            try {
                ProcessBuilder processBuilder = new ProcessBuilder(strArr);
                processBuilder.directory(new File("/system/bin/"));
                processBuilder.redirectErrorStream(true);
                InputStream inputStream = processBuilder.start().getInputStream();
                byte[] bArr2 = new byte[1024];
                while (inputStream.read(bArr2) != -1) {
                    sb.append(new String(bArr2));
                }
                inputStream.close();
            } catch (Exception unused) {
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                for (String str2 : sb2.split("\n")) {
                    if ((str2.contains("wlan0") || str2.contains("tunl0") || str2.contains("eth0")) && str2.contains("10.0.2.15")) {
                        return true;
                    }
                }
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            j5 j5Var = y[i3];
            String str3 = j5Var.a;
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                str = (String) loadClass.getMethod("get", String.class).invoke(loadClass, str3);
            } catch (Exception unused2) {
                str = null;
            }
            String str4 = j5Var.b;
            if (str4 == null && str != null) {
                i2++;
            }
            if (str4 != null && str.contains(str4)) {
                i2++;
            }
        }
        return i2 >= 5 && e(6, r);
    }

    public final boolean e(int i, String[] strArr) {
        File file;
        for (String str : strArr) {
            if (ud.b((Context) this.d, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                file = new File(str);
            } else if ((str.contains("/") && i == 3) || i == 4) {
                file = new File(Environment.getExternalStorageDirectory() + str);
            } else {
                file = new File(str);
            }
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        this.b = true;
        cp4 cp4Var = (cp4) this.d;
        if (cp4Var != null) {
            cp4Var.run();
        }
        sc5 sc5Var = (sc5) this.e;
        if (sc5Var == null || this.c) {
            return;
        }
        sc5Var.run();
    }

    public final void h() {
        if (this.b) {
            this.b = false;
            j();
        }
    }

    public final boolean i() {
        if (this.b) {
            return this.c;
        }
        boolean z = true;
        try {
            this.b = true;
            boolean z2 = this.c;
            if (!z2) {
                z2 = d();
                this.c = z2;
            }
            if (!z2) {
                z2 = c();
                this.c = z2;
            }
            if (!z2) {
                ArrayList arrayList = (ArrayList) this.e;
                if (!arrayList.isEmpty()) {
                    PackageManager packageManager = ((Context) this.d).getPackageManager();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage((String) obj);
                        if (launchIntentForPackage != null && !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) {
                            break;
                        }
                    }
                }
                z = false;
                this.c = z;
                z2 = z;
            }
            if (z2) {
                return z2;
            }
            boolean a = gpd.a();
            this.c = a;
            return a;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void j() {
        boolean z = this.b && ((as4) this.e).run();
        if (z != this.c) {
            this.c = z;
            int i = z ? 1 : -1;
            Window window = (Window) this.d;
            HashMap hashMap = I;
            if (hashMap == null) {
                hashMap = new HashMap();
                I = hashMap;
            }
            Integer num = (Integer) hashMap.get(window);
            int max = Math.max(0, (num == null ? 0 : num.intValue()) + i);
            HashMap hashMap2 = I;
            if (max <= 0) {
                hashMap2.remove(window);
            } else {
                hashMap2.put(window, Integer.valueOf(max));
            }
            if (window != null) {
                HashMap hashMap3 = I;
                if (hashMap3 == null || hashMap3.get(window) == null) {
                    window.clearFlags(TLObject.FLAG_13);
                    cm.i2();
                } else {
                    window.addFlags(TLObject.FLAG_13);
                    cm.i2();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(float f2, float f3, int i, boolean z) {
        co9 N;
        zw1 zw1Var = (zw1) this.e;
        ArrayList arrayList = zw1Var.P6;
        SparseArray[] sparseArrayArr = zw1Var.r6;
        int i2 = i - zw1Var.G0.N;
        if (this.c) {
            z = !z;
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        ug7 ug7Var = (ug7) arrayList.get(i2);
        if (z) {
            if (sparseArrayArr[0].indexOfKey(ug7Var.f1()) >= 0 || sparseArrayArr[1].indexOfKey(ug7Var.f1()) >= 0) {
                return;
            }
        } else if (sparseArrayArr[0].indexOfKey(ug7Var.f1()) < 0 && sparseArrayArr[1].indexOfKey(ug7Var.f1()) < 0) {
            return;
        }
        if (ug7Var.U == ed2.a) {
            if (z) {
                if (sparseArrayArr[1].size() + sparseArrayArr[0].size() >= 100) {
                    this.b = true;
                    N = zw1Var.D0.N(i);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof bf2) {
                            zw1Var.Va(view, f2, f3, false);
                            return;
                        }
                    }
                    zw1Var.J4(ug7Var, false, true);
                    zw1Var.Qc();
                    zw1Var.Od(false);
                }
            }
            this.b = false;
            N = zw1Var.D0.N(i);
            if (N != null) {
            }
            zw1Var.J4(ug7Var, false, true);
            zw1Var.Qc();
            zw1Var.Od(false);
        }
    }

    @Override // z05
    public final void onSuccess(Object obj) {
        w87 w87Var = (w87) obj;
        w97 w97Var = ((na7) this.e).j;
        ka7 ka7Var = new ka7(this, w87Var, this.b, this.c, (v87) this.d, (byte) 0);
        w97Var.getClass();
        ka7Var.run();
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                StringBuilder p = wz8.p("CodecInfo{type=", (this.b ? "Video" : "Audio").concat(this.c ? "Decoder" : "Encoder"), ", configurationFormat=");
                p.append((String) this.d);
                p.append(", name=");
                p.append((String) this.e);
                p.append('}');
                return p.toString();
            default:
                return super.toString();
        }
    }

    @Override // z05
    public final void g(Throwable th) {
    }

    public w84(Window window, as4 as4Var) {
        this.a = (byte) 4;
        this.b = false;
        this.c = false;
        this.d = window;
        this.e = as4Var;
    }

    public w84(String str, String str2, boolean z, boolean z2) {
        this.a = (byte) 3;
        this.d = str;
        this.b = z;
        this.c = z2;
        this.e = str2;
    }

    public w84(ni0 ni0Var) {
        this.a = (byte) 2;
        ni0Var.getClass();
        this.d = ni0Var;
        this.e = new u47();
    }

    public w84(cp4 cp4Var, sc5 sc5Var) {
        this.a = (byte) 6;
        this.d = cp4Var;
        this.e = sc5Var;
    }

    public /* synthetic */ w84() {
        this.a = (byte) 7;
    }

    public w84(na7 na7Var, v87 v87Var, boolean z, boolean z2) {
        this.a = (byte) 5;
        this.e = na7Var;
        this.d = v87Var;
        this.b = z;
        this.c = z2;
    }

    public w84(zw1 zw1Var, boolean z, SparseArray sparseArray) {
        this.a = (byte) 1;
        this.e = zw1Var;
        this.c = z;
        this.d = sparseArray;
    }
}
