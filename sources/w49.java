// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo0 b;
    public final /* synthetic */ m49 c;

    public /* synthetic */ w49(jo0 jo0Var, m49 m49Var, byte b) {
        this.a = b;
        this.b = jo0Var;
        this.c = m49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m49 m49Var = this.c;
        jo0 jo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new w49(jo0Var, m49Var, (byte) 1));
                break;
            default:
                jo0Var.removeView(m49Var);
                break;
        }
    }
}
