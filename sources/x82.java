// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x82 extends x12 {
    public final k44 J;
    public final tb9 K;
    public final byte L;
    public final ir M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public x82(int i, j22 j22Var, ysb ysbVar, Context context) {
        super(j22Var, ysbVar, context);
        this.L = i;
        k44 k44Var = new k44(context, ysbVar);
        this.J = k44Var;
        k44Var.setText(ve6.M0(2131747903, null));
        k44Var.setOnTouchListener(null);
        k44Var.setTextSize(16);
        addView(k44Var, uxe.c(-2.0f, -1));
        k44Var.a(R.raw.media_forbidden, nr7.f2, nr7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            k44Var.setText(ae2.L(7, h0));
        } else if (i == 3) {
            k44Var.setText(ae2.L(18, h0));
        } else if (i == 4) {
            k44Var.setText(ae2.L(19, h0));
        } else {
            k44Var.setText(ae2.L(22, h0));
        }
        k44Var.c();
        tb9 tb9Var = new tb9(context, ysbVar);
        this.K = tb9Var;
        tb9Var.setSectionsType(2);
        tb9Var.setVerticalScrollBarEnabled(false);
        tb9Var.setLayoutManager(new b86());
        tb9Var.setClipToPadding(false);
        ir irVar = new ir(this, b);
        this.M = irVar;
        tb9Var.setAdapter(irVar);
        tb9Var.setPadding(0, 0, 0, gl.M(48.0f));
        tb9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(tb9Var, uxe.c(-1.0f, -1));
        a(tb9Var);
    }

    @Override // x12
    public final void N(int i, int i2) {
        j22 j22Var = this.d;
        int max = Math.max(0, i2 - j22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - gl.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        tb9 tb9Var = this.K;
        if (tb9Var.getPaddingTop() != i3) {
            tb9Var.setPadding(gl.M(6.0f), i3, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override // x12
    public int getCurrentItemTop() {
        tb9 tb9Var = this.K;
        if (tb9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = tb9Var.getChildAt(0);
        db9 db9Var = (db9) tb9Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && db9Var != null && db9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || db9Var == null || db9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - gl.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return gl.M(12.0f) + top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
