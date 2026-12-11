// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vv5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public vv5(int i, Bitmap bitmap) {
        f5f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        f5f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static vv5 a(int i, Bitmap bitmap) {
        tef a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vv5 vv5Var = new vv5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (off.class) {
            a = off.a(new ydf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        hze hzeVar = hze.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(hzeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(hzeVar)).longValue() <= 30000) {
            return vv5Var;
        }
        hashMap.put(hzeVar, Long.valueOf(elapsedRealtime3));
        ws2 ws2Var = new ws2();
        ws2Var.c = axe.b;
        ws2Var.b = bye.b;
        ws2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ws2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ws2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ws2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ws2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        kye kyeVar = new kye(ws2Var);
        r0e r0eVar = new r0e((byte) 9);
        r0eVar.d = kyeVar;
        gwb.c(1, new b02(a, new qec(r0eVar), task.isSuccessful() ? (String) task.getResult() : m86.c.a(a.g)));
        return vv5Var;
    }
}
