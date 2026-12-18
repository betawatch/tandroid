// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ int c;

    public /* synthetic */ w8b(pcb pcbVar, int i, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.T2 = i;
                wab wabVar = pcbVar.T1;
                wabVar.E(wabVar.getCurrentPosition() + (i > pcbVar.t1() ? 1 : -1));
                break;
            case 1:
                pcbVar.T2 = i;
                wab wabVar2 = pcbVar.T1;
                wabVar2.E(wabVar2.getCurrentPosition() + (i > pcbVar.t1() ? 1 : -1));
                break;
            case 2:
                pcbVar.T2 = i;
                wab wabVar3 = pcbVar.T1;
                wabVar3.E(wabVar3.getCurrentPosition() + (i > pcbVar.t1() ? 1 : -1));
                break;
            default:
                pcbVar.T2 = i;
                wab wabVar4 = pcbVar.T1;
                wabVar4.E(wabVar4.getCurrentPosition() + (i > pcbVar.t1() ? 1 : -1));
                break;
        }
    }
}
