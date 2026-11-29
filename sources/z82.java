// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z82 extends g22 {
    public final g44 n;
    public final u99 r;
    public final byte s;
    public final js w;
    public int x;

    /* JADX WARN: Multi-variable type inference failed */
    public z82(int i, o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        this.s = i;
        g44 g44Var = new g44(context, wqbVar);
        this.n = g44Var;
        g44Var.setText(nd6.M0(2131747879, null));
        g44Var.setOnTouchListener(null);
        g44Var.setTextSize(16);
        addView(g44Var, dve.c(-2.0f, -1));
        g44Var.a(R.raw.media_forbidden, op7.f2, op7.f2);
        TLRPC.Chat T0 = this.b.T0();
        byte b = 4;
        if (i == 1) {
            g44Var.setText(de2.L(7, T0));
        } else if (i == 3) {
            g44Var.setText(de2.L(18, T0));
        } else if (i == 4) {
            g44Var.setText(de2.L(19, T0));
        } else {
            g44Var.setText(de2.L(22, T0));
        }
        g44Var.c();
        u99 u99Var = new u99(context, wqbVar);
        this.r = u99Var;
        u99Var.setSectionsType(2);
        u99Var.setVerticalScrollBarEnabled(false);
        u99Var.setLayoutManager(new v66());
        u99Var.setClipToPadding(false);
        js jsVar = new js(this, b);
        this.w = jsVar;
        u99Var.setAdapter(jsVar);
        u99Var.setPadding(0, 0, 0, hm.L(48.0f));
        u99Var.setOnScrollListener(new y(this, (byte) 24));
        addView(u99Var, dve.c(-1.0f, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int i4;
        u99 u99Var;
        int max = Math.max(0, i2 - a.getCurrentActionBarHeight());
        if (this.x != max) {
            this.x = max;
            this.w.f();
        }
        if (!hm.O1()) {
            Point point = hm.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                int L = i3 - hm.L(52.0f);
                i4 = L >= 0 ? L : 0;
                u99Var = this.r;
                if (u99Var.getPaddingTop() == i4) {
                    u99Var.setPadding(hm.L(6.0f), i4, hm.L(6.0f), hm.L(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        int L2 = i3 - hm.L(52.0f);
        if (L2 >= 0) {
        }
        u99Var = this.r;
        if (u99Var.getPaddingTop() == i4) {
        }
    }

    @Override // g22
    public int getCurrentItemTop() {
        u99 u99Var = this.r;
        if (u99Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = u99Var.getChildAt(0);
        e99 e99Var = (e99) u99Var.H(childAt);
        int top = childAt.getTop() - hm.L(8.0f);
        if (top > 0 && e99Var != null && e99Var.b() == 0) {
            i = top;
        }
        if (top < 0 || e99Var == null || e99Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - hm.L(50.0f);
        this.n.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return hm.L(12.0f) + top;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(4.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }
}
