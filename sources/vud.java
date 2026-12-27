// default package

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vud {
    public int a;
    public boolean b;
    public zud c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final go k;
    public final /* synthetic */ bvd l;

    public vud(bvd bvdVar) {
        this.l = bvdVar;
        this.k = new go(360L, bvdVar, c93.h);
    }

    public final void a(boolean z) {
        bvd bvdVar = this.l;
        if (bvdVar.getMeasuredWidth() > 0) {
            zud zudVar = this.c;
            if (zudVar != null) {
                if (!z) {
                    return;
                }
                zudVar.a();
                this.c = null;
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = bvdVar.H1;
            int i2 = bvdVar.K1;
            int i3 = (i - i2) - i2;
            int M = an.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new zud(bvdVar, z2, str, i3, M, l, bvdVar.getMaxScrollDuration(), bvdVar.d1, bvdVar.e1, new ptb(this, (byte) 22));
        }
    }

    public final void b() {
        bvd bvdVar = this.l;
        ArrayList arrayList = bvdVar.r;
        int i = this.a;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        tud tudVar = (tud) arrayList.get(this.a);
        if (bvdVar.getMeasuredWidth() <= 0 || tudVar != null) {
            return;
        }
        arrayList.set(this.a, new tud(bvdVar, this.d, (bvdVar.getMeasuredWidth() - bvdVar.getPaddingLeft()) - bvdVar.getPaddingRight()));
    }
}
