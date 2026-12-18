// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ long c;

    public /* synthetic */ y8b(pcb pcbVar, long j, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.W1(j);
                break;
            case 1:
                pcbVar.W1(j);
                break;
            case 2:
                u8b u8bVar = pcbVar.w3;
                pcbVar.z2(1, true, null);
                if (j > 0) {
                    cm.r(u8bVar);
                    cm.f3(u8bVar);
                    break;
                }
                break;
            case 3:
                pcbVar.W1(j);
                break;
            case 4:
                pcbVar.W1(j);
                break;
            case 5:
                pcbVar.S1(j);
                break;
            case 6:
                pcbVar.W1(j);
                break;
            case 7:
                ugb ugbVar = new ugb(pcbVar.getContext(), pcbVar.K0, this.c, 10, null, new gka(pcbVar, new boolean[]{false}, (byte) 29), 0L);
                ugbVar.setOnDismissListener(new eab(pcbVar, (byte) 0));
                ugbVar.show();
                break;
            case 8:
                pcbVar.S1(j);
                break;
            case 9:
                pcbVar.W1(j);
                break;
            case 10:
                pcbVar.S1(j);
                break;
            case 11:
                pcbVar.W1(j);
                break;
            default:
                pcbVar.S1(j);
                break;
        }
    }
}
