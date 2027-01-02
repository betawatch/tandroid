// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v52 {
    public long i;
    public r52 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public tre u;
    public long v;
    public final q47 x;
    public final p47 y;
    public final /* synthetic */ w52 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final q33 j = q33.j;
    public final int l = pm.M(4.0f);
    public final int m = pm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public v52(w52 w52Var) {
        this.z = w52Var;
        ave aveVar = w52Var.T.M;
        Drawable drawable = aveVar != null ? aveVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (q47) (drawable == null ? eve.R0("drawableMsgOutMedia") : drawable);
        this.y = new p47();
    }

    public final float a() {
        float groupHeightUnit;
        x52 x52Var = this.z.T;
        groupHeightUnit = x52Var.getGroupHeightUnit();
        return x52Var.getPreviewScale() * pm.V1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(r52 r52Var, boolean z) {
        ArrayList arrayList;
        this.k = r52Var;
        if (r52Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) r52Var.g;
        r52Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = pm.V1(this.g, this.e, f);
            this.f = pm.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = r52Var.b / 1000.0f;
        this.e = r52Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            u52 u52Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            vp6 vp6Var = (vp6) arrayList2.get(i);
            f57 f57Var = (f57) hashMap.get(vp6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, vp6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                u52 u52Var2 = (u52) arrayList.get(i3);
                if (u52Var2.b == vp6Var) {
                    u52Var = u52Var2;
                    break;
                }
                i3++;
            }
            if (u52Var == null) {
                u52 u52Var3 = new u52(this);
                u52Var3.f(vp6Var);
                u52Var3.d(r52Var, f57Var, z);
                arrayList.add(u52Var3);
            } else {
                u52Var.d(r52Var, f57Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            u52 u52Var4 = (u52) arrayList.get(i4);
            if (!hashMap.containsKey(u52Var4.b)) {
                if (u52Var4.k > 0.0f || u52Var4.h + j4 > elapsedRealtime) {
                    u52Var4.d(null, null, z);
                } else {
                    vna vnaVar = u52Var4.s;
                    if (vnaVar != null) {
                        vnaVar.b(u52Var4.O.z);
                        u52Var4.s = null;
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
