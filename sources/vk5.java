// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vk5 extends un5 {
    public final /* synthetic */ al5 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk5(al5 al5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.q1 = al5Var;
        byte b = 0;
        int i = l8c.Og;
        int v0 = l8c.v0(null, i, false);
        n9c.x(this.b, this.t0, i, null, PorterDuff.Mode.MULTIPLY);
        qn5 qn5Var = new qn5(this, context);
        this.b = qn5Var;
        qn5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (hh2.W(chat)) {
            textView.setText(xo6.M0(2131742908, null));
        } else {
            textView.setText(xo6.M0(2131742690, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        byte b2 = 5;
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(xo6.M0(2131742689, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        j5d j5dVar = new j5d(context);
        this.k1 = j5dVar;
        j5dVar.setClipChildren(false);
        j5dVar.setOffscreenPageLimit(4);
        j5dVar.setClipToPadding(false);
        cn.A3(j5dVar, 2130706432);
        j5dVar.setAdapter(new tn5(this, b));
        j5dVar.setPageMargin(0);
        this.b.addView(j5dVar, mgf.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        j5dVar.b(new rn5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, mgf.d(j38.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, mgf.d(j38.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        sn5 sn5Var = new sn5(this, getContext());
        this.l1 = sn5Var;
        sn5Var.setMinWidth(cn.M(64.0f));
        sn5Var.setTag(-1);
        sn5Var.setTextSize(1, 14.0f);
        int i3 = l8c.Wg;
        n9c.X(sn5Var, i3, null);
        sn5Var.setGravity(17);
        sn5Var.setTypeface(cn.o());
        sn5Var.setText(xo6.M0(2131742691, null));
        int M = cn.M(6.0f);
        int p = or2.p(l8c.v0(null, i3, false), 76);
        sn5Var.setForeground(l8c.h0(M, M, M, M, 0, p, p));
        sn5Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
        sn5Var.setOnClickListener(new e95(this, b2));
        this.b.addView(sn5Var, mgf.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, mgf.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.n1[i4].setTextSize(1, 12.0f);
            this.n1[i4].setTextColor(-1);
            this.n1[i4].setTypeface(cn.o());
            this.n1[i4].setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            this.n1[i4].setGravity(16);
            this.n1[i4].setSingleLine(true);
            this.m1.addView(this.n1[i4], mgf.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i4 == 0) {
                textViewArr2[i4].setText(xo6.M0(2131742694, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(xo6.M0(2131742692, null));
            } else {
                textViewArr2[i4].setText(xo6.M0(2131742693, null));
            }
            this.n1[i4].setOnClickListener(new v0(this, i4, (byte) 9));
            i4++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void A0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = l8c.Yg;
        ef efVar = alertDialog$Builder.a;
        efVar.M = i2;
        yl5 yl5Var = this.q1.b;
        yl5Var.p2 = false;
        efVar.V = xo6.M0(2131742768, null);
        if (i == 0) {
            efVar.X = xo6.M0(yl5Var.S2.b.rtmp_stream ? 2131742771 : 2131742769, null);
        } else {
            if (hh2.W(yl5Var.R2)) {
                efVar.X = xo6.M0(yl5Var.S2.b.rtmp_stream ? 2131742770 : 2131742899, null);
            } else {
                efVar.X = xo6.M0(yl5Var.S2.b.rtmp_stream ? 2131742770 : 2131742767, null);
            }
        }
        efVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(l8c.S(getContext(), l8c.v0(null, l8c.Wh, false), l8c.v0(null, l8c.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = l8c.Wg;
        n9c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(xo6.M0(2131742785, null));
        editTextBoldCursor.setImeOptions(6);
        n9c.D(editTextBoldCursor, l8c.Xg, null);
        n9c.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, mgf.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new xm4(alertDialog$Builder, b));
        efVar.k(l8c.v0(null, l8c.Og, false));
        efVar.setOnShowListener(new tk5(this, efVar, editTextBoldCursor, (byte) 1));
        efVar.setOnDismissListener(new zm4(editTextBoldCursor, b));
        alertDialog$Builder.j(xo6.M0(2131744365, null), new xg((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new wm4(editTextBoldCursor, b));
        efVar.k(l8c.v0(null, l8c.dh, false));
        efVar.show();
        efVar.p(l8c.v0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
