// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xgb b;

    public /* synthetic */ wgb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                ygb ygbVar = xgbVar.v;
                ygbVar.s = 0;
                ygbVar.requestLayout();
                zgb zgbVar = ygbVar.O;
                zgbVar.L(zgbVar.getWidth(), zgbVar.getHeight());
                zgbVar.requestLayout();
                break;
            case 1:
                ygb ygbVar2 = xgbVar.v;
                ygbVar2.s = 0;
                ygbVar2.requestLayout();
                zgb zgbVar2 = ygbVar2.O;
                zgbVar2.L(zgbVar2.getWidth(), zgbVar2.getHeight());
                zgbVar2.requestLayout();
                break;
            case 2:
                xgbVar.v.post(new wgb(xgbVar, (byte) 3));
                break;
            default:
                xgbVar.v.y = true;
                break;
        }
    }
}
