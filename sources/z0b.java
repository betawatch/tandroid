// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ z0b(p4b p4bVar, long j, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.V1(j);
                break;
            case 1:
                p4bVar.V1(j);
                break;
            case 2:
                x0b x0bVar = p4bVar.s3;
                p4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(x0bVar);
                    bm.f3(x0bVar);
                    break;
                }
                break;
            case 3:
                p4bVar.V1(j);
                break;
            case 4:
                p4bVar.V1(j);
                break;
            case 5:
                p4bVar.R1(j);
                break;
            case 6:
                v8b v8bVar = new v8b(p4bVar.getContext(), p4bVar.H0, this.c, 10, null, new hra(p4bVar, new boolean[]{false}, (byte) 15), 0L);
                v8bVar.setOnDismissListener(new f2b(p4bVar, (byte) 0));
                v8bVar.show();
                break;
            case 7:
                p4bVar.V1(j);
                break;
            case 8:
                p4bVar.R1(j);
                break;
            case 9:
                p4bVar.V1(j);
                break;
            case 10:
                p4bVar.R1(j);
                break;
            case 11:
                p4bVar.V1(j);
                break;
            default:
                p4bVar.R1(j);
                break;
        }
    }
}
