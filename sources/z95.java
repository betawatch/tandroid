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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z95 extends bd5 {
    public final /* synthetic */ ea5 r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z95(ea5 ea5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        this.r1 = ea5Var;
        byte b = 0;
        int i = brb.Wg;
        int w0 = brb.w0(null, i, false);
        asb.x(this.b, this.s0, i, null, PorterDuff.Mode.MULTIPLY);
        xc5 xc5Var = new xc5(this, context);
        this.b = xc5Var;
        xc5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.s0);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        TextView textView = new TextView(getContext());
        if (de2.W(chat)) {
            textView.setText(nd6.M0(2131743086, null));
        } else {
            textView.setText(nd6.M0(2131742868, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity((nd6.a0 ? 5 : 3) | 48);
        this.b.addView(textView, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(nd6.M0(2131742867, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
        this.b.addView(textView2, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.o1 = new TextView[3];
        hlc hlcVar = new hlc(context);
        this.l1 = hlcVar;
        hlcVar.setClipChildren(false);
        hlcVar.setOffscreenPageLimit(4);
        hlcVar.setClipToPadding(false);
        hm.w3(hlcVar, 2130706432);
        hlcVar.setAdapter(new ad5(this, b));
        hlcVar.setPageMargin(0);
        this.b.addView(hlcVar, dve.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        hlcVar.b(new yc5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, dve.d(op7.E1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, dve.d(op7.E1, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        zc5 zc5Var = new zc5(this, getContext());
        this.m1 = zc5Var;
        zc5Var.setMinWidth(hm.L(64.0f));
        zc5Var.setTag(-1);
        zc5Var.setTextSize(1, 14.0f);
        int i3 = brb.eh;
        asb.X(zc5Var, i3, null);
        zc5Var.setGravity(17);
        zc5Var.setTypeface(hm.o());
        zc5Var.setText(nd6.M0(2131742869, null));
        int L = hm.L(6.0f);
        int p = co2.p(brb.w0(null, i3, false), 76);
        zc5Var.setForeground(brb.i0(L, L, L, L, 0, p, p));
        zc5Var.setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
        zc5Var.setOnClickListener(new fc5(this, (byte) 2));
        this.b.addView(zc5Var, dve.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        this.b.addView(linearLayout, dve.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.o1;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(context);
            this.o1[i4].setTextSize(1, 12.0f);
            this.o1[i4].setTextColor(-1);
            this.o1[i4].setTypeface(hm.o());
            this.o1[i4].setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
            this.o1[i4].setGravity(16);
            this.o1[i4].setSingleLine(true);
            this.n1.addView(this.o1[i4], dve.o(-2, -1));
            TextView[] textViewArr2 = this.o1;
            if (i4 == 0) {
                textViewArr2[i4].setText(nd6.M0(2131742872, null));
            } else if (i4 == 1) {
                textViewArr2[i4].setText(nd6.M0(2131742870, null));
            } else {
                textViewArr2[i4].setText(nd6.M0(2131742871, null));
            }
            this.o1[i4].setOnClickListener(new w0(this, i4, (byte) 8));
            i4++;
        }
        if (z) {
            this.l1.setCurrentItem(1);
        }
    }

    public final void F0(int i) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i2 = brb.gh;
        ie ieVar = alertDialog$Builder.a;
        ieVar.J = i2;
        db5 db5Var = this.r1.b;
        db5Var.q2 = false;
        ieVar.S = nd6.M0(2131742946, null);
        if (i == 0) {
            ieVar.U = nd6.M0(db5Var.T2.b.rtmp_stream ? 2131742949 : 2131742947, null);
        } else {
            if (de2.W(db5Var.S2)) {
                ieVar.U = nd6.M0(db5Var.T2.b.rtmp_stream ? 2131742948 : 2131743077, null);
            } else {
                ieVar.U = nd6.M0(db5Var.T2.b.rtmp_stream ? 2131742948 : 2131742945, null);
            }
        }
        ieVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(brb.U(getContext(), brb.w0(null, brb.ei, false), brb.w0(null, brb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i3 = brb.eh;
        asb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(nd6.M0(2131742963, null));
        editTextBoldCursor.setImeOptions(6);
        asb.D(editTextBoldCursor, brb.fh, null);
        asb.l(editTextBoldCursor, 30, i3, null);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, dve.t(-1, 36, 51, 24, 0, 24, 12));
        byte b = 2;
        editTextBoldCursor.setOnEditorActionListener(new hf4(alertDialog$Builder, b));
        ieVar.j(brb.w0(null, brb.Wg, false));
        ieVar.setOnShowListener(new y95(this, ieVar, editTextBoldCursor, (byte) 1));
        ieVar.setOnDismissListener(new jf4(editTextBoldCursor, b));
        alertDialog$Builder.j(nd6.M0(2131744540, null), new cg((Object) this, (Object) editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new gf4(editTextBoldCursor, b));
        ieVar.j(brb.w0(null, brb.lh, false));
        ieVar.show();
        ieVar.o(brb.w0(null, i3, false));
        editTextBoldCursor.requestFocus();
    }
}
