// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf1 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vf1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // paf
    public final void run() {
        switch (this.a) {
            case 0:
                ((l55) ((w37) this.b).b).d((m55) this.c);
                return;
            case 1:
                ((wg3) this.b).b((vg3) this.c, true);
                return;
            case 2:
                vb4 vb4Var = (vb4) this.b;
                if (((mf3) this.c) == vb4Var.e) {
                    vb4Var.y++;
                    vb4Var.v();
                    return;
                }
                return;
            case 3:
                pm4 pm4Var = (pm4) this.b;
                aob aobVar = (aob) this.c;
                if (pm4Var.o != null || Objects.equals(pm4Var.z, aobVar)) {
                    return;
                }
                aob aobVar2 = pm4Var.z;
                if (aobVar2 != null && (aobVar == null || !aobVar2.a.equals(aobVar.a))) {
                    Executor executor = pm4Var.i;
                    EGLDisplay eGLDisplay = pm4Var.d;
                    if (pm4Var.B != null) {
                        try {
                            try {
                                try {
                                    mf3 mf3Var = pm4Var.s;
                                    if (mf3Var != null) {
                                        mf3Var.release();
                                        pm4Var.s = null;
                                    }
                                    ncg.m(eGLDisplay, pm4Var.e, pm4Var.f, 1, 1);
                                    ncg.l(eGLDisplay, pm4Var.B);
                                } catch (laf e) {
                                    executor.execute(new mj4(pm4Var, e, (byte) 11));
                                }
                            } catch (o55 e2) {
                                executor.execute(new mj4(pm4Var, e2, (byte) 10));
                            }
                        } finally {
                            pm4Var.B = null;
                        }
                    }
                }
                aob aobVar3 = pm4Var.z;
                pm4Var.y = (aobVar3 != null && aobVar != null && aobVar3.b == aobVar.b && aobVar3.c == aobVar.c && aobVar3.d == aobVar.d) ? false : true;
                pm4Var.z = aobVar;
                return;
            case 4:
                gxe gxeVar = (gxe) this.b;
                xme xmeVar = (xme) this.c;
                ((l55) gxeVar.d).c((f55) gxeVar.c, xmeVar.a, xmeVar.b);
                return;
            case 5:
                pfe pfeVar = (pfe) this.b;
                m55 m55Var = (m55) this.c;
                up7 up7Var = pfeVar.e;
                up7Var.getClass();
                int i = m55Var.a;
                ncg.j();
                xp7 xp7Var = up7Var.a;
                SparseArray sparseArray = xp7Var.j;
                String str = t7f.a;
                evh.q(sparseArray.indexOfKey(i) >= 0);
                vp7 vp7Var = (vp7) sparseArray.get(i);
                vp7Var.a.a(vp7Var.b);
                sparseArray.remove(i);
                xp7Var.b();
                return;
            default:
                qaf qafVar = (qaf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (qafVar.e) {
                    qafVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
