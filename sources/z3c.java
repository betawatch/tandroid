// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3c implements c02, rf7, vv7, lb9 {
    public final /* synthetic */ y4c a;

    public /* synthetic */ z3c(y4c y4cVar) {
        this.a = y4cVar;
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override // c02
    public final void e(boolean z, boolean z2) {
        y4c y4cVar = this.a;
        y4cVar.V0.j(y4cVar.S0.b(), z, z2);
    }

    @Override // lb9
    public final boolean h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        int i = f8dVar.a.f(519).d;
        y4c y4cVar = this.a;
        y4cVar.h1 = i;
        u4c u4cVar = y4cVar.s0;
        if (u4cVar != null) {
            u4cVar.setPadding(0, 0, 0, i);
        }
        b3c b3cVar = y4cVar.n;
        if (b3cVar != null) {
            ((TextView) b3cVar.d).setTranslationY((-y4cVar.h1) - y4cVar.g1);
        }
        y4cVar.h.setTranslationY(((-y4cVar.Y0) - y4cVar.h1) - y4cVar.g1);
        y4cVar.C0();
        return f8d.b;
    }

    @Override // lb9
    public final void g() {
    }

    @Override // lb9
    public final void l(float f) {
    }
}
