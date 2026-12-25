// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ vw3(ax3 ax3Var, File file, byte b) {
        this.a = b;
        this.b = ax3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                if (ax3Var.c && ax3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ax3Var.getContext(), 1, null, null, new ww3(ax3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ax3Var.r.c(file);
                if (ax3Var.c && ax3Var.r != null) {
                    cn.g3(new vw3(ax3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), ax3Var.getContext(), 0, null, null, new ww3(ax3Var, (byte) 2));
                break;
        }
    }
}
