// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ya5 extends ny0 {
    public final drf k1;
    public final w8 l1;
    public final LinearLayout m1;
    public final TextView[] n1;
    public float o1;
    public int p1;
    public final /* synthetic */ wq1 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(wq1 wq1Var, Context context, jlb jlbVar, boolean z) {
        super(context, false);
        this.q1 = wq1Var;
        int i = eve.Og;
        int v0 = eve.v0(null, i, false);
        fwe.x(this.b, this.t0, i, null, PorterDuff.Mode.MULTIPLY);
        ke keVar = new ke((byte) 27, context, this);
        this.b = keVar;
        keVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (lc2.W(jlbVar)) {
            textView.setText(md6.M0(2131742812, null));
        } else {
            textView.setText(md6.M0(2131742594, null));
        }
        textView.setTextColor(-1);
        byte b = 1;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(md6.M0(2131742593, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((md6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        drf drfVar = new drf(context);
        this.k1 = drfVar;
        drfVar.setClipChildren(false);
        drfVar.setOffscreenPageLimit(4);
        drfVar.setClipToPadding(false);
        pm.B3(drfVar, 2130706432);
        drfVar.setAdapter(new uw(this, b));
        drfVar.setPageMargin(0);
        this.b.addView(drfVar, f2i.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        drfVar.b(new sw(this, (byte) 2));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, f2i.d(jq7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, f2i.d(jq7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        w8 w8Var = new w8(this, getContext());
        this.l1 = w8Var;
        w8Var.setMinWidth(pm.M(64.0f));
        w8Var.setTag(-1);
        w8Var.setTextSize(1, 14.0f);
        int i3 = eve.Wg;
        fwe.X(w8Var, i3, null);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        w8Var.setText(md6.M0(2131742595, null));
        int M = pm.M(6.0f);
        int p = im2.p(eve.v0(null, i3, false), 76);
        w8Var.setForeground(eve.h0(M, M, M, M, 0, p, p));
        w8Var.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
        w8Var.setOnClickListener(new gz4(this, (byte) 6));
        this.b.addView(w8Var, f2i.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, f2i.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.n1[i4].setTextSize(1, 12.0f);
            this.n1[i4].setTextColor(-1);
            this.n1[i4].setTypeface(pm.o());
            this.n1[i4].setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            this.n1[i4].setGravity(16);
            this.n1[i4].setSingleLine(true);
            this.m1.addView(this.n1[i4], f2i.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i4 == 0) {
                textViewArr2[i4].setText(md6.M0(2131742598, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(md6.M0(2131742596, null));
            } else {
                textViewArr2[i4].setText(md6.M0(2131742597, null));
            }
            this.n1[i4].setOnClickListener(new v0(this, i4, (byte) 9));
            i4++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void A0() {
        int i = this.p1;
        TextView[] textViewArr = this.n1;
        TextView textView = textViewArr[i];
        TextView textView2 = i < textViewArr.length + (-1) ? textViewArr[i + 1] : null;
        this.b.getMeasuredWidth();
        float measuredWidth = (textView.getMeasuredWidth() / 2) + textView.getLeft();
        float measuredWidth2 = (this.b.getMeasuredWidth() / 2) - measuredWidth;
        if (textView2 != null) {
            measuredWidth2 -= (((textView2.getMeasuredWidth() / 2) + textView2.getLeft()) - measuredWidth) * this.o1;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.p1;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.o1;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.m1.setTranslationX(measuredWidth2);
        this.l1.invalidate();
    }

    public final void z0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = eve.Yg;
        bf bfVar = alertDialog$Builder.a;
        bfVar.M = i2;
        vb5 vb5Var = (vb5) this.q1.c;
        vb5Var.p2 = false;
        bfVar.V = md6.M0(2131742672, null);
        if (i == 0) {
            bfVar.X = md6.M0(vb5Var.S2.b.rtmp_stream ? 2131742675 : 2131742673, null);
        } else {
            if (lc2.W(vb5Var.R2)) {
                bfVar.X = md6.M0(vb5Var.S2.b.rtmp_stream ? 2131742674 : 2131742803, null);
            } else {
                bfVar.X = md6.M0(vb5Var.S2.b.rtmp_stream ? 2131742674 : 2131742671, null);
            }
        }
        bfVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(eve.S(getContext(), eve.v0(null, eve.Wh, false), eve.v0(null, eve.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = eve.Wg;
        fwe.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(md6.M0(2131742689, null));
        editTextBoldCursor.setImeOptions(6);
        fwe.D(editTextBoldCursor, eve.Xg, null);
        fwe.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, f2i.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new bf4(alertDialog$Builder, b));
        bfVar.k(eve.v0(null, eve.Og, false));
        bfVar.setOnShowListener(new xa5(this, bfVar, editTextBoldCursor, (byte) 1));
        bfVar.setOnDismissListener(new df4(editTextBoldCursor, b));
        alertDialog$Builder.j(md6.M0(2131744323, null), new xg((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(md6.M0(2131752532, null), new af4(editTextBoldCursor, b));
        bfVar.k(eve.v0(null, eve.dh, false));
        bfVar.show();
        bfVar.p(eve.v0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
