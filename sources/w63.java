// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c73 b;

    public /* synthetic */ w63(c73 c73Var, byte b) {
        this.a = b;
        this.b = c73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c73 c73Var = this.b;
        switch (b) {
            case 0:
                c73Var.a.invalidate();
                break;
            default:
                p8a p8aVar = c73Var.c;
                if (p8aVar.getParent() != null) {
                    if (c73Var.d) {
                        nm.F2(p8aVar);
                    } else {
                        try {
                            c73Var.b.removeView(p8aVar);
                        } catch (Exception unused) {
                        }
                    }
                    gz8 gz8Var = c73Var.q;
                    if (gz8Var != null) {
                        gz8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
