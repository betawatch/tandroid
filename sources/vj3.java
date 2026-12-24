// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj3 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z0d
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                dy6 dy6Var = ((y4c) obj).d;
                dy6Var.getClass();
                dy6Var.x();
                re3.c();
                break;
            case 2:
                ((dy6) obj).J();
                break;
            default:
                ((sv2) obj).e();
                break;
        }
    }
}
