// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr6 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev6 b;

    public /* synthetic */ vr6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                ev6Var.b[ev6Var.a].d();
                ev6Var.O1(true, true);
                break;
            default:
                ev6Var.r0 = true;
                if (ev6Var.a != 0) {
                    ev6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
