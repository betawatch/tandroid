// default package

import android.os.Handler;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;
    public final /* synthetic */ f5a c;

    public /* synthetic */ w4a(d5a d5aVar, f5a f5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.c = f5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v5a v5aVar;
        byte b = 2;
        switch (this.a) {
            case 0:
                d5a d5aVar = this.b;
                f5a f5aVar = this.c;
                d5aVar.getClass();
                w4a w4aVar = new w4a(d5aVar, f5aVar, (byte) 3);
                Handler handler = d5aVar.n;
                if (handler != null) {
                    handler.post(w4aVar);
                    return;
                }
                return;
            case 1:
                d5a d5aVar2 = this.b;
                f5a f5aVar2 = this.c;
                d5aVar2.getClass();
                w4a w4aVar2 = new w4a(d5aVar2, f5aVar2, b);
                Handler handler2 = d5aVar2.n;
                if (handler2 != null) {
                    handler2.post(w4aVar2);
                    return;
                }
                return;
            case 2:
                d5a d5aVar3 = this.b;
                f5a f5aVar3 = this.c;
                if (d5aVar3.V && !d5aVar3.Z && d5aVar3.w == f5aVar3) {
                    d5aVar3.f();
                    if (d5aVar3.i0 == 0) {
                        d5aVar3.i0 = f5aVar3.f;
                    }
                    d5aVar3.j.b("common A/V start completed: segmentElapsedMs=" + d5a.y(d5aVar3.F0));
                    f7a f7aVar = (f7a) d5aVar3.k.b;
                    f7aVar.i.post(new r6a(f7aVar, b));
                    return;
                }
                return;
            default:
                d5a d5aVar4 = this.b;
                f5a f5aVar4 = this.c;
                if (!d5aVar4.V || d5aVar4.Z || d5aVar4.w != f5aVar4 || d5aVar4.z == null || (v5aVar = d5aVar4.v) == null) {
                    return;
                }
                try {
                    long j = f5aVar4.G;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    v5aVar.z = j;
                    v5aVar.t0 = -1L;
                    v5aVar.u0 = 0L;
                    v5aVar.v0 = -1L;
                    v5aVar.A = Long.MAX_VALUE;
                    v5aVar.Y0 = true;
                    d5aVar4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + d5a.y(d5aVar4.F0));
                    return;
                } catch (RuntimeException e) {
                    d5aVar4.f();
                    d5aVar4.P(e);
                    return;
                }
        }
    }
}
