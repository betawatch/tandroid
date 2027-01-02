// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xea implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;

    public /* synthetic */ xea(yga ygaVar, byte b) {
        this.a = b;
        this.b = ygaVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        iy9 iy9Var;
        byte b = this.a;
        yga ygaVar = this.b;
        h3b h3bVar = (h3b) obj;
        switch (b) {
            case 0:
                ygaVar.getClass();
                iy9Var = new iy9(ygaVar, h3bVar, (byte) 17);
                break;
            default:
                int[] iArr = yga.i2;
                iy9Var = new iy9(ygaVar, h3bVar, (byte) 17);
                break;
        }
        pm.i3(iy9Var, 100L);
    }
}
