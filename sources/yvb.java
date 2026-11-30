// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yvb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hwb b;

    public /* synthetic */ yvb(hwb hwbVar, byte b) {
        this.a = b;
        this.b = hwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hwb hwbVar = this.b;
        switch (b) {
            case 0:
                fwb fwbVar = hwbVar.N;
                if (fwbVar != null) {
                    long j = fwbVar.a;
                    if (j > 0) {
                        hwbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                bwb bwbVar = hwbVar.a;
                if (bwbVar != null) {
                    bwbVar.S1();
                    break;
                }
                break;
            default:
                bwb bwbVar2 = hwbVar.a;
                if (bwbVar2 != null) {
                    bwbVar2.V();
                    break;
                }
                break;
        }
    }
}
