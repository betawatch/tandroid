// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ xw3(cx3 cx3Var, File file, byte b) {
        this.a = b;
        this.b = cx3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                if (cx3Var.c && cx3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), cx3Var.getContext(), 1, null, null, new yw3(cx3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                cx3Var.r.c(file);
                if (cx3Var.c && cx3Var.r != null) {
                    cn.g3(new xw3(cx3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), cx3Var.getContext(), 0, null, null, new yw3(cx3Var, (byte) 2));
                break;
        }
    }
}
