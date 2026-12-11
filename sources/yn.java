// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io b;

    public /* synthetic */ yn(io ioVar, byte b) {
        this.a = b;
        this.b = ioVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        io ioVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = ioVar.f;
                if (charSequence != null) {
                    ioVar.c(charSequence, ioVar.h, true);
                    ioVar.f = null;
                    ioVar.h = false;
                    break;
                }
                break;
            default:
                ioVar.requestLayout();
                break;
        }
    }
}
