// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zn implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        float f;
        boolean z2;
        switch (this.a) {
            case 0:
                ao aoVar = (ao) ((uu2) ((n17) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = aoVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    mva mvaVar = (mva) arrayList.get(i);
                    if (mvaVar != null) {
                        kra kraVar = aoVar.a;
                        Long l = (Long) kraVar.get(mvaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                kraVar.remove(mvaVar);
                            }
                        }
                        long j2 = mvaVar.i;
                        if (j2 == 0) {
                            mvaVar.i = uptimeMillis;
                            mvaVar.g(mvaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            mvaVar.i = uptimeMillis;
                            float f2 = mvaVar.n;
                            nva nvaVar = mvaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = nvaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = nvaVar.c(mvaVar.b, mvaVar.a, j4);
                                nva nvaVar2 = mvaVar.m;
                                nvaVar2.i = mvaVar.n;
                                mvaVar.n = Float.MAX_VALUE;
                                s1 c2 = nvaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                mvaVar.b = f;
                                mvaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = nvaVar.c(mvaVar.b, mvaVar.a, j3);
                                f = c3.a;
                                mvaVar.b = f;
                                mvaVar.a = c3.b;
                            }
                            float max = Math.max(f, mvaVar.h);
                            mvaVar.b = max;
                            mvaVar.b = Math.min(max, mvaVar.g);
                            float f3 = mvaVar.a;
                            nva nvaVar3 = mvaVar.m;
                            if (Math.abs(f3) >= nvaVar3.e || Math.abs(r9 - ((float) nvaVar3.i)) >= nvaVar3.d) {
                                z2 = false;
                            } else {
                                mvaVar.b = (float) mvaVar.m.i;
                                mvaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(mvaVar.b, mvaVar.g);
                            mvaVar.b = min;
                            float max2 = Math.max(min, mvaVar.h);
                            mvaVar.b = max2;
                            mvaVar.g(max2);
                            if (z2) {
                                mvaVar.e(false);
                            }
                        }
                    }
                }
                if (aoVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    aoVar.e = false;
                }
                if (arrayList.size() > 0) {
                    n17 n17Var = aoVar.d;
                    if (n17Var == null) {
                        n17Var = new n17(aoVar.c);
                        aoVar.d = n17Var;
                    }
                    ((Choreographer) n17Var.c).postFrameCallback((zn) n17Var.d);
                    break;
                }
                break;
            default:
                ctb ctbVar = ((etb) this.b).a;
                if (ctbVar != null) {
                    Handler handler = ctbVar.getHandler();
                    if (handler != null && ctbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((etb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
