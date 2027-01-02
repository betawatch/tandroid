// default package

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vd3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce3 b;

    public /* synthetic */ vd3(ce3 ce3Var, byte b) {
        this.a = b;
        this.b = ce3Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        ce3 ce3Var = this.b;
        switch (b) {
            case 0:
                ji4 ji4Var = ce3Var.k;
                ub9 ub9Var = ce3Var.v;
                String str = ojf.a;
                boolean z = ub9Var.j == 0;
                yye[] yyeVarArr = ub9Var.i;
                long j = z ? -9223372036854775807L : yyeVarArr[0].b;
                ConcurrentLinkedQueue concurrentLinkedQueue = ji4Var.k;
                ji4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    ji4Var.u.y(((yye) concurrentLinkedQueue.remove()).a);
                }
                if (ub9Var.j != 0) {
                    yye yyeVar = yyeVarArr[0];
                    ub9Var.c.x(yyeVar.a, yyeVar.b);
                    if (ub9Var.j > 1) {
                        yye yyeVar2 = yyeVarArr[1];
                        ub9Var.c.x(yyeVar2.a, yyeVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ce3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = ce3Var.e;
                q05 q05Var = ce3Var.c;
                boolean z2 = ce3Var.d;
                ArrayList arrayList = ce3Var.l;
                try {
                    try {
                        ce3Var.f.d();
                        ub9 ub9Var2 = ce3Var.v;
                        if (ub9Var2 != null) {
                            ub9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((w05) arrayList.get(i2)).release();
                        }
                        ce3Var.k.release();
                    } catch (Exception e) {
                        dog.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            q05Var.E(eGLDisplay);
                            return;
                        } catch (z05 e2) {
                            dog.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            q05Var.E(eGLDisplay);
                        } catch (z05 e3) {
                            dog.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = ce3.z;
                ce3Var.c();
                return;
        }
    }
}
