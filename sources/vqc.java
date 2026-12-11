// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vqc implements ne9, oe9 {
    public final /* synthetic */ brc a;

    public /* synthetic */ vqc(brc brcVar) {
        this.a = brcVar;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        brc brcVar = this.a;
        arc arcVar = brcVar.E;
        if (arcVar == null || arcVar.b()) {
            zqc zqcVar = (zqc) view;
            if (i != brcVar.G || brcVar.E == null) {
                rkc rkcVar = brcVar.m0;
                if (rkcVar == null || !((Boolean) rkcVar.g(Integer.valueOf(zqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    brcVar.f(zqcVar.a.a, i);
                }
            }
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        rkc rkcVar = this.a.b;
        if (rkcVar == null) {
            return false;
        }
        return ((Boolean) rkcVar.g(Integer.valueOf(((zqc) view).a.a), view)).booleanValue();
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
