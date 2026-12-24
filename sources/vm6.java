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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vm6 extends uya {
    public final /* synthetic */ cp6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final fd9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final n48 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vm6(cp6 cp6Var, Context context) {
        super(context);
        int i;
        this.E = cp6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fd9 fd9Var = new fd9(context);
        this.e = fd9Var;
        fd9Var.f(R.raw.tsv_setup_intro, xw7.E1, xw7.E1, null);
        fd9Var.setAutoRepeat(false);
        frameLayout.addView(fd9Var, n6f.e(xw7.E1, xw7.E1, 1));
        byte b = 8;
        if (!bm.Q1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n6f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setText(wi6.M0(2131742177, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, n6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setText(wi6.M0(2131748393, null));
                addView(textView2, n6f.t(-2, -2, 1, 12, 8, 12, 0));
                n48 n48Var = new n48(context, null);
                this.y = n48Var;
                n48Var.setText(wi6.M0(2131751072, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = bm.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(xw7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!wi6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new yt0(this, b));
                n48Var.e(editTextBoldCursor);
                n48Var.addView(editTextBoldCursor, n6f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 14));
                addView(n48Var, n6f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                nu9.q(textView3, 19, null, 2131750542);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, n6f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, n6f.r(-1, -1, 80));
                on9.b(textView3);
                textView3.setOnClickListener(new sy5(this, context, (byte) 11));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n6f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(bm.o());
        textView4.setText(wi6.M0(2131742177, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, n6f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setText(wi6.M0(2131748393, null));
        addView(textView22, n6f.t(-2, -2, 1, 12, 8, 12, 0));
        n48 n48Var2 = new n48(context, null);
        this.y = n48Var2;
        n48Var2.setText(wi6.M0(2131751072, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = bm.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(xw7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!wi6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new yt0(this, b));
        n48Var2.e(editTextBoldCursor2);
        n48Var2.addView(editTextBoldCursor2, n6f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 14));
        addView(n48Var2, n6f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        nu9.q(textView32, 19, null, 2131750542);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(bm.M(2.0f), 1.0f);
        textView32.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, n6f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, n6f.r(-1, -1, 80));
        on9.b(textView32);
        textView32.setOnClickListener(new sy5(this, context, (byte) 11));
    }

    @Override // uya
    public final boolean b() {
        return true;
    }

    @Override // uya
    public final boolean c(boolean z) {
        this.h = false;
        this.E.H1(true, true);
        this.f = null;
        return true;
    }

    @Override // uya
    public final void e() {
        this.h = false;
    }

    @Override // uya
    public String getHeaderName() {
        return wi6.M0(2131748395, "LoginPassword");
    }

    @Override // uya
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            cp6.N1(this.y, true);
        } else {
            this.h = true;
            this.E.K1(0, true);
            Utilities.e.b(new n86(this, obj, (byte) 20));
        }
    }

    @Override // uya
    public final void j() {
        bm.h3(new v86(this, (byte) 11), cp6.D0);
    }

    @Override // uya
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

    @Override // uya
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

    @Override // uya
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            bm.x1(editTextBoldCursor);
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

    @Override // uya
    public final void updateColors() {
        int i = p0c.A6;
        this.d.setTextColor(p0c.v0(null, i, false));
        this.b.setTextColor(p0c.v0(null, p0c.x6, false));
        int v0 = p0c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(p0c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(p0c.v0(null, p0c.B6, false));
        this.c.setTextColor(p0c.v0(null, p0c.k6, false));
        this.y.f();
    }
}
