// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ysc implements tf9, uf9 {
    public final /* synthetic */ etc a;

    public /* synthetic */ ysc(etc etcVar) {
        this.a = etcVar;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        tmc tmcVar = this.a.b;
        if (tmcVar == null) {
            return false;
        }
        return ((Boolean) tmcVar.f(Integer.valueOf(((ctc) view).a.a), view)).booleanValue();
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        etc etcVar = this.a;
        dtc dtcVar = etcVar.E;
        if (dtcVar == null || dtcVar.b()) {
            ctc ctcVar = (ctc) view;
            if (i != etcVar.G || etcVar.E == null) {
                tmc tmcVar = etcVar.m0;
                if (tmcVar == null || !((Boolean) tmcVar.f(Integer.valueOf(ctcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    etcVar.f(ctcVar.a.a, i);
                }
            }
        }
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
