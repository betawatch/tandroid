// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;
    public final /* synthetic */ int c;

    public /* synthetic */ zka(uoa uoaVar, int i, byte b) {
        this.a = b;
        this.b = uoaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                uoaVar.Y0(i, uoaVar.m1, uoaVar.y1);
                break;
            case 1:
                uoaVar.r1(i, false);
                break;
            case 2:
                uoaVar.s1(i);
                break;
            case 3:
                uoaVar.Z0(i, uoaVar.m1, uoaVar.y1);
                break;
            default:
                uoaVar.s1(i);
                break;
        }
    }
}
