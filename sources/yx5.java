// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yx5 extends LinearLayout {
    public final bh5 a;
    public final ase b;
    public final ase c;
    public final mse d;
    public final mse e;
    public boolean f;
    public boolean h;
    public jlb n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public yx5(Context context, jlb jlbVar) {
        super(context);
        klb klbVar;
        klb klbVar2;
        this.w = -2146483649;
        this.n = jlbVar;
        this.f = jlbVar.join_to_send;
        this.h = jlbVar.join_request;
        final byte b = 1;
        setOrientation(1);
        bh5 bh5Var = new bh5(context, 20);
        this.a = bh5Var;
        bh5Var.setText(md6.M0(2131752225, null));
        fwe.h(eve.X5, null, bh5Var);
        addView(bh5Var);
        ase aseVar = new ase(context, 20);
        this.b = aseVar;
        String M0 = md6.M0(2131752224, null);
        boolean z = this.f;
        aseVar.f(M0, z, z);
        aseVar.setEnabled(jlbVar.creator || ((klbVar2 = jlbVar.admin_rights) != null && klbVar2.ban_users));
        aseVar.setOnClickListener(new View.OnClickListener(this) { // from class: vx5
            public final /* synthetic */ yx5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                yx5 yx5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = yx5Var.f;
                        boolean z3 = !z2;
                        if (yx5Var.b(z3, new xx5(yx5Var, yx5Var.h, z2, b3))) {
                            yx5Var.setJoinRequest(false);
                            yx5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = yx5Var.h;
                        boolean z5 = !z4;
                        if (yx5Var.a(z5, new wx5(yx5Var, z4, b3))) {
                            yx5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(aseVar);
        ase aseVar2 = new ase(context, 20);
        this.c = aseVar2;
        aseVar2.f(md6.M0(2131752229, null), this.h, false);
        aseVar2.setPivotY(0.0f);
        aseVar2.setEnabled(jlbVar.creator || ((klbVar = jlbVar.admin_rights) != null && klbVar.ban_users));
        aseVar2.setOnClickListener(new View.OnClickListener(this) { // from class: vx5
            public final /* synthetic */ yx5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yx5 yx5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = yx5Var.f;
                        boolean z3 = !z2;
                        if (yx5Var.b(z3, new xx5(yx5Var, yx5Var.h, z2, b3))) {
                            yx5Var.setJoinRequest(false);
                            yx5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = yx5Var.h;
                        boolean z5 = !z4;
                        if (yx5Var.a(z5, new wx5(yx5Var, z4, b3))) {
                            yx5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(aseVar2);
        mse mseVar = new mse(12, null, context);
        this.d = mseVar;
        mseVar.setText(md6.M0(2131752223, null));
        addView(mseVar);
        mse mseVar2 = new mse(12, null, context);
        this.e = mseVar2;
        mseVar2.setText(md6.M0(2131752228, null));
        addView(mseVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        aseVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, wx5 wx5Var);

    public boolean b(boolean z, xx5 xx5Var) {
        return true;
    }

    public final void c(boolean z) {
        this.a.setVisibility(z ? 0 : 8);
        this.b.setVisibility(z ? 0 : 8);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        this.s = f;
        ase aseVar = this.c;
        aseVar.setAlpha(f);
        float f2 = 1.0f - f;
        aseVar.setTranslationY((-pm.M(16.0f)) * f2);
        aseVar.setScaleY(1.0f - (0.1f * f2));
        int M = aseVar.getMeasuredHeight() <= 0 ? pm.M(50.0f) : aseVar.getMeasuredHeight();
        mse mseVar = this.d;
        mseVar.setAlpha(f2);
        float f3 = (-M) * f2;
        mseVar.setTranslationY(((-pm.M(4.0f)) * f) + f3);
        mse mseVar2 = this.e;
        mseVar2.setAlpha(f);
        mseVar2.setTranslationY((pm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ase aseVar = this.b;
        if (aseVar.getVisibility() == 0) {
            int i6 = i3 - i;
            bh5 bh5Var = this.a;
            int measuredHeight = bh5Var.getMeasuredHeight();
            bh5Var.layout(0, 0, i6, measuredHeight);
            i5 = aseVar.getMeasuredHeight() + measuredHeight;
            aseVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        ase aseVar2 = this.c;
        int measuredHeight2 = aseVar2.getMeasuredHeight() + i5;
        aseVar2.layout(0, i5, i7, measuredHeight2);
        mse mseVar = this.d;
        mseVar.layout(0, measuredHeight2, i7, mseVar.getMeasuredHeight() + measuredHeight2);
        mse mseVar2 = this.e;
        mseVar2.layout(0, measuredHeight2, i7, mseVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        bh5 bh5Var = this.a;
        int i3 = this.w;
        bh5Var.measure(i, i3);
        ase aseVar = this.b;
        aseVar.measure(i, i3);
        ase aseVar2 = this.c;
        aseVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (aseVar.getVisibility() == 0) {
            measuredHeight = (aseVar2.getMeasuredHeight() * this.s) + aseVar.getMeasuredHeight() + bh5Var.getMeasuredHeight();
        } else {
            measuredHeight = aseVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + pm.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
    }

    public void setChat(jlb jlbVar) {
        klb klbVar;
        klb klbVar2;
        this.n = jlbVar;
        boolean z = true;
        this.b.setEnabled(jlbVar.creator || ((klbVar2 = jlbVar.admin_rights) != null && klbVar2.ban_users));
        jlb jlbVar2 = this.n;
        if (!jlbVar2.creator && ((klbVar = jlbVar2.admin_rights) == null || !klbVar.ban_users)) {
            z = false;
        }
        this.c.setEnabled(z);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        this.f = z;
        ase aseVar = this.b;
        aseVar.setChecked(z);
        aseVar.setDivider(this.f);
        boolean z2 = this.h;
        ase aseVar2 = this.c;
        aseVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(q33.f);
        this.r.addUpdateListener(new v94((Object) this, (byte) 29));
        this.r.addListener(new xe4((Object) this, (byte) 19));
        aseVar2.setVisibility(0);
        this.r.start();
    }
}
