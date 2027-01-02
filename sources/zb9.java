// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xjf c;

    public /* synthetic */ zb9(nva nvaVar, boolean[] zArr, xjf xjfVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = xjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjf xjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && xjfVar != null) {
                    zArr[0] = true;
                    xjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && xjfVar != null) {
                    zArr[0] = true;
                    xjfVar.a(Boolean.TRUE);
                }
                pm.i3(new ph6((byte) 21), 220L);
                break;
            default:
                if (!zArr[0] && xjfVar != null) {
                    xjfVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zb9(byte b, xjf xjfVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = xjfVar;
    }
}
