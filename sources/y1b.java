// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y1b extends FrameLayout implements ap7 {
    public final hcc a;
    public final kqb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final x1b h;
    public b5c n;
    public String r;

    public y1b(Context context, boolean z, long j, int i, int i2, int i3, kqb kqbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = kqbVar;
        this.h = new x1b(i2, i, j, z);
        byte b = 28;
        hcc hccVar = new hcc(context, i2, i3, true, new jl8(this, b), new qia(this, (byte) 11), null, kqbVar);
        this.a = hccVar;
        addView(hccVar, que.c(-1.0f, -1));
        hccVar.setOnScrollListener(new cb8(this, b));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.B3;
        hcc hccVar = this.a;
        if (i == i3) {
            hccVar.g3.O(true);
            if (hccVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < hccVar.getChildCount(); i4++) {
                    if (!(hccVar.getChildAt(i4) instanceof pl4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == ep7.F3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                hccVar.g3.O(true);
            }
        } else {
            if (i != ep7.d4 || this.n == null || TextUtils.equals(this.r, c.C(this.c).x())) {
                return;
            }
            hccVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ep7.f(i).b(this, ep7.F3);
        } else {
            ep7.f(i).b(this, ep7.B3);
            if (this.e) {
                ep7.f(i).b(this, ep7.d4);
            }
        }
        this.a.g3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ep7.f(i).n(this, ep7.F3);
            return;
        }
        ep7.f(i).n(this, ep7.B3);
        if (this.e) {
            ep7.f(i).n(this, ep7.d4);
        }
    }
}
