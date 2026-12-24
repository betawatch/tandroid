// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ long c;

    public /* synthetic */ vab(meb mebVar, long j, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.Y1(j);
                break;
            case 1:
                mebVar.Y1(j);
                break;
            case 2:
                tab tabVar = mebVar.y3;
                mebVar.D2(1, true, null);
                if (j > 0) {
                    cn.r(tabVar);
                    cn.g3(tabVar);
                    break;
                }
                break;
            case 3:
                mebVar.Y1(j);
                break;
            case 4:
                sib sibVar = new sib(mebVar.getContext(), mebVar.K0, this.c, 10, null, new abb(mebVar, new boolean[]{false}, (byte) 9), 0L);
                sibVar.setOnDismissListener(new dcb(mebVar, (byte) 0));
                sibVar.show();
                break;
            case 5:
                mebVar.Y1(j);
                break;
            case 6:
                mebVar.U1(j);
                break;
            case 7:
                mebVar.Y1(j);
                break;
            case 8:
                mebVar.U1(j);
                break;
            case 9:
                mebVar.Y1(j);
                break;
            case 10:
                mebVar.U1(j);
                break;
            case 11:
                mebVar.Y1(j);
                break;
            default:
                mebVar.U1(j);
                break;
        }
    }
}
