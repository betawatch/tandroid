// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yoe implements do9, eo9 {
    public final /* synthetic */ epe a;

    public /* synthetic */ yoe(epe epeVar) {
        this.a = epeVar;
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        epe epeVar = this.a;
        dpe dpeVar = epeVar.H;
        if (dpeVar == null || dpeVar.b()) {
            cpe cpeVar = (cpe) view;
            if (i != epeVar.J || epeVar.H == null) {
                khe kheVar = epeVar.p0;
                if (kheVar == null || !((Boolean) kheVar.h(Integer.valueOf(cpeVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    epeVar.f(cpeVar.a.a, i);
                }
            }
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        khe kheVar = this.a.b;
        if (kheVar == null) {
            return false;
        }
        return ((Boolean) kheVar.h(Integer.valueOf(((cpe) view).a.a), view)).booleanValue();
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
