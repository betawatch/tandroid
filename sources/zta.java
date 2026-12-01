// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
