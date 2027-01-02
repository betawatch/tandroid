// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zl0 extends wk6 {
    @Override // wk6
    public final void e(wk6 wk6Var) {
        if (wk6Var instanceof zl0) {
            this.b = wk6Var;
        } else {
            ld6.l("Parent of block must also be block (can not be inline)");
        }
    }
}
