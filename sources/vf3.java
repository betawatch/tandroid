// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vf3 extends nz0 {
    public final uf3 R1;
    public final u71 S1;
    public final xy6 T1;
    public p71 U1;
    public final o65[] V1;
    public final gg2[] W1;
    public final LinearLayout X1;
    public final m71 Y1;
    public final long Z1;
    public final f81 a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public vf3(b81 b81Var, u71 u71Var, f81 f81Var, xy6 xy6Var) {
        super((e) b81Var, false, !f81Var.h(), (ave) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        byte b = 0;
        Object[] objArr = 0;
        String str2 = null;
        int i2 = 8;
        this.V1 = new o65[8];
        this.W1 = new gg2[8];
        this.T1 = xy6Var;
        this.S1 = u71Var;
        this.a2 = f81Var;
        this.Z1 = u71Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = b81Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        uf3 uf3Var = new uf3(getContext(), u71Var.a, xy6Var);
        this.R1 = uf3Var;
        linearLayout.addView(uf3Var, f2i.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        gg2 gg2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = md6.M0(2131748399, str2);
                i = eve.Uj;
            } else if (i3 == r6) {
                M0 = md6.M0(2131748365, str2);
                i = eve.Qj;
            } else if (i3 == 2) {
                M0 = md6.M0(2131748404, str2);
                i = eve.Rj;
            } else if (i3 == 3) {
                M0 = md6.M0(2131748401, str2);
                i = eve.Sj;
            } else if (i3 == 4) {
                M0 = md6.M0(2131748411, str2);
                i = eve.Vj;
            } else if (i3 == 5) {
                M0 = md6.M0(2131748397, str2);
                i = eve.Wj;
            } else if (i3 == 7) {
                M0 = md6.M0(2131748396, str2);
                i = eve.Xj;
            } else {
                M0 = md6.M0(2131748402, str2);
                i = eve.Yj;
            }
            String str3 = M0;
            int i4 = i;
            v71 v71Var = (v71) u71Var.d.get(i3);
            long j = v71Var != null ? v71Var.a : 0L;
            o65[] o65VarArr = this.V1;
            if (j > 0) {
                o65 o65Var = new o65();
                Paint paint = new Paint((int) r6);
                o65Var.e = paint;
                o65Var.b = r6;
                o65Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(pm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                o65VarArr[i3] = o65Var;
                o65 o65Var2 = this.V1[i3];
                o65Var2.d = j;
                o65Var2.a = i4;
                gg2 gg2Var2 = new gg2(4, 21, null, parentActivity, false);
                gg2Var2.setTag(Integer.valueOf(i3));
                gg2Var2.setBackgroundDrawable(eve.L0(false));
                this.X1.addView(gg2Var2, f2i.o(-1, 50));
                gg2Var2.e(str3, pm.j0(j, false, false), true, true, false);
                if (gg2Var2.getTextView() != null) {
                    fwe.X(gg2Var2.getTextView(), eve.d5, null);
                } else {
                    gg2Var2.setTextColor(eve.v0(null, eve.d5, false));
                }
                int i5 = eve.e7;
                cg2 cg2Var = gg2Var2.r;
                if (cg2Var != null) {
                    cg2Var.b(i4, i4, i5);
                }
                gg2Var2.setOnClickListener(new sf3(this, f81Var, b));
                this.W1[i3] = gg2Var2;
                gg2Var = gg2Var2;
                str = null;
            } else {
                str = str2;
                o65VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (gg2Var != null) {
            gg2Var.setNeedDivider(false);
        }
        uf3 uf3Var2 = this.R1;
        o65[] o65VarArr2 = this.V1;
        uf3Var2.b = o65VarArr2;
        uf3Var2.J = f81Var;
        uf3Var2.invalidate();
        uf3Var2.c = new float[o65VarArr2.length];
        uf3Var2.d = new float[o65VarArr2.length];
        uf3Var2.e = new float[o65VarArr2.length];
        uf3Var2.c(false);
        if (uf3Var2.H > 1) {
            uf3Var2.f = 0.0f;
        } else {
            uf3Var2.f = 1.0f;
        }
        m71 m71Var = new m71(this, getContext(), b81Var);
        this.Y1 = m71Var;
        int M = pm.M(80.0f);
        if (m71Var.x == null) {
            m71Var.w = M;
            int i6 = 0;
            while (true) {
                srf srfVar = m71Var.n;
                if (i6 >= srfVar.getViewPages().length) {
                    break;
                }
                a89 a = m71Var.a(srfVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.Y1.setCacheModel(f81Var);
        this.Y1.setDelegate(new xy6(this, f81Var, objArr == true ? 1 : 0, (byte) 28));
        iz0 iz0Var = this.s1;
        if (iz0Var != null) {
            iz0Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, f2i.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 6);
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        this.m1.l(new un2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            glaVar.addView(this.U1, f2i.e(-1, 72, 80));
        }
    }

    public final void U0() {
        p71 p71Var = new p71(getContext());
        this.U1 = p71Var;
        p71Var.a.setOnClickListener(new af3(this, (byte) 1));
        uf3 uf3Var = this.R1;
        if (uf3Var != null) {
            this.U1.a(uf3Var.a(), true);
        }
    }
}
