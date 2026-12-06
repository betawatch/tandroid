// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ is6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ w30(fj2 fj2Var, long j, is6 is6Var, File file, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = j;
        this.d = is6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        is6 is6Var = this.d;
        long j = this.c;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                if (((x30) fj2Var.c).e.remove(Long.valueOf(j))) {
                    w70.b(file);
                    MediaController mediaController = is6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                x30 x30Var = (x30) fj2Var.c;
                if (!x30Var.h) {
                    x30Var.e.add(Long.valueOf(j));
                    Set set = w70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        w70.a.add(absolutePath);
                    }
                    is6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
