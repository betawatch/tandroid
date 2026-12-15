// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7a b;

    public /* synthetic */ v65(m7a m7aVar, byte b) {
        this.a = b;
        this.b = m7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        m7a m7aVar = this.b;
        switch (b) {
            case 0:
                return m7aVar.c(motionEvent);
            default:
                return m7aVar.d(motionEvent);
        }
    }
}
