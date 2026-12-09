// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w72 {
    public long i;
    public s72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public dtb u;
    public long v;
    public final n97 x;
    public final m97 y;
    public final /* synthetic */ x72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final t63 j = t63.j;
    public final int l = bm.M(4.0f);
    public final int m = bm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public w72(x72 x72Var) {
        this.z = x72Var;
        iwb iwbVar = x72Var.Q.J;
        Drawable drawable = iwbVar != null ? iwbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (n97) (drawable == null ? nwb.Q0("drawableMsgOutMedia") : drawable);
        this.y = new m97();
    }

    public final float a() {
        float groupHeightUnit;
        y72 y72Var = this.z.Q;
        groupHeightUnit = y72Var.getGroupHeightUnit();
        return y72Var.getPreviewScale() * bm.U1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(s72 s72Var, boolean z) {
        ArrayList arrayList;
        this.k = s72Var;
        if (s72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) s72Var.g;
        s72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = bm.U1(this.g, this.e, f);
            this.f = bm.U1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = s72Var.b / 1000.0f;
        this.e = s72Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            v72 v72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            hu6 hu6Var = (hu6) arrayList2.get(i);
            ha7 ha7Var = (ha7) hashMap.get(hu6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, hu6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                v72 v72Var2 = (v72) arrayList.get(i3);
                if (v72Var2.b == hu6Var) {
                    v72Var = v72Var2;
                    break;
                }
                i3++;
            }
            if (v72Var == null) {
                v72 v72Var3 = new v72(this);
                v72Var3.f(hu6Var);
                v72Var3.d(s72Var, ha7Var, z);
                arrayList.add(v72Var3);
            } else {
                v72Var.d(s72Var, ha7Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            v72 v72Var4 = (v72) arrayList.get(i4);
            if (!hashMap.containsKey(v72Var4.b)) {
                if (v72Var4.k > 0.0f || v72Var4.h + j4 > elapsedRealtime) {
                    v72Var4.d(null, null, z);
                } else {
                    vxa vxaVar = v72Var4.s;
                    if (vxaVar != null) {
                        vxaVar.b(v72Var4.O.z);
                        v72Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
