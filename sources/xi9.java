// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xkc c;

    public /* synthetic */ xi9(o5b o5bVar, boolean[] zArr, xkc xkcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = xkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && xkcVar != null) {
                    zArr[0] = true;
                    xkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && xkcVar != null) {
                    zArr[0] = true;
                    xkcVar.a(Boolean.TRUE);
                }
                am.g3(new km6((byte) 20), 220L);
                break;
            default:
                if (!zArr[0] && xkcVar != null) {
                    xkcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xi9(byte b, xkc xkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = xkcVar;
    }
}
