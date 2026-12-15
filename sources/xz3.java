// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xz3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xz3(Object obj, byte b) {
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
                bm.f3(new wy3((Object) this, (byte) 4));
                break;
            case 1:
                if (((pm6) obj).O != null) {
                    bm.f3(new g76(this, (byte) 14));
                    break;
                }
                break;
            case 2:
                bm.f3(new j28(this, (byte) 9));
                break;
            case 3:
                try {
                    Socket socket = ((ge9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                j07 j07Var = (j07) obj;
                ArrayDeque arrayDeque = j07Var.h;
                if (!arrayDeque.isEmpty() && j07Var.k == null && j07Var.b != 0) {
                    xi9 xi9Var = j07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    xi9Var.getClass();
                    n7f.e("Must be called from the main thread.");
                    if (xi9Var.w()) {
                        mpd mpdVar = new mpd(xi9Var, e);
                        xi9.x(mpdVar);
                        basePendingResult = mpdVar;
                    } else {
                        basePendingResult = xi9.t();
                    }
                    j07Var.k = basePendingResult;
                    basePendingResult.i(new elf(j07Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
