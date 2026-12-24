// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((us7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                yx1 yx1Var = (yx1) obj;
                yx1Var.B9 = true;
                yx1Var.z9 = 0;
                yx1Var.zc = 0;
                yx1Var.f5 = 0;
                yx1Var.V7();
                yx1Var.Ac(false);
                break;
            case 3:
                ((a52) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((va2) obj).d.D0();
                break;
            case 6:
                jd2 jd2Var = (jd2) obj;
                jd2Var.R0 = false;
                jd2Var.b = null;
                jd2Var.S0 = false;
                break;
            case 7:
                ((te2) obj).n = null;
                break;
            case 8:
                yt2 yt2Var = (yt2) obj;
                ConnectionsManager.getInstance(yt2Var.d).cancelRequest(yt2Var.r, true);
                yt2Var.q = null;
                yt2Var.r = 0;
                break;
            case 9:
                ((d93) obj).M = false;
                break;
            case 10:
                ((uf5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((kj6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                w17 w17Var = (w17) obj;
                w17Var.f = true;
                w17Var.x.set(true);
                break;
            default:
                ((a9d) obj).run();
                break;
        }
    }
}
