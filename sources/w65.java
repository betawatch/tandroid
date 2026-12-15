// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n7a b;

    public /* synthetic */ w65(n7a n7aVar, byte b) {
        this.a = b;
        this.b = n7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        n7a n7aVar = this.b;
        switch (b) {
            case 0:
                return n7aVar.c(motionEvent);
            default:
                return n7aVar.d(motionEvent);
        }
    }
}
