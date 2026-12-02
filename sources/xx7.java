// default package

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xx7 extends yx0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final o51 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public xx7(int i, atb atbVar, vhc vhcVar, Context context) {
        super(1, atbVar, context, true);
        this.a = i;
        fr frVar = fg7.s1(i).l4;
        this.h1 = Math.max(frVar.q.f(), 10000000L);
        long f = frVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = etb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout i3 = nm9.i(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(ue6.M0(2131749469, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        cub.X(textView, etb.G6, atbVar);
        i3.addView(textView, vxe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = wx7.y0(context, atbVar);
        i3.addView(y0, vxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ue6.M0(2131749475, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        cub.X(textView2, etb.L6, atbVar);
        y0.addView(textView2, vxe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, vxe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.mini_gram_72);
        frameLayout.addView(imageView, vxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(etb.v0(etb.o6, atbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(etb.v0(etb.H6, atbVar));
        frameLayout.addView(editTextBoldCursor, vxe.d(-1, -1.0f, or7.D1, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        cub.X(textView3, etb.y6, atbVar);
        TextView l = zo8.l(frameLayout, textView3, vxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        i3.addView(l, vxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o51 i4 = psb.i(24, atbVar, context, true);
        this.m1 = i4;
        i4.setOnClickListener(new wy5(this, vhcVar, (byte) 14));
        i3.addView(i4, vxe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        se0 se0Var = new se0(context, i, oj.b, atbVar);
        se0Var.a();
        g4f.a(se0Var);
        se0Var.setOnClickListener(new i10((byte) 11));
        this.c.addView(se0Var, vxe.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new uk6(this, (byte) 4));
        y0(0L);
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        gl.e3(new ja7(this, (byte) 20), 50L);
    }

    public final void y0(long j) {
        int i;
        oj ojVar = oj.b;
        this.o1 = j;
        boolean z = false;
        this.p1 = 0;
        if (j > this.i1) {
            this.p1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        if (j > 0 && j < this.h1) {
            i |= 1;
            this.p1 = i;
        }
        cub.X(this.j1, i == 0 ? etb.G6 : etb.q7, this.H0);
        double d = (j / 1.0E9d) * fg7.s1(this.a).l4.k.i;
        TextView textView = this.k1;
        ni0.h();
        textView.setText(ni0.f("USD", 2, (long) (d * 100.0d), false));
        int i2 = this.p1;
        int i3 = i2 & 2;
        TextView textView2 = this.l1;
        if (i3 != 0) {
            nm9.q(null, null, 2131749474, new Object[]{nj.j(this.i1, ojVar).d()}, textView2);
        } else if ((i2 & 1) != 0) {
            nm9.q(null, null, 2131749473, new Object[]{nj.j(this.h1, ojVar).d()}, textView2);
        } else {
            textView2.setText(ue6.M0((this.q1 || this.t1) ? 2131749479 : 2131749480, null));
        }
        cub.X(this.l1, this.p1 == 0 ? etb.y6 : etb.q7, this.H0);
        this.m1.i(ue6.a0(null, null, this.q1 ? 2131749607 : 2131749476, nj.j(j, ojVar).b()), true, true);
        if (j > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        zo8.s(this.m1.animate(), z ? 1.0f : 0.6f, 180L);
    }
}
