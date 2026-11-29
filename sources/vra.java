// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vra {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ wra g;

    public vra(wra wraVar) {
        this.g = wraVar;
    }

    public final void a(long j, boolean z) {
        wra wraVar = this.g;
        RectF rectF = wraVar.a;
        y6d y6dVar = Utilities.c;
        this.e = j + 2000 + y6dVar.nextInt(1000);
        RectF rectF2 = z ? wraVar.b : rectF;
        float abs = Math.abs(((int) y6dVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) y6dVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        y6dVar.nextInt(50);
        this.f = 0.0f;
    }
}
