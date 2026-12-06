// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class web implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xeb b;

    public /* synthetic */ web(xeb xebVar, byte b) {
        this.a = b;
        this.b = xebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xeb xebVar = this.b;
        switch (b) {
            case 0:
                yeb yebVar = xebVar.v;
                yebVar.s = 0;
                yebVar.requestLayout();
                zeb zebVar = yebVar.L;
                zebVar.L(zebVar.getWidth(), zebVar.getHeight());
                zebVar.requestLayout();
                break;
            case 1:
                yeb yebVar2 = xebVar.v;
                yebVar2.s = 0;
                yebVar2.requestLayout();
                zeb zebVar2 = yebVar2.L;
                zebVar2.L(zebVar2.getWidth(), zebVar2.getHeight());
                zebVar2.requestLayout();
                break;
            case 2:
                xebVar.v.post(new web(xebVar, (byte) 3));
                break;
            default:
                xebVar.v.y = true;
                break;
        }
    }
}
