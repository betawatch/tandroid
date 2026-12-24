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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ys6 extends o6b {
    public final /* synthetic */ ev6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final yj9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final ab8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ys6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        this.H = ev6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.e = yj9Var;
        yj9Var.f(R.raw.tsv_setup_intro, j38.E1, j38.E1, null);
        yj9Var.setAutoRepeat(false);
        frameLayout.addView(yj9Var, mgf.e(j38.E1, j38.E1, 1));
        byte b = 8;
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, mgf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setText(xo6.M0(2131742146, null));
                textView.setGravity(17);
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setText(xo6.M0(2131748360, null));
                addView(textView2, mgf.t(-2, -2, 1, 12, 8, 12, 0));
                ab8 ab8Var = new ab8(context, null);
                this.y = ab8Var;
                ab8Var.setText(xo6.M0(2131751039, null));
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
                editTextBoldCursor.setInputType(j38.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!xo6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new qv0(this, b));
                ab8Var.e(editTextBoldCursor);
                ab8Var.addView(editTextBoldCursor, mgf.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 15));
                addView(ab8Var, mgf.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                dg9.q(textView3, 19, null, 2131750509);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(cn.M(2.0f), 1.0f);
                textView3.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, mgf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, mgf.r(-1, -1, 80));
                xh8.n(textView3);
                textView3.setOnClickListener(new r46(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, mgf.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(cn.o());
        textView4.setText(xo6.M0(2131742146, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView4, mgf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        textView22.setText(xo6.M0(2131748360, null));
        addView(textView22, mgf.t(-2, -2, 1, 12, 8, 12, 0));
        ab8 ab8Var2 = new ab8(context, null);
        this.y = ab8Var2;
        ab8Var2.setText(xo6.M0(2131751039, null));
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
        editTextBoldCursor2.setInputType(j38.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!xo6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new qv0(this, b));
        ab8Var2.e(editTextBoldCursor2);
        ab8Var2.addView(editTextBoldCursor2, mgf.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 15));
        addView(ab8Var2, mgf.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        dg9.q(textView32, 19, null, 2131750509);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(cn.M(2.0f), 1.0f);
        textView32.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, mgf.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, mgf.r(-1, -1, 80));
        xh8.n(textView32);
        textView32.setOnClickListener(new r46(this, context, (byte) 11));
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override // o6b
    public final void d() {
        this.h = false;
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131748362, "LoginPassword");
    }

    @Override // o6b
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.H.getParentActivity() == null) {
                return;
            }
            ev6.U1(this.y, true);
        } else {
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new pc6(this, obj, (byte) 28));
        }
    }

    @Override // o6b
    public final void j() {
        cn.h3(new u46(this, (byte) 17), ev6.G0);
    }

    @Override // o6b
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

    @Override // o6b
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

    @Override // o6b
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

    @Override // o6b
    public final void updateColors() {
        int i = l8c.A6;
        this.d.setTextColor(l8c.v0(null, i, false));
        this.b.setTextColor(l8c.v0(null, l8c.x6, false));
        int v0 = l8c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(l8c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(l8c.v0(null, l8c.B6, false));
        this.c.setTextColor(l8c.v0(null, l8c.k6, false));
        this.y.f();
    }
}
