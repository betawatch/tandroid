// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;
    public final /* synthetic */ odc[] c;
    public final /* synthetic */ jw5 d;

    public /* synthetic */ zf9(eh9 eh9Var, odc[] odcVarArr, jw5 jw5Var, byte b) {
        this.a = b;
        this.b = eh9Var;
        this.c = odcVarArr;
        this.d = jw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw5 jw5Var = this.d;
        odc[] odcVarArr = this.c;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = eh9Var.e;
                if (!vg9Var.l.isEmpty()) {
                    vg9Var.l.clear();
                    vg9Var.p();
                    odc odcVar = odcVarArr[0];
                    if (odcVar != null) {
                        odcVar.g3.O(true);
                    }
                    jw5Var.y0 = true;
                    break;
                }
                break;
            case 1:
                vg9 vg9Var2 = eh9Var.e;
                if (!vg9Var2.k.isEmpty()) {
                    vg9Var2.k.clear();
                    vg9Var2.p();
                    odc odcVar2 = odcVarArr[0];
                    if (odcVar2 != null) {
                        odcVar2.g3.O(true);
                    }
                    jw5Var.y0 = true;
                    break;
                }
                break;
            default:
                vg9 vg9Var3 = eh9Var.e;
                if (!vg9Var3.m.isEmpty()) {
                    vg9Var3.m.clear();
                    vg9Var3.p();
                    odc odcVar3 = odcVarArr[0];
                    if (odcVar3 != null) {
                        odcVar3.g3.O(true);
                    }
                    jw5Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
