// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class x6c implements g06, f06 {
    public final /* synthetic */ r7c a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ w11 c;
    public final /* synthetic */ ip2 d;

    public /* synthetic */ x6c(r7c r7cVar, y57 y57Var, w11 w11Var, ip2 ip2Var) {
        this.a = r7cVar;
        this.b = y57Var;
        this.c = w11Var;
        this.d = ip2Var;
    }

    @Override // g06
    public final void a(String str) {
        gl.d3(new hza(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // f06
    public final void l(Exception exc) {
        gl.d3(new uua((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
