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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vh6 extends xqa {
    public final /* synthetic */ ak6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final s59 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final nx7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vh6(ak6 ak6Var, Context context) {
        super(context);
        int i;
        this.E = ak6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        s59 s59Var = new s59(context);
        this.e = s59Var;
        s59Var.f(R.raw.tsv_setup_intro, lq7.E1, lq7.E1, null);
        s59Var.setAutoRepeat(false);
        frameLayout.addView(s59Var, rwe.e(lq7.E1, lq7.E1, 1));
        byte b = 8;
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, rwe.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hl.o());
                textView.setText(xd6.M0(2131742353, null));
                textView.setGravity(17);
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(textView, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                textView2.setText(xd6.M0(2131748470, null));
                addView(textView2, rwe.t(-2, -2, 1, 12, 8, 12, 0));
                nx7 nx7Var = new nx7(context, null);
                this.y = nx7Var;
                nx7Var.setText(xd6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(hl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = hl.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(lq7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!xd6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new ts0(this, b));
                nx7Var.e(editTextBoldCursor);
                nx7Var.addView(editTextBoldCursor, rwe.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 13));
                addView(nx7Var, rwe.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                jl9.p(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(hl.M(2.0f), 1.0f);
                textView3.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, rwe.r(-1, -1, 80));
                er9.c(textView3);
                textView3.setOnClickListener(new yx5(this, context, b));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, rwe.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(hl.o());
        textView4.setText(xd6.M0(2131742353, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView4, rwe.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(hl.M(2.0f), 1.0f);
        textView22.setText(xd6.M0(2131748470, null));
        addView(textView22, rwe.t(-2, -2, 1, 12, 8, 12, 0));
        nx7 nx7Var2 = new nx7(context, null);
        this.y = nx7Var2;
        nx7Var2.setText(xd6.M0(2131751073, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(hl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = hl.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(lq7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!xd6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new ts0(this, b));
        nx7Var2.e(editTextBoldCursor2);
        nx7Var2.addView(editTextBoldCursor2, rwe.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new j(this, (byte) 13));
        addView(nx7Var2, rwe.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        jl9.p(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(hl.M(2.0f), 1.0f);
        textView32.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, rwe.r(-1, -1, 80));
        er9.c(textView32);
        textView32.setOnClickListener(new yx5(this, context, b));
    }

    @Override // xqa
    public final boolean b() {
        return true;
    }

    @Override // xqa
    public final boolean c(boolean z) {
        this.h = false;
        this.E.x1(true, true);
        this.f = null;
        return true;
    }

    @Override // xqa
    public final void d() {
        this.h = false;
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131748472, "LoginPassword");
    }

    @Override // xqa
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            ak6.D1(this.y, true);
        } else {
            this.h = true;
            this.E.A1(0, true);
            Utilities.e.c(new f66(this, obj, (byte) 15));
        }
    }

    @Override // xqa
    public final void j() {
        hl.e3(new hb6(this, (byte) 6), ak6.A0);
    }

    @Override // xqa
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

    @Override // xqa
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

    @Override // xqa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            hl.u1(editTextBoldCursor);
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

    @Override // xqa, qrb
    public final void updateColors() {
        int i = xrb.G6;
        this.d.setTextColor(xrb.w0(null, i, false));
        this.b.setTextColor(xrb.w0(null, xrb.D6, false));
        int w0 = xrb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(xrb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(xrb.w0(null, xrb.H6, false));
        this.c.setTextColor(xrb.w0(null, xrb.q6, false));
        this.y.f();
    }
}
