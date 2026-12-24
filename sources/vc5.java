// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wga b;

    public /* synthetic */ vc5(wga wgaVar, byte b) {
        this.a = b;
        this.b = wgaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        wga wgaVar = this.b;
        switch (b) {
            case 0:
                return wgaVar.c(motionEvent);
            default:
                return wgaVar.d(motionEvent);
        }
    }
}
