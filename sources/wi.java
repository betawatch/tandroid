// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wi extends wf9 {
    public final /* synthetic */ mg j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(Context context, int i, d73 d73Var, mg mgVar) {
        super(1, d73Var, context, true);
        this.j1 = mgVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, vxe.x(-1, -2, 51));
        w69 w69Var = new w69(context);
        w69Var.f(R.raw.report_police, or7.E1, or7.E1, null);
        w69Var.d();
        frameLayout.addView(w69Var, vxe.d(or7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 24.0f);
        cub.X(textView, etb.j5, d73Var);
        if (i == 0) {
            textView.setText(ue6.M0(2131745908, null));
        } else if (i == 6) {
            textView.setText(ue6.M0(2131745910, null));
        } else if (i == 1) {
            textView.setText(ue6.M0(2131745907, null));
        } else if (i == 2) {
            textView.setText(ue6.M0(2131745911, null));
        } else if (i == 5) {
            textView.setText(ue6.M0(2131745909, null));
        } else if (i == 100) {
            textView.setText(ue6.M0(2131745947, null));
        }
        TextView l = zo8.l(frameLayout, textView, vxe.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        cub.X(l, etb.r5, d73Var);
        nm9.p(l, 1, null, 2131745934);
        frameLayout.addView(l, vxe.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        cub.D(editTextBoldCursor, etb.H6, d73Var);
        int i2 = etb.G6;
        cub.X(editTextBoldCursor, i2, d73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        cub.F(editTextBoldCursor, etb.k6, etb.l6, etb.p7, d73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(ue6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ue6.M0(2131745935, null));
        cub.l(editTextBoldCursor, 30, i2, d73Var);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, vxe.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        vf9 vf9Var = new vf9(context);
        View view = new View(context);
        vf9Var.a = view;
        view.setBackground(wsb.f(etb.Fi, 8.0f));
        vf9Var.addView(view, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        vf9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        cub.X(textView2, etb.Ji, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        vf9Var.addView(textView2, vxe.e(-2, -2, 17));
        this.h1 = vf9Var;
        vf9Var.setBackground(null);
        vf9Var.setText(ue6.M0(2131745925, null));
        g4f.a(vf9Var);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView(vf9Var, vxe.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
