// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;

    public /* synthetic */ y65(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                return p7aVar.c(motionEvent);
            default:
                return p7aVar.d(motionEvent);
        }
    }
}
