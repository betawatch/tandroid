// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku b;

    public /* synthetic */ z45(ku kuVar, byte b) {
        this.a = b;
        this.b = kuVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        ku kuVar = this.b;
        switch (b) {
            case 0:
                return kuVar.c(motionEvent);
            default:
                return kuVar.d(motionEvent);
        }
    }
}
