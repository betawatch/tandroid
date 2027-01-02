// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xvf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwf b;
    public final /* synthetic */ int c;

    public /* synthetic */ xvf(cwf cwfVar, int i, byte b) {
        this.a = b;
        this.b = cwfVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cwf cwfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new xvf(cwfVar, i, (byte) 2));
                break;
            case 1:
                pm.h3(new xvf(cwfVar, i, (byte) 3));
                break;
            case 2:
                cwfVar.c(i);
                break;
            default:
                cwfVar.a(i);
                break;
        }
    }
}
