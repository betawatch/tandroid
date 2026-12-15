// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ xs3(ct3 ct3Var, File file, byte b) {
        this.a = b;
        this.b = ct3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                if (ct3Var.c && ct3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ct3Var.getContext(), 1, null, null, new ys3(ct3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ct3Var.r.c(file);
                if (ct3Var.c && ct3Var.r != null) {
                    bm.f3(new xs3(ct3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), ct3Var.getContext(), 0, null, null, new ys3(ct3Var, (byte) 2));
                break;
        }
    }
}
