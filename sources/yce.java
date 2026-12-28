// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yce extends j3b {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yce(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // j3b
    public final void a() {
        i3b i3bVar = new i3b(this.s);
        this.a = i3bVar;
        i3bVar.N = yv7.q1;
        int i = 0;
        i3bVar.L = false;
        i3bVar.G = false;
        i3bVar.J = true;
        i3bVar.H = true;
        i3bVar.I = false;
        i3bVar.m = true;
        i3bVar.h = true;
        if (this.w) {
            i3bVar.k = nm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                i3b i3bVar2 = this.a;
                i3bVar2.l = new x22(this, (byte) 11);
                i3bVar2.r = (byte) 17;
                i3bVar2.s = (byte) 18;
                i3bVar2.t = (byte) 19;
                i3bVar2.P = aje.A6;
                i3bVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(ro2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // j3b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
