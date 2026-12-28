// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public zw5(int i, Bitmap bitmap) {
        dvh.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        dvh.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static zw5 a(int i, Bitmap bitmap) {
        h3i a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zw5 zw5Var = new zw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (b4i.class) {
            a = b4i.a(new l2i());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        vnh vnhVar = vnh.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(vnhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(vnhVar)).longValue() <= 30000) {
            return zw5Var;
        }
        hashMap.put(vnhVar, Long.valueOf(elapsedRealtime3));
        ai4 ai4Var = new ai4();
        ai4Var.c = olh.b;
        ai4Var.b = pmh.b;
        ai4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ai4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ai4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ai4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ai4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ymh ymhVar = new ymh(ai4Var);
        y7g y7gVar = new y7g((byte) 19);
        y7gVar.d = ymhVar;
        uyh uyhVar = new uyh();
        uyhVar.b = new quh();
        uyhVar.a = y7gVar;
        k4i.k();
        fhg.a(1, new vz1(a, uyhVar, task.isSuccessful() ? (String) task.getResult() : q96.c.a(a.g)));
        return zw5Var;
    }
}
