// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class zjf {
    public vqf a(brf brfVar) {
        vqf vqfVar;
        vqf vqfVar2 = vqf.d;
        synchronized (brfVar) {
            vqfVar = brfVar.b;
            if (vqfVar != vqfVar2) {
                brfVar.b = vqfVar2;
            }
        }
        return vqfVar;
    }

    public zqf b(brf brfVar) {
        zqf zqfVar;
        zqf zqfVar2 = zqf.c;
        synchronized (brfVar) {
            zqfVar = brfVar.c;
            if (zqfVar != zqfVar2) {
                brfVar.c = zqfVar2;
            }
        }
        return zqfVar;
    }

    public void c(zqf zqfVar, zqf zqfVar2) {
        zqfVar.b = zqfVar2;
    }

    public void d(zqf zqfVar, Thread thread) {
        zqfVar.a = thread;
    }

    public boolean e(brf brfVar, vqf vqfVar, vqf vqfVar2) {
        synchronized (brfVar) {
            if (brfVar.b != vqfVar) {
                return false;
            }
            brfVar.b = vqfVar2;
            return true;
        }
    }

    public boolean f(brf brfVar, Object obj, Object obj2) {
        synchronized (brfVar) {
            if (brfVar.a != obj) {
                return false;
            }
            brfVar.a = obj2;
            return true;
        }
    }

    public boolean g(brf brfVar, zqf zqfVar, zqf zqfVar2) {
        synchronized (brfVar) {
            if (brfVar.c != zqfVar) {
                return false;
            }
            brfVar.c = zqfVar2;
            return true;
        }
    }
}
