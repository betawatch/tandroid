// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ xya g;

    public wya(xya xyaVar) {
        this.g = xyaVar;
    }

    public final void a(long j, boolean z) {
        xya xyaVar = this.g;
        RectF rectF = xyaVar.a;
        c5g c5gVar = Utilities.c;
        this.e = j + 2000 + c5gVar.nextInt(1000);
        RectF rectF2 = z ? xyaVar.b : rectF;
        float abs = Math.abs(((int) c5gVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) c5gVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        c5gVar.nextInt(50);
        this.f = 0.0f;
    }
}
