// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ vf(byte b, xjf xjfVar, boolean[] zArr) {
        this.a = b;
        this.b = xjfVar;
        this.c = zArr;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                xjfVar.a(Boolean.TRUE);
                zArr[0] = true;
                bfVar.dismiss();
                break;
        }
    }
}
