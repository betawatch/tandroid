// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zrb extends c5b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zrb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // c5b
    public final void a() {
        b5b b5bVar = new b5b(this.s);
        this.a = b5bVar;
        b5bVar.N = uv7.q1;
        int i = 0;
        b5bVar.L = false;
        b5bVar.G = false;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.I = false;
        b5bVar.m = true;
        b5bVar.h = true;
        if (this.w) {
            b5bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                b5b b5bVar2 = this.a;
                b5bVar2.l = new d32(this, (byte) 11);
                b5bVar2.r = (byte) 17;
                b5bVar2.s = (byte) 18;
                b5bVar2.t = (byte) 19;
                b5bVar2.P = gyb.A6;
                b5bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // c5b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
