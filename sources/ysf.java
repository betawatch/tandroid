// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ysf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btf b;

    public /* synthetic */ ysf(btf btfVar, byte b) {
        this.a = b;
        this.b = btfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        btf btfVar = this.b;
        switch (b) {
            case 0:
                btfVar.i();
                break;
            default:
                Runnable runnable = btfVar.g0;
                btfVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
