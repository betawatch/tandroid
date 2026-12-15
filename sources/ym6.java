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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ym6 extends pwa {
    public GoogleSignInAccount E;
    public final /* synthetic */ io6 F;
    public final t28 a;
    public final EditTextBoldCursor b;
    public final TextView c;
    public final dd6 d;
    public final TextView e;
    public final jo6 f;
    public final db9 h;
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
    public ym6(io6 io6Var, Context context) {
        super(context);
        int i;
        this.F = io6Var;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        db9 db9Var = new db9(context);
        this.h = db9Var;
        db9Var.f(R.raw.tsv_setup_mail, ov7.E1, ov7.E1, null);
        db9Var.setAutoRepeat(false);
        frameLayout.addView(db9Var, x2f.e(ov7.E1, ov7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, x2f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                zu2.r(textView, 1, 18.0f);
                textView.setText(fi6.M0(io6Var.G != 3 ? 2131751079 : 2131754434, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                dd6 dd6Var = new dd6(context, null);
                this.d = dd6Var;
                dd6Var.setTextSize(1, 14.0f);
                dd6Var.setGravity(17);
                dd6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                dd6Var.setText(fi6.M0(2131754435, null));
                addView(dd6Var, x2f.t(-2, -2, 1, 32, 8, 32, 0));
                t28 t28Var = new t28(context, null);
                this.a = t28Var;
                t28Var.setText(fi6.M0(io6Var.G != 3 ? 2131742264 : 2131742280, null));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.b = editTextBoldCursor;
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setImeOptions(268435461);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(33);
                editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 11));
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                t28Var.e(editTextBoldCursor);
                t28Var.addView(editTextBoldCursor, x2f.e(-1, -2, 48));
                editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
                addView(t28Var, x2f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setGravity(3);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new w03((byte) 3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) fi6.M0(2131744955, null));
                textView2.setText(spannableStringBuilder);
                jo6 jo6Var = new jo6(context);
                this.f = jo6Var;
                addView(new Space(context), x2f.l(1.0f, 0, 0));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(textView2, x2f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
                frameLayout2.addView(jo6Var, x2f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
                jo6Var.setMeasureAfter(textView2);
                addView(frameLayout2, x2f.o(-1, -2));
                ym9.e(frameLayout2);
                frameLayout2.setOnClickListener(new og5(this, (byte) 26));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, x2f.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        zu2.r(textView3, 1, 18.0f);
        textView3.setText(fi6.M0(io6Var.G != 3 ? 2131751079 : 2131754434, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        dd6 dd6Var2 = new dd6(context, null);
        this.d = dd6Var2;
        dd6Var2.setTextSize(1, 14.0f);
        dd6Var2.setGravity(17);
        dd6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        dd6Var2.setText(fi6.M0(2131754435, null));
        addView(dd6Var2, x2f.t(-2, -2, 1, 32, 8, 32, 0));
        t28 t28Var2 = new t28(context, null);
        this.a = t28Var2;
        t28Var2.setText(fi6.M0(io6Var.G != 3 ? 2131742264 : 2131742280, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435461);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(33);
        editTextBoldCursor2.setOnFocusChangeListener(new cu0(this, (byte) 11));
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        t28Var2.e(editTextBoldCursor2);
        t28Var2.addView(editTextBoldCursor2, x2f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new t6(this, (byte) 16));
        addView(t28Var2, x2f.k(16.0f, 24.0f, 16.0f, 0.0f, -1, 58));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setGravity(3);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new w03((byte) 3), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131744955, null));
        textView22.setText(spannableStringBuilder2);
        jo6 jo6Var2 = new jo6(context);
        this.f = jo6Var2;
        addView(new Space(context), x2f.l(1.0f, 0, 0));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(textView22, x2f.d(-2, -2.0f, 83, 0.0f, 0.0f, 0.0f, 24.0f));
        frameLayout22.addView(jo6Var2, x2f.d(-2, 16.0f, 83, 0.0f, 0.0f, 0.0f, 70.0f));
        jo6Var2.setMeasureAfter(textView22);
        addView(frameLayout22, x2f.o(-1, -2));
        ym9.e(frameLayout22);
        frameLayout22.setOnClickListener(new og5(this, (byte) 26));
    }

    @Override // pwa
    public final boolean b() {
        return !this.F.k0;
    }

    @Override // pwa
    public String getHeaderName() {
        return fi6.M0(2131754434, "AddEmailTitle");
    }

    @Override // pwa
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
        io6 io6Var = this.F;
        if (googleSignInAccount2 != null) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            if (io6Var.G == 3) {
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
            i2 = ((e) io6Var).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(verifyemail, new uc5(this, bundle, verifyemail, (byte) 8), 10);
            return;
        }
        if (TextUtils.isEmpty(obj)) {
            n();
            return;
        }
        this.r = true;
        io6Var.C1(0, true);
        TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
        if (io6Var.G == 3) {
            sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
        } else {
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup2 = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup2.phone_number = this.x;
            tL_emailVerifyPurposeLoginSetup2.phone_code_hash = this.y;
            sendverifyemailcode.purpose = tL_emailVerifyPurposeLoginSetup2;
        }
        sendverifyemailcode.email = obj;
        i = ((e) io6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(sendverifyemailcode, new uc5(this, bundle, sendverifyemailcode, (byte) 9), 10);
    }

    @Override // pwa
    public final void j() {
        bm.g3(new xm6(this, (byte) 0), io6.C0);
    }

    @Override // pwa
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

    @Override // pwa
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

    @Override // pwa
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
        this.F.O1(editTextBoldCursor);
        editTextBoldCursor.requestFocus();
    }

    public final void n() {
        t28 t28Var = this.a;
        if (this.F.getParentActivity() == null) {
            return;
        }
        try {
            t28Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        this.b.requestFocus();
        io6.F1(t28Var, true);
        postDelayed(new xm6(this, (byte) 1), 300L);
    }

    @Override // pwa
    public final void updateColors() {
        int i = vxb.A6;
        this.c.setTextColor(vxb.v0(null, i, false));
        int v0 = vxb.v0(null, vxb.x6, false);
        dd6 dd6Var = this.d;
        dd6Var.setTextColor(v0);
        dd6Var.setLinkTextColor(vxb.v0(null, vxb.Rc, false));
        this.b.setTextColor(vxb.v0(null, i, false));
        this.e.setTextColor(vxb.v0(null, vxb.k6, false));
        this.f.updateColors();
        this.a.invalidate();
    }
}
