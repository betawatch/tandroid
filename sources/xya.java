// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ int c;

    public /* synthetic */ xya(m2b m2bVar, int i, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.L2 = i;
                v0b v0bVar = m2bVar.Q1;
                v0bVar.E(v0bVar.getCurrentPosition() + (i > m2bVar.r1() ? 1 : -1));
                break;
            case 1:
                m2bVar.L2 = i;
                v0b v0bVar2 = m2bVar.Q1;
                v0bVar2.E(v0bVar2.getCurrentPosition() + (i > m2bVar.r1() ? 1 : -1));
                break;
            case 2:
                m2bVar.L2 = i;
                v0b v0bVar3 = m2bVar.Q1;
                v0bVar3.E(v0bVar3.getCurrentPosition() + (i > m2bVar.r1() ? 1 : -1));
                break;
            default:
                m2bVar.L2 = i;
                v0b v0bVar4 = m2bVar.Q1;
                v0bVar4.E(v0bVar4.getCurrentPosition() + (i > m2bVar.r1() ? 1 : -1));
                break;
        }
    }
}
