// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb5 b;

    public /* synthetic */ vb5(wb5 wb5Var, byte b) {
        this.a = b;
        this.b = wb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wb5 wb5Var = this.b;
        switch (b) {
            case 0:
                sb sbVar = wb5Var.b;
                if (sbVar != null) {
                    sbVar.setVisibility(0);
                }
                gl.e3(new vb5(wb5Var, (byte) 2), 16L);
                break;
            case 1:
                sb sbVar2 = wb5Var.b;
                if (sbVar2 != null) {
                    sbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                wb5Var.b();
                break;
        }
    }
}
