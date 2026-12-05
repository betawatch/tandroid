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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yj6 extends hua {
    public final /* synthetic */ dm6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final x89 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final q08 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yj6(dm6 dm6Var, Context context) {
        super(context);
        int i;
        this.E = dm6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.e = x89Var;
        x89Var.f(R.raw.tsv_setup_intro, rt7.E1, rt7.E1, null);
        x89Var.setAutoRepeat(false);
        frameLayout.addView(x89Var, j0f.e(rt7.E1, rt7.E1, 1));
        byte b = 8;
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pl.o());
                textView.setText(ag6.M0(2131742302, null));
                textView.setGravity(17);
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setText(ag6.M0(2131748467, null));
                addView(textView2, j0f.t(-2, -2, 1, 12, 8, 12, 0));
                q08 q08Var = new q08(context, null);
                this.y = q08Var;
                q08Var.setText(ag6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.a = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(pl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setMaxLines(1);
                int M = pl.M(16.0f);
                editTextBoldCursor.setPadding(M, M, M, M);
                editTextBoldCursor.setInputType(rt7.M1);
                editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                editTextBoldCursor.setTypeface(Typeface.DEFAULT);
                editTextBoldCursor.setGravity(!ag6.a0 ? 5 : 3);
                editTextBoldCursor.setOnFocusChangeListener(new st0(this, b));
                q08Var.e(editTextBoldCursor);
                q08Var.addView(editTextBoldCursor, j0f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 12));
                addView(q08Var, j0f.t(-1, -2, 1, 16, 32, 16, 0));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                io9.p(textView3, 19, null, 2131750543);
                textView3.setTextSize(1, 15.0f);
                textView3.setLineSpacing(pl.M(2.0f), 1.0f);
                textView3.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView3, j0f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, j0f.r(-1, -1, 80));
                du9.d(textView3);
                textView3.setOnClickListener(new cy5(this, context, (byte) 9));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j0f.e(-1, -2, 1));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        textView4.setTextSize(1, 18.0f);
        textView4.setTypeface(pl.o());
        textView4.setText(ag6.M0(2131742302, null));
        textView4.setGravity(17);
        textView4.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView4, j0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.b = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        textView22.setText(ag6.M0(2131748467, null));
        addView(textView22, j0f.t(-2, -2, 1, 12, 8, 12, 0));
        q08 q08Var2 = new q08(context, null);
        this.y = q08Var2;
        q08Var2.setText(ag6.M0(2131751073, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(pl.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 18.0f);
        editTextBoldCursor2.setMaxLines(1);
        int M2 = pl.M(16.0f);
        editTextBoldCursor2.setPadding(M2, M2, M2, M2);
        editTextBoldCursor2.setInputType(rt7.M1);
        editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor2.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor2.setGravity(!ag6.a0 ? 5 : 3);
        editTextBoldCursor2.setOnFocusChangeListener(new st0(this, b));
        q08Var2.e(editTextBoldCursor2);
        q08Var2.addView(editTextBoldCursor2, j0f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new s6(this, (byte) 12));
        addView(q08Var2, j0f.t(-1, -2, 1, 16, 32, 16, 0));
        TextView textView32 = new TextView(context);
        this.c = textView32;
        io9.p(textView32, 19, null, 2131750543);
        textView32.setTextSize(1, 15.0f);
        textView32.setLineSpacing(pl.M(2.0f), 1.0f);
        textView32.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView32, j0f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, j0f.r(-1, -1, 80));
        du9.d(textView32);
        textView32.setOnClickListener(new cy5(this, context, (byte) 9));
    }

    @Override // hua
    public final boolean b() {
        return true;
    }

    @Override // hua
    public final boolean c(boolean z) {
        this.h = false;
        this.E.y1(true, true);
        this.f = null;
        return true;
    }

    @Override // hua
    public final void e() {
        this.h = false;
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131748469, "LoginPassword");
    }

    @Override // hua
    public final void h(String str) {
        if (this.h || this.n == null) {
            return;
        }
        String obj = this.a.getText().toString();
        if (obj.length() == 0) {
            if (this.E.getParentActivity() == null) {
                return;
            }
            dm6.E1(this.y, true);
        } else {
            this.h = true;
            this.E.B1(0, true);
            Utilities.e.b(new e86(this, obj, (byte) 16));
        }
    }

    @Override // hua
    public final void j() {
        pl.f3(new ka6(this, (byte) 9), dm6.A0);
    }

    @Override // hua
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

    @Override // hua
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

    @Override // hua
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            pl.v1(editTextBoldCursor);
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

    @Override // hua
    public final void updateColors() {
        int i = lvb.G6;
        this.d.setTextColor(lvb.w0(null, i, false));
        this.b.setTextColor(lvb.w0(null, lvb.D6, false));
        int w0 = lvb.w0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setCursorColor(lvb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(lvb.w0(null, lvb.H6, false));
        this.c.setTextColor(lvb.w0(null, lvb.q6, false));
        this.y.f();
    }
}
