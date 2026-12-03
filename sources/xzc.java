// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0d b;

    public /* synthetic */ xzc(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                if (k0dVar.J && (editTextBoldCursor = k0dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && k0dVar.I.hasWindowFocus()) {
                    k0dVar.I.requestFocus();
                    if (ol.F3(k0dVar.I)) {
                        k0dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = k0dVar.c0;
                if (f < 1.0f && k0dVar.b0 == null) {
                    nva nvaVar = new nva(new pn4(f));
                    k0dVar.b0 = nvaVar;
                    ova ovaVar = new ova(1.0f);
                    ovaVar.a(0.55f);
                    ovaVar.b(65.0f);
                    nvaVar.m = ovaVar;
                    k0dVar.b0.f(0.001f);
                    k0dVar.b0.b(new f20(k0dVar, (byte) 20));
                    k0dVar.b0.a(new fx0(k0dVar, (byte) 15));
                    k0dVar.b0.h();
                    break;
                }
                break;
            case 2:
                k0dVar.e0.setLoading(false);
                break;
            case 3:
                k0dVar.e0.setLoading(false);
                break;
            case 4:
                k0dVar.v0();
                break;
            case 5:
                k0dVar.presentFragment(bw1.ga(k0dVar.f.id));
                break;
            default:
                wt2.v(null, 2131742838, b41.b0(k0dVar), R.raw.copy, 36);
                break;
        }
    }
}
