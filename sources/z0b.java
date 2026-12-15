// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ int c;

    public /* synthetic */ z0b(s4b s4bVar, int i, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.P2 = i;
                z2b z2bVar = s4bVar.Q1;
                z2bVar.E(z2bVar.getCurrentPosition() + (i > s4bVar.s1() ? 1 : -1));
                break;
            case 1:
                s4bVar.P2 = i;
                z2b z2bVar2 = s4bVar.Q1;
                z2bVar2.E(z2bVar2.getCurrentPosition() + (i > s4bVar.s1() ? 1 : -1));
                break;
            case 2:
                s4bVar.P2 = i;
                z2b z2bVar3 = s4bVar.Q1;
                z2bVar3.E(z2bVar3.getCurrentPosition() + (i > s4bVar.s1() ? 1 : -1));
                break;
            default:
                s4bVar.P2 = i;
                z2b z2bVar4 = s4bVar.Q1;
                z2bVar4.E(z2bVar4.getCurrentPosition() + (i > s4bVar.s1() ? 1 : -1));
                break;
        }
    }
}
