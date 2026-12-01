// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3c implements c02, rf7, uv7, kb9 {
    public final /* synthetic */ w4c a;

    public /* synthetic */ x3c(w4c w4cVar) {
        this.a = w4cVar;
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.J0(tL_error);
    }

    @Override // c02
    public final void e(boolean z, boolean z2) {
        w4c w4cVar = this.a;
        w4cVar.V0.j(w4cVar.S0.b(), z, z2);
    }

    @Override // kb9
    public final boolean h(float f, float f2, int i, View view) {
        return this.a.I0(view, f);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        int i = e8dVar.a.f(519).d;
        w4c w4cVar = this.a;
        w4cVar.h1 = i;
        s4c s4cVar = w4cVar.s0;
        if (s4cVar != null) {
            s4cVar.setPadding(0, 0, 0, i);
        }
        z2c z2cVar = w4cVar.n;
        if (z2cVar != null) {
            ((TextView) z2cVar.d).setTranslationY((-w4cVar.h1) - w4cVar.g1);
        }
        w4cVar.h.setTranslationY(((-w4cVar.Y0) - w4cVar.h1) - w4cVar.g1);
        w4cVar.B0();
        return e8d.b;
    }

    @Override // kb9
    public final void g() {
    }

    @Override // kb9
    public final void l(float f) {
    }
}
