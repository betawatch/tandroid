// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd0(ko koVar, Object obj, byte b) {
        this.a = b;
        this.b = koVar;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ko koVar = this.b;
        switch (b) {
            case 0:
                if (koVar.a == 0) {
                    koVar.p(obj);
                    break;
                }
                break;
            default:
                int i = koVar.a - 1;
                koVar.a = i;
                if (i == 0) {
                    koVar.p(obj);
                    break;
                }
                break;
        }
    }
}
