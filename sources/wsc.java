// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsc implements sf9, tf9 {
    public final /* synthetic */ ctc a;

    public /* synthetic */ wsc(ctc ctcVar) {
        this.a = ctcVar;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        rmc rmcVar = this.a.b;
        if (rmcVar == null) {
            return false;
        }
        return ((Boolean) rmcVar.f(Integer.valueOf(((atc) view).a.a), view)).booleanValue();
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        ctc ctcVar = this.a;
        btc btcVar = ctcVar.E;
        if (btcVar == null || btcVar.b()) {
            atc atcVar = (atc) view;
            if (i != ctcVar.G || ctcVar.E == null) {
                rmc rmcVar = ctcVar.m0;
                if (rmcVar == null || !((Boolean) rmcVar.f(Integer.valueOf(atcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    ctcVar.f(atcVar.a.a, i);
                }
            }
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
