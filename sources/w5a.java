// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5a implements ty7, ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5a b;

    public /* synthetic */ w5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        z5a z5aVar = this.b;
        z5aVar.e = I0;
        z5aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        z5aVar.b.requestLayout();
        return kbd.b;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 1:
                ce ceVar2 = z5aVar.d0;
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                    break;
                }
                break;
            default:
                ce ceVar3 = z5aVar.d0;
                if (ceVar3 != null) {
                    ceVar3.dismiss();
                    z5aVar.d0 = null;
                }
                z5aVar.dismiss();
                break;
        }
    }
}
