// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xxb extends zxb {
    public final zxb c;
    public final zxb d;
    public final double[] e;
    public final zxb[] f;

    public xxb(zxb zxbVar, zxb zxbVar2, double[] dArr, zxb[] zxbVarArr) {
        this.c = zxbVar;
        this.d = zxbVar2;
        this.e = dArr;
        this.f = zxbVarArr;
    }

    @Override // zxb
    public final Object c(m65 m65Var) {
        float f = zxb.f(this.c.c(m65Var), 0.0f);
        zxb zxbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            zxbVar = this.f[i];
            i++;
        }
        return zxbVar.c(m65Var);
    }
}
