// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y5b extends k2b {
    public Paint[] r;
    public final /* synthetic */ short s;
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y5b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override // k2b
    public final void a() {
        int f;
        float f2;
        int i;
        int i2;
        j2b j2bVar = new j2b(this.s);
        this.a = j2bVar;
        j2bVar.N = rt7.p1;
        int i3 = 0;
        j2bVar.L = false;
        j2bVar.G = false;
        j2bVar.J = true;
        j2bVar.H = true;
        j2bVar.I = false;
        j2bVar.m = true;
        j2bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            j2bVar.k = pl.M(24.0f);
        }
        this.r = new Paint[b == 2 ? 40 : 20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i3 >= paintArr.length) {
                break;
            }
            paintArr[i3] = new Paint(1);
            if (b == 2) {
                if (i3 >= 20) {
                    f2 = (i3 - 20) / 19.0f;
                    i = -1005568;
                    i2 = -2062336;
                } else if (i3 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i3 / 19.0f;
                    i = -10645;
                    i2 = -20165;
                }
                f = mo2.f(f2, i, i2);
            } else {
                f = mo2.f(i3 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i3].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i3++;
        }
        j2b j2bVar2 = this.a;
        j2bVar2.l = new y22(this, (byte) 9);
        j2bVar2.r = (byte) 17;
        j2bVar2.s = (byte) 18;
        j2bVar2.t = (byte) 19;
        if (b == 2) {
            j2bVar2.M = true;
            j2bVar2.r = (byte) 9;
            j2bVar2.s = (byte) 11;
            j2bVar2.t = (byte) 13;
            j2bVar2.o = 1.6f;
            j2bVar2.x = (short) 1400;
            j2bVar2.y = (short) 1600;
            j2bVar2.K = true;
        }
        j2bVar2.P = lvb.G6;
        j2bVar2.c();
    }

    @Override // k2b
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
