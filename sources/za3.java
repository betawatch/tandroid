// default package

import android.content.Context;
import android.media.metrics.LogSessionId;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class za3 {
    public final Context a;
    public final vq2 b;
    public final o9f c;
    public final asi d;
    public final ae3 e;
    public final va3 f;
    public final da9 g;
    public final pcb h;
    public final ll2 i;
    public final reb j;
    public final LogSessionId k;
    public final boolean l;
    public final ya3 m;
    public final String n;
    public final k74 o = new k74();
    public final ya3 p = new ya3((Object) this, (byte) 0);
    public x9f q;

    public za3(Context context, vq2 vq2Var, o9f o9fVar, asi asiVar, ae3 ae3Var, va3 va3Var, da9 da9Var, pcb pcbVar, ll2 ll2Var, reb rebVar, LogSessionId logSessionId, boolean z, ya3 ya3Var, String str) {
        this.a = context;
        this.b = vq2Var;
        this.c = o9fVar;
        this.d = asiVar;
        this.e = ae3Var;
        this.f = va3Var;
        this.g = da9Var;
        this.h = pcbVar;
        this.i = ll2Var;
        this.j = rebVar;
        this.k = logSessionId;
        this.m = ya3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        x9f x9fVar = this.q;
        if (x9fVar != null) {
            synchronized (x9fVar.s) {
                if (x9fVar.B) {
                    return;
                }
                x9fVar.e();
                x9fVar.i.d(null, 4, 1, 0).b();
                x9fVar.o.b();
                x9fVar.o.d();
                RuntimeException runtimeException = x9fVar.y;
                if (runtimeException != null) {
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(c50 c50Var) {
        int i;
        x9f x9fVar = this.q;
        if (x9fVar == null) {
            return 0;
        }
        synchronized (x9fVar.q) {
            i = x9fVar.z;
            if (i == 2) {
                c50Var.a = x9fVar.A;
            }
        }
        return i;
    }
}
