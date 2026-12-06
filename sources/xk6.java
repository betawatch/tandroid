// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xk6 extends qua {
    public GoogleSignInAccount E;
    public final /* synthetic */ im6 F;
    public final x08 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final db6 d;
    public final TextView e;
    public final jm6 f;
    public final g99 h;
    public Bundle n;
    public boolean r;
    public String s;
    public String w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xk6(im6 im6Var, Context context) {
        super(context);
        int i;
        this.F = im6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.h = g99Var;
        g99Var.f(R.raw.tsv_setup_mail, yt7.E1, yt7.E1, null);
        g99Var.setAutoRepeat(false);
        frameLayout.addView(g99Var, n0f.e(yt7.E1, yt7.E1, 1));
        if (!ul.O1()) {
            Point point = ul.q;
            if (point.x <= point.y || ul.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                gu2.s(textView, 1, 18.0f);
                textView.setText(fg6.M0(im6Var.G != 3 ? 2131751078 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                db6 db6Var = new db6(context, null);
                this.d = db6Var;
                db6Var.setTextSize(1, 14.0f);
                db6Var.setGravity(17);
                db6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                db6Var.setText(fg6.M0(2131754435, null));
                addView(db6Var, n0f.t(-2, -2, 1, 32, 8, 32, 0));
                x08 x08Var = new x08(context, null);
                this.a = x08Var;
                x08Var.setText(fg6.M0(im6Var.G != 3 ? 2131742307 : 2131742323, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(ul.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                x08Var.e(editTextBoldCursor);
                x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 14));
                addView(x08Var, n0f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                textView2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, ul.M(9.0f), ul.M(18.0f), ul.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new h03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) fg6.M0(2131744994, null));
                textView2.setText(spannableStringBuilder);
                jm6 jm6Var = new jm6(context);
                this.f = jm6Var;
                addView(new Space(context), n0f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, n0f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(jm6Var, n0f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                jm6Var.setMeasureAfter(textView2);
                addView(frameLayout2, n0f.o(-1, -2));
                ou9.e(frameLayout2);
                frameLayout2.setOnClickListener(new bf5(this, (byte) 23));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n0f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        gu2.s(textView3, 1, 18.0f);
        textView3.setText(fg6.M0(im6Var.G != 3 ? 2131751078 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView3, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        db6 db6Var2 = new db6(context, null);
        this.d = db6Var2;
        db6Var2.setTextSize(1, 14.0f);
        db6Var2.setGravity(17);
        db6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
        db6Var2.setText(fg6.M0(2131754435, null));
        addView(db6Var2, n0f.t(-2, -2, 1, 32, 8, 32, 0));
        x08 x08Var2 = new x08(context, null);
        this.a = x08Var2;
        x08Var2.setText(fg6.M0(im6Var.G != 3 ? 2131742307 : 2131742323, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(ul.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new xt0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        x08Var2.e(editTextBoldCursor2);
        x08Var2.addView(editTextBoldCursor2, n0f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 14));
        addView(x08Var2, n0f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(ul.M(2.0f), 1.0f);
        textView22.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, ul.M(9.0f), ul.M(18.0f), ul.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new h03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131744994, null));
        textView22.setText(spannableStringBuilder2);
        jm6 jm6Var2 = new jm6(context);
        this.f = jm6Var2;
        addView(new Space(context), n0f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, n0f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(jm6Var2, n0f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        jm6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, n0f.o(-1, -2));
        ou9.e(frameLayout22);
        frameLayout22.setOnClickListener(new bf5(this, (byte) 23));
    }

    @Override // qua
    public final boolean b() {
        return !this.F.i0;
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131754434, "AddEmailTitle");
    }

    @Override // qua
    public final void h(String str) {
        int i;
        int i2;
        if (this.r) {
            return;
        }
        GoogleSignInAccount googleSignInAccount = this.E;
        String obj = googleSignInAccount != null ? googleSignInAccount.c : this.b.getText().toString();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.s);
        bundle.putString("ephone", this.w);
        bundle.putString("phoneFormated", this.x);
        bundle.putString("phoneHash", this.y);
        bundle.putString("email", obj);
        bundle.putBoolean("setup", true);
        GoogleSignInAccount googleSignInAccount2 = this.E;
        im6 im6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (im6Var.G == 3) {
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            } else {
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.x;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.y;
                verifyemail.purpose = tL_emailVerifyPurposeLoginSetup;
            }
            TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
            tL_emailVerificationGoogle.token = this.E.b;
            verifyemail.verification = tL_emailVerificationGoogle;
            this.E = null;
            i2 = ((e) im6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new ua5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        im6Var.B1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (im6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new ua5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // qua
    public final void j() {
        ul.f3(new wk6(this, (byte) 0), im6.A0);
    }

    @Override // qua
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailsetup_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailsetup_email");
        if (string != null) {
            this.b.setText(string);
        }
    }

    @Override // qua
    public final void l(Bundle bundle) {
        String obj = this.b.getText().toString();
        if (obj != null && obj.length() != 0) {
            bundle.putString("emailsetup_email", obj);
        }
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("emailsetup_params", bundle2);
        }
    }

    @Override // qua
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setText("");
        this.n = bundle;
        this.s = bundle.getString("phone");
        this.w = this.n.getString("ephone");
        this.x = this.n.getString("phoneFormated");
        this.y = this.n.getString("phoneHash");
        int i = (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) ? 0 : 8;
        this.f.setVisibility(i);
        this.e.setVisibility(i);
        this.F.M1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        x08 x08Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            x08Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        im6.E1(x08Var, true);
        postDelayed(new wk6(this, (byte) 1), 300L);
    }

    @Override // qua
    public final void updateColors() {
        int i = svb.G6;
        this.c.setTextColor(svb.x0(null, i, false));
        int x0 = svb.x0(null, svb.D6, false);
        db6 db6Var = this.d;
        db6Var.setTextColor(x0);
        db6Var.setLinkTextColor(svb.x0(null, svb.Xc, false));
        this.b.setTextColor(svb.x0(null, i, false));
        this.e.setTextColor(svb.x0(null, svb.q6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
