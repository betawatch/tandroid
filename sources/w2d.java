// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w2d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x2d x2dVar = (x2d) obj;
                x2dVar.a.c(!r3.b(), true);
                x2dVar.c.setEnabled(x2dVar.a.b());
                x2dVar.c.animate().alpha(x2dVar.a.b() ? 1.0f : 0.5f).start();
                break;
            default:
                z71 z71Var = (z71) obj;
                switch (z71Var.f) {
                    case 0:
                        ((a81) z71Var.h).r.G.m(null, (o71) z71Var.getTag(), true);
                        break;
                    default:
                        ((f81) z71Var.h).n.G.m(null, (o71) z71Var.getTag(), true);
                        break;
                }
        }
    }
}
