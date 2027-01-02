// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xj8 extends pj8 {
    public final dsb b;
    public final Object c;

    public xj8(dsb dsbVar, Object obj) {
        this.b = dsbVar;
        this.c = obj;
        n57.T2(dsbVar);
        ImageReceiver imageReceiver = this.a;
        boolean z = n57.H4(dsbVar) || n57.b5(dsbVar);
        n57.W2(dsbVar, true);
        imageReceiver.a0(vo5.b(dsbVar), "38_38", iuh.e(dsbVar, eve.Wc, 1.0f, null), dsbVar.size, z ? "webp" : null, obj, 0);
    }

    @Override // pj8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
