// default package

import java.io.File;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class w40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j50 b;
    public final /* synthetic */ g50 c;
    public final /* synthetic */ File d;

    public /* synthetic */ w40(j50 j50Var, g50 g50Var, File file, byte b) {
        this.a = b;
        this.b = j50Var;
        this.c = g50Var;
        this.d = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.d;
        g50 g50Var = this.c;
        j50 j50Var = this.b;
        switch (b) {
            case 0:
                j50Var.g.C(g50Var.a, file);
                break;
            default:
                j50Var.g.C(g50Var.a, file);
                break;
        }
    }
}
