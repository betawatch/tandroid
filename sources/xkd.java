// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xkd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv b;

    public /* synthetic */ xkd(vv vvVar, byte b) {
        this.a = b;
        this.b = vvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv vvVar = this.b;
        switch (b) {
            case 0:
                boolean z = vvVar.d0;
                ad adVar = vvVar.f0;
                if (!z) {
                    adVar.clearFocus();
                    cn.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    break;
                }
            default:
                vvVar.E0 = true;
                if (vvVar.getParent() != null) {
                    vvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
