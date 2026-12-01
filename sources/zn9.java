// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zn9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new zn9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((ao9) view).g((xk0) fdcVar.H, (nm9) fdcVar.I);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ao9(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
