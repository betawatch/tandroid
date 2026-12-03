// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zy3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new yx3((Object) this, (byte) 4));
                break;
            case 1:
                if (((vj6) obj).O != null) {
                    pl.e3(new rc6(this, (byte) 10));
                    break;
                }
                break;
            case 2:
                pl.e3(new pf7(this, (byte) 29));
                break;
            case 3:
                try {
                    Socket socket = ((ma9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                zx6 zx6Var = (zx6) obj;
                ArrayDeque arrayDeque = zx6Var.h;
                if (!arrayDeque.isEmpty() && zx6Var.k == null && zx6Var.b != 0) {
                    ff9 ff9Var = zx6Var.c;
                    int[] e = re1.e(arrayDeque);
                    ff9Var.getClass();
                    u2f.e("Must be called from the main thread.");
                    if (ff9Var.w()) {
                        zkd zkdVar = new zkd(ff9Var, e);
                        ff9.x(zkdVar);
                        basePendingResult = zkdVar;
                    } else {
                        basePendingResult = ff9.t();
                    }
                    zx6Var.k = basePendingResult;
                    basePendingResult.i(new sgf(zx6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
