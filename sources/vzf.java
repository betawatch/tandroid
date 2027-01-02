// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vzf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yzf b;

    public /* synthetic */ vzf(yzf yzfVar, byte b) {
        this.a = b;
        this.b = yzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yzf yzfVar = this.b;
        switch (b) {
            case 0:
                yzfVar.performClick();
                break;
            default:
                yzfVar.h.invalidate();
                yzfVar.n.invalidate();
                yzfVar.e.invalidate();
                break;
        }
    }
}
