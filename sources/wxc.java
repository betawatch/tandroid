// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ wxc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                if (kycVar.J && (editTextBoldCursor = kycVar.I) != null && editTextBoldCursor.isAttachedToWindow() && kycVar.I.hasWindowFocus()) {
                    kycVar.I.requestFocus();
                    if (hl.F3(kycVar.I)) {
                        kycVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = kycVar.c0;
                if (f < 1.0f && kycVar.b0 == null) {
                    pta ptaVar = new pta(new yl4(f));
                    kycVar.b0 = ptaVar;
                    qta qtaVar = new qta(1.0f);
                    qtaVar.a(0.55f);
                    qtaVar.b(65.0f);
                    ptaVar.m = qtaVar;
                    kycVar.b0.f(0.001f);
                    kycVar.b0.b(new h10(kycVar, (byte) 21));
                    kycVar.b0.a(new iw0(kycVar, (byte) 14));
                    kycVar.b0.h();
                    break;
                }
                break;
            case 2:
                kycVar.e0.setLoading(false);
                break;
            case 3:
                kycVar.e0.setLoading(false);
                break;
            case 4:
                kycVar.u0();
                break;
            case 5:
                kycVar.presentFragment(cv1.fa(kycVar.f.id));
                break;
            default:
                ls2.u(null, 2131742844, e31.b0(kycVar), R.raw.copy, 36);
                break;
        }
    }
}
