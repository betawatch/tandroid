// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wm2 extends nz0 {
    public jgf R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wm2(Context context, jlb jlbVar, long j, xjf xjfVar) {
        super(2, 0, (ave) null, context, false);
        ww8 ww8Var;
        int i;
        int i2;
        ww8 ww8Var2;
        w8d b2 = rd7.w1(this.a).b2(Long.valueOf(j));
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = hif.v(b2);
        this.U1 = lc2.V(O0);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.n1.setTitle(F0());
        q0(eve.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, pm.M(3.0f), 0, pm.M(3.0f));
        frameLayout.setLayoutParams(new l89(-1, -2));
        ww8 ww8Var3 = new ww8(context, null);
        if (O0 != null) {
            ww8Var = ww8Var3;
            i = -1;
            ww8Var.v(O0, null, O0.title, md6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            ww8Var = ww8Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                ww8Var2 = ww8Var;
                ww8Var2.v(b2, null, pth.l(b2), md6.M0(2131753111, null), false, false);
                frameLayout.addView(ww8Var2, f2i.c(-2.0f, i2));
                a89 a89Var = this.m1;
                int i3 = this.v0;
                a89Var.setPadding(i3, 0, i3, pm.M(64.0f) + pm.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                e61 e61Var = new e61(this.K0, context, true);
                if (jlbVar == null) {
                    e61Var.setText(md6.M0(lc2.w(27, jlbVar) ? 2131751897 : 2131751894, null));
                } else {
                    e61Var.setText(md6.M0(2131751862, null));
                }
                e61Var.f();
                e61Var.setOnClickListener(new b0(this, xjfVar, jlbVar, (byte) 25));
                this.b.addView(e61Var, f2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        ww8Var2 = ww8Var;
        frameLayout.addView(ww8Var2, f2i.c(-2.0f, i2));
        a89 a89Var2 = this.m1;
        int i32 = this.v0;
        a89Var2.setPadding(i32, 0, i32, pm.M(64.0f) + pm.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        e61 e61Var2 = new e61(this.K0, context, true);
        if (jlbVar == null) {
        }
        e61Var2.f();
        e61Var2.setOnClickListener(new b0(this, xjfVar, jlbVar, (byte) 25));
        this.b.addView(e61Var2, f2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
        this.R1.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, false, new i82(this, (byte) 7), this.K0);
        this.R1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(xjf xjfVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            sk.M(getContext(), this.K0, md6.M0(2131751893, null), md6.M0(this.U1 ? 2131751896 : 2131751895, null), md6.M0(2131754479, null), new xa7((Object) this, (Object) xjfVar, z, (byte) 16)).show();
        } else {
            xjfVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            a89 a89Var = this.m1;
            View b1 = a89Var.b1(i);
            if (b1 instanceof s39) {
                ((s39) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = a89Var.b1(this.W1 + 2);
            if (b12 instanceof s39) {
                ((s39) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
