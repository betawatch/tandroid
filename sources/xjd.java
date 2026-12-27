// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xjd extends odb {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xjd(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // odb
    public final void a() {
        ndb ndbVar = new ndb(this.s);
        this.a = ndbVar;
        ndbVar.N = q28.q1;
        int i = 0;
        ndbVar.L = false;
        ndbVar.G = false;
        ndbVar.J = true;
        ndbVar.H = true;
        ndbVar.I = false;
        ndbVar.m = true;
        ndbVar.h = true;
        if (this.w) {
            ndbVar.k = an.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                ndb ndbVar2 = this.a;
                ndbVar2.l = new u42(this, (byte) 11);
                ndbVar2.r = (byte) 17;
                ndbVar2.s = (byte) 18;
                ndbVar2.t = (byte) 19;
                ndbVar2.P = fqd.A6;
                ndbVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(fr2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // odb
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
