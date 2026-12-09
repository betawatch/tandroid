// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wv5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public wv5(int i, Bitmap bitmap) {
        o5f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        o5f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static wv5 a(int i, Bitmap bitmap) {
        bff a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        wv5 wv5Var = new wv5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (wff.class) {
            a = wff.a(new gef());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        qze qzeVar = qze.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(qzeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(qzeVar)).longValue() <= 30000) {
            return wv5Var;
        }
        hashMap.put(qzeVar, Long.valueOf(elapsedRealtime3));
        xs2 xs2Var = new xs2();
        xs2Var.c = ixe.b;
        xs2Var.b = kye.b;
        xs2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xs2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xs2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xs2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        xs2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        tye tyeVar = new tye(xs2Var);
        z0e z0eVar = new z0e((byte) 8);
        z0eVar.d = tyeVar;
        kwb.c(1, new f02(a, new vec(z0eVar), task.isSuccessful() ? (String) task.getResult() : o86.c.a(a.g)));
        return wv5Var;
    }
}
