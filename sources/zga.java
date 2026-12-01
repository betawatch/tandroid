// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zga extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new zga());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        Object obj = fdcVar.H;
        if (obj instanceof ww8) {
            ww8 ww8Var = (ww8) obj;
            ((bha) view).b(fdcVar.m, ww8Var.d, ww8Var.e, z);
        } else if (obj instanceof sf7) {
            ((bha) view).a(fdcVar.m, ((sf7) obj).b, true, z);
        }
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new bha(context);
    }
}
