// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dia b;

    public /* synthetic */ zga(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                diaVar.v2 = true;
                tr4 tr4Var = diaVar.t2;
                tr4Var.r.setText("");
                hl.F3(tr4Var.r);
                break;
            default:
                zi6 zi6Var = new zi6((byte) 24);
                if (!diaVar.d) {
                    zi6Var.run();
                    break;
                } else {
                    tr4 tr4Var2 = diaVar.t2;
                    if (tr4Var2 != null) {
                        hl.u1(tr4Var2.r);
                    }
                    hl.e3(zi6Var, 300L);
                    break;
                }
        }
    }
}
