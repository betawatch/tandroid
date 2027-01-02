// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xu5 extends ejf implements fq7 {
    public final xj6 M1;
    public final wu5 N1;
    public final je O1;
    public final o22 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final xj6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public we5 c2;
    public int d2;
    public ke5 e2;
    public ur3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final i6 k2;
    public int l2;
    public final jq4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public cvb s2;

    public xu5(Context context, int i, xj6 xj6Var, long j, e eVar, ave aveVar) {
        super(i, aveVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new xj6();
        this.a2 = 0.0f;
        this.k2 = new i6(this, (byte) 7);
        this.M1 = xj6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(md6.M0(2131745299, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        o22 o22Var = new o22(this);
        this.P1 = o22Var;
        this.n1 = o22Var;
        b78 b78Var = this.m1;
        su5 su5Var = new su5(this);
        this.o1 = su5Var;
        b78Var.setAdapter(su5Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = wu2.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            w8d b2 = rd7.w1(this.a).b2(Long.valueOf(((ppb) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        wu5 wu5Var = new wu5(this, context);
        this.N1 = wu5Var;
        this.m1.setOnItemClickListener(new ih1(this, j, eVar, xj6Var, context));
        b78 b78Var2 = this.m1;
        ru5 ru5Var = new ru5();
        ru5Var.o = q33.f;
        ru5Var.e = (short) 150;
        ru5Var.c = (short) 150;
        ru5Var.d = (short) 150;
        this.g0 = false;
        b78Var2.setItemAnimator(ru5Var);
        K0();
        je jeVar = new je(this, context, (byte) 3);
        this.O1 = jeVar;
        jeVar.setVisibility(8);
        jeVar.setClipChildren(false);
        jeVar.addView(wu5Var);
        this.b.addView(jeVar);
        jq4 jq4Var = new jq4(aveVar, context, false);
        this.m2 = jq4Var;
        jq4Var.setImageResource(R.drawable.floating_check);
        jq4Var.setOnClickListener(new yh(this, context, j, (byte) 4));
        jq4Var.e(false, false);
        jq4Var.setContentDescription(md6.M0(2131747786, null));
        this.b.addView(jq4Var, jq4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = pm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = pm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = pm.M(4.0f);
    }

    @Override // ejf
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
            return;
        }
        if (motionEvent.getAction() != 1 || Math.abs(this.w1 - this.q2) >= this.i2 || this.p2) {
            return;
        }
        Activity X = pm.X(getContext());
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        if (eVar instanceof ku1) {
            boolean pa = ((ku1) eVar).pa();
            this.p2 = true;
            pm.i3(new f65(this, n7Var, (byte) 25), pa ? 200L : 0L);
        } else {
            this.p2 = true;
            s0(true);
            n7Var.requestFocus();
            pm.h3(new pu5(n7Var, (byte) 0));
        }
    }

    @Override // ny0
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = pm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof ku1) {
                    ((ku1) eVar).ta(true, true);
                }
            }
        }
    }

    @Override // ejf
    public final void C0(String str) {
        o22 o22Var = this.P1;
        if (o22Var.n != null) {
            Utilities.g.a(o22Var.n);
            o22Var.n = null;
        }
        o22Var.d.clear();
        o22Var.e.clear();
        ((jv9) o22Var.h).f(null, null);
        ((jv9) o22Var.h).g(null, true, false, false, false, 0L, false, 0, 0);
        o22Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        b78 b78Var = ((xu5) o22Var.r).m1;
        if (isEmpty) {
            d89 adapter = b78Var.getAdapter();
            xu5 xu5Var = (xu5) o22Var.r;
            z79 z79Var = xu5Var.o1;
            if (adapter != z79Var) {
                xu5Var.m1.setAdapter(z79Var);
                return;
            }
            return;
        }
        d89 adapter2 = b78Var.getAdapter();
        xu5 xu5Var2 = (xu5) o22Var.r;
        z79 z79Var2 = xu5Var2.n1;
        if (adapter2 != z79Var2) {
            xu5Var2.m1.setAdapter(z79Var2);
        }
        ((xu5) o22Var.r).s1.e(true, false);
        kp3 kp3Var = Utilities.g;
        tu5 tu5Var = new tu5(o22Var, str, (byte) 0);
        o22Var.n = tu5Var;
        kp3Var.c(tu5Var, 300L);
    }

    public boolean I0() {
        return true;
    }

    public final void J0(boolean z) {
        boolean z2 = true;
        boolean z3 = this.Y1.m() > 0;
        if (this.Z1 != z3) {
            ValueAnimator valueAnimator = this.b2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.b2.cancel();
            }
            this.Z1 = z3;
            je jeVar = this.O1;
            if (z3) {
                jeVar.setVisibility(0);
            }
            byte b = 8;
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a2, z3 ? 1.0f : 0.0f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new v94((Object) this, (byte) 25));
                this.b2.addListener(new ph4(this, z3, b));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                this.a2 = z3 ? 1.0f : 0.0f;
                this.b.invalidate();
                if (!z3) {
                    jeVar.setVisibility(8);
                }
            }
            if (!this.Z1 && this.f2 == null) {
                z2 = false;
            }
            this.m2.e(z2, z);
        }
    }

    public final void K0() {
        int i;
        this.R1 = -1;
        this.S1 = -1;
        this.Q1 = -1;
        this.T1 = -1;
        boolean z = true;
        this.V1 = 1;
        if (this.f2 == null) {
            rd7 w1 = rd7.w1(this.a);
            long j = this.o2;
            jlb O0 = w1.O0(Long.valueOf(j));
            nlb P0 = rd7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(lc2.K(false, O0))) && (P0 == null || P0.exported_invite == null)) {
                z = I0();
            }
            if (z) {
                int i2 = this.V1;
                this.V1 = i2 + 1;
                this.Q1 = i2;
            }
            ArrayList arrayList = this.X1;
            int size = arrayList.size();
            int i3 = this.V1;
            if (size != 0) {
                this.R1 = i3;
                i = arrayList.size() + i3;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i3 + 1;
                this.V1 = i;
                this.T1 = i3;
            }
        } else {
            int size2 = this.g2.size();
            int i4 = this.V1;
            if (size2 != 0) {
                this.R1 = i4;
                i = this.g2.size() + i4;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i4 + 1;
                this.V1 = i;
                this.T1 = i4;
            }
        }
        this.V1 = i + 1;
        this.U1 = i;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(rd7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override // ejf, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.f(this.a).n(this, jq7.r);
    }

    @Override // ejf
    public final cjf z0(Context context) {
        return new qu5(this, context);
    }
}
