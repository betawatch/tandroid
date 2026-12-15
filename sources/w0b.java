// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ int c;

    public /* synthetic */ w0b(p4b p4bVar, int i, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.P2 = i;
                w2b w2bVar = p4bVar.Q1;
                w2bVar.E(w2bVar.getCurrentPosition() + (i > p4bVar.s1() ? 1 : -1));
                break;
            case 1:
                p4bVar.P2 = i;
                w2b w2bVar2 = p4bVar.Q1;
                w2bVar2.E(w2bVar2.getCurrentPosition() + (i > p4bVar.s1() ? 1 : -1));
                break;
            case 2:
                p4bVar.P2 = i;
                w2b w2bVar3 = p4bVar.Q1;
                w2bVar3.E(w2bVar3.getCurrentPosition() + (i > p4bVar.s1() ? 1 : -1));
                break;
            default:
                p4bVar.P2 = i;
                w2b w2bVar4 = p4bVar.Q1;
                w2bVar4.E(w2bVar4.getCurrentPosition() + (i > p4bVar.s1() ? 1 : -1));
                break;
        }
    }
}
