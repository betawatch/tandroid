// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yta {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ zta g;

    public yta(zta ztaVar) {
        this.g = ztaVar;
    }

    public final void a(long j, boolean z) {
        zta ztaVar = this.g;
        RectF rectF = ztaVar.a;
        h9d h9dVar = Utilities.c;
        this.e = j + 2000 + h9dVar.nextInt(1000);
        RectF rectF2 = z ? ztaVar.b : rectF;
        float abs = Math.abs(((int) h9dVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) h9dVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        h9dVar.nextInt(50);
        this.f = 0.0f;
    }
}
