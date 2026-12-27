// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ xua(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                bwaVar.u2 = true;
                hz4 hz4Var = bwaVar.s2;
                hz4Var.r.setText("");
                an.J3(hz4Var.r);
                break;
            default:
                i07 i07Var = new i07((byte) 22);
                if (!bwaVar.d) {
                    i07Var.run();
                    break;
                } else {
                    hz4 hz4Var2 = bwaVar.s2;
                    if (hz4Var2 != null) {
                        an.x1(hz4Var2.r);
                    }
                    an.i3(i07Var, 300L);
                    break;
                }
        }
    }
}
