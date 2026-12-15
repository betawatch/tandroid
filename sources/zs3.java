// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ zs3(et3 et3Var, File file, byte b) {
        this.a = b;
        this.b = et3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                if (et3Var.c && et3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), et3Var.getContext(), 1, null, null, new at3(et3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                et3Var.r.c(file);
                if (et3Var.c && et3Var.r != null) {
                    bm.f3(new zs3(et3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), et3Var.getContext(), 0, null, null, new at3(et3Var, (byte) 2));
                break;
        }
    }
}
