// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xoe extends gya {
    public Paint[] r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xoe(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // gya
    public final void a() {
        fya fyaVar = new fya(this.s);
        this.a = fyaVar;
        fyaVar.N = ws7.q1;
        int i = 0;
        fyaVar.L = false;
        fyaVar.G = false;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.I = false;
        fyaVar.m = true;
        fyaVar.h = true;
        if (this.w) {
            fyaVar.k = pm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i >= paintArr.length) {
                fya fyaVar2 = this.a;
                fyaVar2.l = new u12(this, (byte) 11);
                fyaVar2.r = (byte) 17;
                fyaVar2.s = (byte) 18;
                fyaVar2.t = (byte) 19;
                fyaVar2.P = ave.A6;
                fyaVar2.c();
                return;
            }
            paintArr[i] = new Paint(1);
            this.r[i].setColorFilter(new PorterDuffColorFilter(en2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
            i++;
        }
    }

    @Override // gya
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
