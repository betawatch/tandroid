// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            list = b54.a;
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
        ArrayList arrayList3 = new ArrayList(mn2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            vh5 vh5Var = new vh5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                h7d.j("Null processName");
                return null;
            }
            vh5Var.e = str2;
            vh5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (vh5Var.d | 1);
            vh5Var.b = runningAppProcessInfo.importance;
            vh5Var.d = (byte) (b | 2);
            vh5Var.c = qv5.a(str2, str);
            vh5Var.d = (byte) (vh5Var.d | 4);
            arrayList3.add(vh5Var.a());
        }
        return arrayList3;
    }

    public final o13 b(Context context) {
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
            if (((ba0) ((o13) obj)).b == myPid) {
                break;
            }
        }
        o13 o13Var = (o13) obj;
        if (o13Var != null) {
            return o13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        vh5 vh5Var = new vh5();
        vh5Var.e = str;
        vh5Var.a = myPid;
        byte b = (byte) (vh5Var.d | 1);
        vh5Var.b = 0;
        vh5Var.c = false;
        vh5Var.d = (byte) (((byte) (b | 2)) | 4);
        return vh5Var.a();
    }
}
