// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz b;

    public /* synthetic */ v5a(bz bzVar, byte b) {
        this.a = b;
        this.b = bzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz bzVar = this.b;
        switch (b) {
            case 0:
                gl.F3(((z4a) bzVar.g2).h);
                break;
            default:
                bzVar.requestFocus();
                break;
        }
    }
}
