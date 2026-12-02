// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zta {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ aua g;

    public zta(aua auaVar) {
        this.g = auaVar;
    }

    public final void a(long j, boolean z) {
        aua auaVar = this.g;
        RectF rectF = auaVar.a;
        i9d i9dVar = Utilities.c;
        this.e = j + 2000 + i9dVar.nextInt(1000);
        RectF rectF2 = z ? auaVar.b : rectF;
        float abs = Math.abs(((int) i9dVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) i9dVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        i9dVar.nextInt(50);
        this.f = 0.0f;
    }
}
