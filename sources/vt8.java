// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vt8 {
    public static final vt8 a = new vt8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = a54.a;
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
        ArrayList arrayList3 = new ArrayList(ln2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            uh5 uh5Var = new uh5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                h7d.j("Null processName");
                return null;
            }
            uh5Var.e = str2;
            uh5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (uh5Var.d | 1);
            uh5Var.b = runningAppProcessInfo.importance;
            uh5Var.d = (byte) (b | 2);
            uh5Var.c = pv5.a(str2, str);
            uh5Var.d = (byte) (uh5Var.d | 4);
            arrayList3.add(uh5Var.a());
        }
        return arrayList3;
    }

    public final n13 b(Context context) {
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
            if (((aa0) ((n13) obj)).b == myPid) {
                break;
            }
        }
        n13 n13Var = (n13) obj;
        if (n13Var != null) {
            return n13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        uh5 uh5Var = new uh5();
        uh5Var.e = str;
        uh5Var.a = myPid;
        byte b = (byte) (uh5Var.d | 1);
        uh5Var.b = 0;
        uh5Var.c = false;
        uh5Var.d = (byte) (((byte) (b | 2)) | 4);
        return uh5Var.a();
    }
}
