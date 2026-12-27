// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ njb b;

    public /* synthetic */ xib(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                njbVar.M1 = true;
                njbVar.A0(null);
                an.i3(new xib(njbVar, (byte) 1), 240L);
                break;
            case 1:
                njbVar.dismiss();
                break;
            default:
                cjb cjbVar = njbVar.r1;
                cjbVar.J = false;
                cjbVar.invalidate();
                break;
        }
    }
}
