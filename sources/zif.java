// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zif extends nz0 {
    public final yif R1;
    public jgf S1;
    public final sja T1;
    public final t15 U1;
    public boolean V1;

    public zif(yif yifVar) {
        super(1, 0, yifVar.f, (Context) yifVar.a, false);
        this.R1 = yifVar;
        this.t1 = 0.3f;
        q0(eve.U6);
        pm.F2(this.n1);
        this.u1 = false;
        byte b = 24;
        wh0 wh0Var = new wh0(this.Y0, new d4b(this, b));
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, pm.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new uha(this, (byte) 19));
        this.m1.addOnLayoutChangeListener(new fl1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, yifVar, b));
        sja sjaVar = new sja(yifVar.a, this.K0);
        this.T1 = sjaVar;
        sjaVar.setBackButtonImage(R.drawable.ic_ab_back);
        sjaVar.setTitle(md6.M0(2131750429, null));
        sjaVar.setActionBarMenuOnItemClick(new d0f(this, (byte) 9));
        wh0Var.j((FrameLayout) this.b, this.m1, sjaVar, this.K0);
        int i2 = this.v0;
        pm.A3(sjaVar, i2, 0, i2, 0);
        t15 b2 = wh0Var.b(sjaVar);
        this.U1 = b2;
        sjaVar.setBackground(b2);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new kxa(this, (byte) 13), this.K0);
        this.S1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131750429, null);
    }

    @Override // ny0
    public final int J() {
        return pm.n;
    }

    @Override // nz0
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        a89 a89Var = this.m1;
        float height = a89Var.getChildCount() == 0 ? a89Var.getHeight() : 0.0f;
        int i = 0;
        while (true) {
            if (i >= a89Var.getChildCount()) {
                break;
            }
            View childAt = a89Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                height = childAt.getY() + a89Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, height - pm.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / pm.M(24.0f))) * 255.0f));
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
