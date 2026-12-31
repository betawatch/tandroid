// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum z1f extends s3f {
    public z1f() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        x1f x1fVar = s3f.V;
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.f((char) 65533);
            c1fVar.c = x1fVar;
        } else if (d == '-') {
            c1fVar.f(d);
            c1fVar.c = s3f.X;
        } else if (d == '<') {
            c1fVar.f(d);
            c1fVar.c = s3f.Y;
        } else if (d != 65535) {
            c1fVar.f(d);
            c1fVar.c = x1fVar;
        } else {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
        }
    }
}
