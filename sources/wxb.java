// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wxb extends zxb {
    public final zxb c;
    public final Object[][] d;
    public final zxb[] e;
    public final zxb f;

    public wxb(zxb zxbVar, Object[][] objArr, zxb[] zxbVarArr, zxb zxbVar2) {
        this.c = zxbVar;
        this.d = objArr;
        this.e = zxbVarArr;
        this.f = zxbVar2;
    }

    @Override // zxb
    public final Object c(m65 m65Var) {
        Object c = this.c.c(m65Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (zxb.b(c, obj)) {
                        return this.e[i].c(m65Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(m65Var);
    }
}
