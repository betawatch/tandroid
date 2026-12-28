// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zw8 {
    public static final zw8 a = new zw8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = c64.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj2).uid == i) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(on2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            ok5 ok5Var = new ok5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                i1g.h("Null processName");
                return null;
            }
            ok5Var.e = str2;
            ok5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (ok5Var.d | 1);
            ok5Var.b = runningAppProcessInfo.importance;
            ok5Var.d = (byte) (b | 2);
            ok5Var.c = uy5.a(str2, str);
            ok5Var.d = (byte) (ok5Var.d | 4);
            arrayList3.add(ok5Var.a());
        }
        return arrayList3;
    }

    public final m13 b(Context context) {
        Object obj;
        String str;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList a2 = a(context);
        int size = a2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = a2.get(i);
            i++;
            if (((fb0) ((m13) obj)).b == myPid) {
                break;
            }
        }
        m13 m13Var = (m13) obj;
        if (m13Var != null) {
            return m13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        ok5 ok5Var = new ok5();
        ok5Var.e = str;
        ok5Var.a = myPid;
        byte b = (byte) (ok5Var.d | 1);
        ok5Var.b = 0;
        ok5Var.c = false;
        ok5Var.d = (byte) (((byte) (b | 2)) | 4);
        return ok5Var.a();
    }
}
