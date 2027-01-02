// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vj8 extends pj8 {
    public final fec b;

    public vj8(fec fecVar) {
        this.b = fecVar;
        this.a.o0(pm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        dwb dwbVar = fecVar.geo;
        if (dwbVar == null) {
            imageReceiver.f();
            return;
        }
        int min = Math.min(2, (int) Math.ceil(pm.p));
        int i = k6g.i;
        imageReceiver.Y(vo5.p(k6g.a(dwbVar.lat, dwbVar._long, dwbVar.access_hash, 38, 38, 13, min)), null, null, null, null, null, 0);
    }

    @Override // pj8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
