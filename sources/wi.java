// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wi extends vf9 {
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
        scrollView.addView(frameLayout, uxe.x(-1, -2, 51));
        u69 u69Var = new u69(context);
        u69Var.f(R.raw.report_police, nr7.E1, nr7.E1, null);
        u69Var.d();
        frameLayout.addView(u69Var, uxe.d(nr7.p2, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 24.0f);
        aub.X(textView, ctb.j5, d73Var);
        if (i == 0) {
            textView.setText(ve6.M0(2131745910, null));
        } else if (i == 6) {
            textView.setText(ve6.M0(2131745912, null));
        } else if (i == 1) {
            textView.setText(ve6.M0(2131745909, null));
        } else if (i == 2) {
            textView.setText(ve6.M0(2131745913, null));
        } else if (i == 5) {
            textView.setText(ve6.M0(2131745911, null));
        } else if (i == 100) {
            textView.setText(ve6.M0(2131745949, null));
        }
        TextView l = yo8.l(frameLayout, textView, uxe.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        aub.X(l, ctb.r5, d73Var);
        mm9.p(l, 1, null, 2131745936);
        frameLayout.addView(l, uxe.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        aub.D(editTextBoldCursor, ctb.H6, d73Var);
        int i2 = ctb.G6;
        aub.X(editTextBoldCursor, i2, d73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        aub.F(editTextBoldCursor, ctb.k6, ctb.l6, ctb.p7, d73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setGravity(ve6.a0 ? 5 : 3);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ve6.M0(2131745937, null));
        aub.l(editTextBoldCursor, 30, i2, d73Var);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, uxe.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        uf9 uf9Var = new uf9(context);
        View view = new View(context);
        uf9Var.a = view;
        view.setBackground(usb.f(ctb.Fi, 8.0f));
        uf9Var.addView(view, uxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        uf9Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        aub.X(textView2, ctb.Ji, d73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        uf9Var.addView(textView2, uxe.e(-2, -2, 17));
        this.h1 = uf9Var;
        uf9Var.setBackground(null);
        uf9Var.setText(ve6.M0(2131745927, null));
        f4f.a(uf9Var);
        view.setOnClickListener(new w0(this, i, (byte) 21));
        frameLayout.addView(uf9Var, uxe.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
