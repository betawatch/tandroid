// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ int c;

    public /* synthetic */ x2b(o6b o6bVar, int i, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.Q2 = i;
                w4b w4bVar = o6bVar.Q1;
                w4bVar.E(w4bVar.getCurrentPosition() + (i > o6bVar.v1() ? 1 : -1));
                break;
            case 1:
                o6bVar.Q2 = i;
                w4b w4bVar2 = o6bVar.Q1;
                w4bVar2.E(w4bVar2.getCurrentPosition() + (i > o6bVar.v1() ? 1 : -1));
                break;
            case 2:
                o6bVar.Q2 = i;
                w4b w4bVar3 = o6bVar.Q1;
                w4bVar3.E(w4bVar3.getCurrentPosition() + (i > o6bVar.v1() ? 1 : -1));
                break;
            default:
                o6bVar.Q2 = i;
                w4b w4bVar4 = o6bVar.Q1;
                w4bVar4.E(w4bVar4.getCurrentPosition() + (i > o6bVar.v1() ? 1 : -1));
                break;
        }
    }
}
