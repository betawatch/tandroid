// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yba extends vy0 {
    public final r18 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final io k1;
    public final l61 l1;
    public final io m1;
    public final gtb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final hk q1;
    public final hk r1;
    public final hk s1;
    public final hk t1;
    public hk u1;
    public int v1;

    public yba(Context context, ewb ewbVar, int i, hk hkVar, yn9 yn9Var) {
        super(1, ewbVar, context, true);
        this.a = i;
        this.O0 = true;
        this.y = true;
        fs fsVar = li7.s1(i).n4;
        long max = Math.max(fsVar.q.f(), 10000000L);
        ik ikVar = ik.b;
        this.s1 = hk.j(max, ikVar);
        this.t1 = hk.j(fsVar.r.f(), ikVar);
        long f = fsVar.o.f();
        ik ikVar2 = ik.a;
        this.q1 = hk.h(f, ikVar2);
        this.r1 = hk.h(fsVar.p.f(), ikVar2);
        H(jwb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = gp9.j(context, 0);
        linearLayout.addView(j, b1f.t(-1, 56, 55, 0, 0, 0, 0));
        io ioVar = new io(context, false, false, false);
        this.k1 = ioVar;
        int i2 = jwb.G6;
        hxb.U(ioVar, i2, null);
        ioVar.setTextSize(am.M(20.0f));
        ioVar.setGravity(8388627);
        ioVar.setTypeface(am.o());
        j.addView(ioVar, b1f.q(-1, -1, 1.0f, ru7.D1, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, b1f.l(1.0f, -1, -2));
        r18 r18Var = new r18(context, null);
        this.h1 = r18Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(am.M(42.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        hxb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        r18Var.setLeftPadding(am.M(28.0f));
        r18Var.e(editTextBoldCursor);
        r18Var.b(1.0f, hkVar != null && !hkVar.l() ? 1.0f : 0.0f, false);
        r18Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 18));
        r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
        linearLayout2.addView(r18Var, b1f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(R.drawable.star_small_inner);
        r18Var.addView(imageView, b1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(R.drawable.mini_gram_72);
        r18Var.addView(imageView2, b1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        io ioVar2 = new io(context, false, false, false);
        this.m1 = ioVar2;
        int i3 = jwb.y6;
        hxb.U(ioVar2, i3, null);
        ioVar2.setTextSize(am.M(13.0f));
        ioVar2.setGravity(5);
        r18Var.addView(ioVar2, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        hxb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, b1f.t(-1, -2, 55, 33, 4, 33, 0));
        gtb gtbVar = new gtb(context);
        this.n1 = gtbVar;
        gtbVar.c.setLayoutParams(b1f.d(20, 20.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        gtbVar.b(jh6.M0(2131745783, null), jh6.M0(2131745784, null), true, false);
        gtbVar.setOnClickListener(new mt8(this, (byte) 27));
        linearLayout2.addView(gtbVar, b1f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, b1f.r(-1, -2, 80));
        l61 i4 = gwb.i(24, ewbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new gx8(this, yn9Var, (byte) 13));
        i4.i(jh6.M0(2131745807, null), false, true);
        linearLayout3.addView(i4, b1f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (hkVar != null) {
            z0(hk.j(hkVar.b, hkVar.a), !hkVar.l(), true, false);
        } else {
            z0(hk.j(0L, ikVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 15));
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        am.g3(new mw9(this, (byte) 25), 50L);
    }

    public final hk y0() {
        return this.u1.a == ik.b ? this.t1 : this.r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(hk hkVar, boolean z, boolean z2, boolean z3) {
        int i;
        ik ikVar = ik.b;
        ik ikVar2 = ik.a;
        hk hkVar2 = this.u1;
        int i2 = this.v1;
        this.v1 = 0;
        if (hkVar != null) {
            this.u1 = hkVar;
        } else {
            this.u1 = hk.j(0L, hkVar2.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        hk hkVar3 = this.u1;
        if (j < hkVar3.b) {
            this.v1 |= 4;
        }
        if (!hkVar3.l()) {
            hk hkVar4 = this.u1;
            if ((hkVar4.a == ikVar ? this.s1 : this.q1).b > hkVar4.b) {
                this.v1 |= 2;
            }
        }
        boolean z4 = z2 || hkVar2.a != this.u1.a;
        boolean z5 = z2 || hkVar2.b != this.u1.b;
        boolean z6 = z2 || i2 != this.v1;
        if (z6) {
            this.h1.a((this.v1 & (-9)) == 0 ? 0.0f : 1.0f);
        }
        if (z4) {
            ImageView imageView = this.p1;
            io ioVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            ik ikVar3 = this.u1.a;
            if (ikVar3 == ikVar2) {
                ioVar.c(jh6.M0(2131745778, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (ikVar3 == ikVar) {
                ioVar.c(jh6.M0(2131745777, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            this.n1.c.a(this.u1.a == ikVar, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                imageView2.animate().alpha(this.u1.a == ikVar2 ? 1.0f : 0.0f).scaleX(this.u1.a == ikVar2 ? 1.0f : 0.0f).scaleY(this.u1.a == ikVar2 ? 1.0f : 0.0f).setDuration(180L).start();
                imageView.animate().alpha(this.u1.a == ikVar ? 1.0f : 0.0f).scaleX(this.u1.a == ikVar ? 1.0f : 0.0f).scaleY(this.u1.a == ikVar ? 1.0f : 0.0f).setDuration(180L).start();
            } else {
                imageView2.setAlpha(this.u1.a == ikVar2 ? 1.0f : 0.0f);
                imageView.setAlpha(this.u1.a == ikVar ? 1.0f : 0.0f);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            r18 r18Var = this.h1;
            int i3 = this.v1;
            if ((i3 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                r18Var.setText(jh6.a0(null, null, 2131745780, objArr));
            } else {
                int i4 = i3 & 2;
                hk hkVar5 = this.u1;
                if (i4 != 0) {
                    hk hkVar6 = hkVar5.a == ikVar ? this.s1 : this.q1;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = hkVar6.g();
                    r18Var.setText(jh6.a0(null, null, 2131745779, objArr2));
                } else {
                    r18Var.setText(jh6.M0(hkVar5.a == ikVar2 ? 2131745782 : 2131745781, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            l61 l61Var = this.l1;
            boolean z7 = (this.v1 != 0 || this.u1.b <= 0) ? i : 1;
            if (l61Var.e0 != z7) {
                l61Var.setEnabled(z7);
                l61Var.setClickable(z7);
                if (z3) {
                    zr8.s(l61Var.animate(), z7 != 0 ? 1.0f : 0.6f, 180L);
                } else {
                    l61Var.setAlpha(z7 != 0 ? 1.0f : 0.6f);
                }
            }
        }
        if (z4 || z5) {
            fs fsVar = li7.s1(this.a).n4;
            hk hkVar7 = this.u1;
            ik ikVar4 = hkVar7.a;
            if (ikVar4 == ikVar2) {
                this.j1.setText(am.V2(jh6.G((int) hk.j((hkVar7.b * fsVar.m.f()) / 1000, hkVar7.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ikVar4 == ikVar) {
                this.j1.setText(am.V2(jh6.a0(null, null, 2131745787, hk.j((hkVar7.b * fsVar.n.f()) / 1000, hkVar7.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ik ikVar5 = this.u1.a;
            int i5 = this.a;
            double d = ikVar5 == ikVar ? li7.s1(i5).n4.k.i : li7.s1(i5).n4.C3.i * 1.0E-5d;
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
