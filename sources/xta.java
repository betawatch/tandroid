// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ long c;

    public /* synthetic */ xta(kxa kxaVar, long j, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.Z1(j);
                break;
            case 1:
                kxaVar.Z1(j);
                break;
            case 2:
                vta vtaVar = kxaVar.s3;
                kxaVar.A2(1, true, null);
                if (j > 0) {
                    gl.r(vtaVar);
                    gl.d3(vtaVar);
                    break;
                }
                break;
            case 3:
                kxaVar.Z1(j);
                break;
            case 4:
                kxaVar.Z1(j);
                break;
            case 5:
                r1b r1bVar = new r1b(kxaVar.getContext(), kxaVar.J0, this.c, 10, null, new x9a(kxaVar, new boolean[]{false}, (byte) 21), 0L);
                r1bVar.setOnDismissListener(new fva(kxaVar, (byte) 0));
                r1bVar.show();
                break;
            case 6:
                kxaVar.V1(j);
                break;
            case 7:
                kxaVar.Z1(j);
                break;
            case 8:
                kxaVar.V1(j);
                break;
            case 9:
                kxaVar.Z1(j);
                break;
            case 10:
                kxaVar.V1(j);
                break;
            case 11:
                kxaVar.Z1(j);
                break;
            default:
                kxaVar.V1(j);
                break;
        }
    }
}
