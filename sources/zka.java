// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                uoaVar.U0(i, uoaVar.m1, uoaVar.y1);
                break;
            case 1:
                uoaVar.n1(i, false);
                break;
            case 2:
                uoaVar.o1(i);
                break;
            case 3:
                uoaVar.V0(i, uoaVar.m1, uoaVar.y1);
                break;
            default:
                uoaVar.o1(i);
                break;
        }
    }
}
