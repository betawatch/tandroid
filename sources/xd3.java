// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xd3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                hm6 hm6Var = ((sre) obj).d;
                hm6Var.getClass();
                hm6Var.G();
                t83.c();
                break;
            case 2:
                ((hm6) obj).j();
                break;
            default:
                ((kq2) obj).e();
                break;
        }
    }
}
