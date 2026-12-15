// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4d b;

    public /* synthetic */ x3d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                if (j4dVar.J && (editTextBoldCursor = j4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && j4dVar.I.hasWindowFocus()) {
                    j4dVar.I.requestFocus();
                    if (bm.H3(j4dVar.I)) {
                        j4dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = j4dVar.c0;
                if (f < 1.0f && j4dVar.b0 == null) {
                    jza jzaVar = new jza(new so4(f));
                    j4dVar.b0 = jzaVar;
                    kza kzaVar = new kza(1.0f);
                    kzaVar.a(0.55f);
                    kzaVar.b(65.0f);
                    jzaVar.m = kzaVar;
                    j4dVar.b0.f(0.001f);
                    j4dVar.b0.b(new p20(j4dVar, (byte) 20));
                    j4dVar.b0.a(new qx0(j4dVar, (byte) 15));
                    j4dVar.b0.h();
                    break;
                }
                break;
            case 2:
                j4dVar.e0.setLoading(false);
                break;
            case 3:
                j4dVar.e0.setLoading(false);
                break;
            case 4:
                j4dVar.w0();
                break;
            case 5:
                j4dVar.presentFragment(gw1.da(j4dVar.f.id));
                break;
            default:
                zu2.u(null, 2131742754, m41.b0(j4dVar), R.raw.copy, 36);
                break;
        }
    }
}
