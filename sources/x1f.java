// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum x1f extends s3f {
    public x1f() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char i = fl1Var.i();
        if (i == 0) {
            c1fVar.m(this);
            fl1Var.a();
            c1fVar.f((char) 65533);
        } else if (i == '-') {
            c1fVar.f(i);
            c1fVar.a(s3f.W);
        } else if (i == '<') {
            c1fVar.f(i);
            c1fVar.a(s3f.Y);
        } else if (i != 65535) {
            c1fVar.h(fl1Var.g('-', '<', 0));
        } else {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
        }
    }
}
