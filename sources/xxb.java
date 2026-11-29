// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum xxb extends szb {
    public xxb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char i = il1Var.i();
        if (i == 0) {
            cxbVar.m(this);
            il1Var.a();
            cxbVar.f((char) 65533);
        } else if (i == '-') {
            cxbVar.f(i);
            cxbVar.a(szb.T);
        } else if (i == '<') {
            cxbVar.f(i);
            cxbVar.a(szb.V);
        } else if (i != 65535) {
            cxbVar.h(il1Var.g('-', '<', 0));
        } else {
            cxbVar.l(this);
            cxbVar.c = szb.a;
        }
    }
}
