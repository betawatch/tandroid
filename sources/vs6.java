// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vs6 extends p5b {
    public final /* synthetic */ bv6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final yi9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final da8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vs6(bv6 bv6Var, Context context) {
        super(context);
        int i;
        this.H = bv6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yi9 yi9Var = new yi9(context);
        this.e = yi9Var;
        yi9Var.f(R.raw.tsv_setup_intro, v28.E1, v28.E1, null);
        yi9Var.setAutoRepeat(false);
        frameLayout.addView(yi9Var, eff.e(v28.E1, v28.E1, 1));
        byte b = 8;
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, eff.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setText(uo6.M0(2131742149, null));
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, eff.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setText(uo6.M0(2131748363, null));
                addView(textView2, eff.t(-2, -2, 1, 12, 8, 12, 0));
                da8 da8Var = new da8(context, null);
                this.y = da8Var;
                da8Var.setText(uo6.M0(2131751039, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(cn.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = cn.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(v28.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!uo6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new pv0(this, b));
                da8Var.e(editTextBoldCursor);
                da8Var.addView(editTextBoldCursor, eff.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 15));
                addView(da8Var, eff.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                hd9.p(textView3, 19, null, 2131750509);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(cn.M(2.0f), 1.0f);
                textView3.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, eff.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, eff.r(-1, -1, 80));
                xg8.n(textView3);
                textView3.setOnClickListener(new o46(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, eff.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(cn.o());
        textView4.setText(uo6.M0(2131742149, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView4, eff.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setText(uo6.M0(2131748363, null));
        addView(textView22, eff.t(-2, -2, 1, 12, 8, 12, 0));
        da8 da8Var2 = new da8(context, null);
        this.y = da8Var2;
        da8Var2.setText(uo6.M0(2131751039, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(cn.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = cn.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(v28.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!uo6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new pv0(this, b));
        da8Var2.e(editTextBoldCursor2);
        da8Var2.addView(editTextBoldCursor2, eff.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 15));
        addView(da8Var2, eff.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        hd9.p(textView32, 19, null, 2131750509);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(cn.M(2.0f), 1.0f);
        textView32.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, eff.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, eff.r(-1, -1, 80));
        xg8.n(textView32);
        textView32.setOnClickListener(new o46(this, context, (byte) 11));
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override // p5b
    public final void d() {
        this.h = false;
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131748365, "LoginPassword");
    }

    @Override // p5b
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            bv6.U1(this.y, true);
        } else {
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new mc6(this, obj, (byte) 28));
        }
    }

    @Override // p5b
    public final void j() {
        cn.h3(new q46(this, (byte) 19), bv6.G0);
    }

    @Override // p5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("passview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("passview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // p5b
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("passview_code", obj);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("passview_params", bundle2);
        }
    }

    @Override // p5b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            cn.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            this.n = TL_account.Password.TLdeserialize(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        TL_account.Password password = this.n;
        if (password == null || TextUtils.isEmpty(password.hint)) {
            editTextBoldCursor.setHint((CharSequence) null);
        } else {
            editTextBoldCursor.setHint(this.n.hint);
        }
    }

    @Override // p5b
    public final void updateColors() {
        int i = d7c.A6;
        this.d.setTextColor(d7c.v0(null, i, false));
        this.b.setTextColor(d7c.v0(null, d7c.x6, false));
        int v0 = d7c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(d7c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(d7c.v0(null, d7c.B6, false));
        this.c.setTextColor(d7c.v0(null, d7c.k6, false));
        this.y.f();
    }
}
