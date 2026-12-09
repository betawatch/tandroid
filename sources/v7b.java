// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v7b extends FrameLayout implements zu7 {
    public final gic a;
    public final iwb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final t7b h;
    public wac n;
    public String r;

    public v7b(Context context, boolean z, long j, int i, int i2, int i3, iwb iwbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = iwbVar;
        this.h = new t7b(i2, i, j, z);
        gic gicVar = new gic(context, i2, i3, true, new u7b(this, (byte) 0), new hoa(this, (byte) 11), null, iwbVar);
        this.a = gicVar;
        addView(gicVar, k1f.c(-1.0f, -1));
        gicVar.setOnScrollListener(new c7b(this, (byte) 1));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.C3;
        gic gicVar = this.a;
        if (i == i3) {
            gicVar.h3.O(true);
            if (gicVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < gicVar.getChildCount(); i4++) {
                    if (!(gicVar.getChildAt(i4) instanceof bo4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == dv7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                gicVar.h3.O(true);
            }
        } else {
            if (i != dv7.e4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            gicVar.h3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            dv7.f(i).b(this, dv7.G3);
        } else {
            dv7.f(i).b(this, dv7.C3);
            if (this.e) {
                dv7.f(i).b(this, dv7.e4);
            }
        }
        this.a.h3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            dv7.f(i).n(this, dv7.G3);
            return;
        }
        dv7.f(i).n(this, dv7.C3);
        if (this.e) {
            dv7.f(i).n(this, dv7.e4);
        }
    }
}
