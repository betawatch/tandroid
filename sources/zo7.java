// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo7 implements xjf {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ se3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ zo7(boolean[] zArr, int[] iArr, boolean z, se3 se3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = se3Var;
        this.e = z2;
    }

    @Override // xjf
    public final void a(Object obj) {
        se3 se3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (se3Var = this.d) == null) {
            return;
        }
        eo7 eo7Var = (eo7) se3Var.b;
        if (eo7Var.h) {
            return;
        }
        if (this.e) {
            eo7Var.y1(1, true);
        }
        pm.i3(new en7(eo7Var, (byte) 4), 150L);
    }
}
