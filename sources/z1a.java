// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1a implements qu7, fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2a b;

    public /* synthetic */ z1a(c2a c2aVar, byte b) {
        this.a = b;
        this.b = c2aVar;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        c2a c2aVar = this.b;
        c2aVar.e = I0;
        c2aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        c2aVar.b.requestLayout();
        return a7d.b;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        c2a c2aVar = this.b;
        switch (b) {
            case 1:
                id idVar2 = c2aVar.d0;
                if (idVar2 != null) {
                    idVar2.dismiss();
                    break;
                }
                break;
            default:
                id idVar3 = c2aVar.d0;
                if (idVar3 != null) {
                    idVar3.dismiss();
                    c2aVar.d0 = null;
                }
                c2aVar.dismiss();
                break;
        }
    }
}
