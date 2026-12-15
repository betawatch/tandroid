// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ym6 extends twa implements iu5 {
    public final TextView E;
    public String F;
    public String G;
    public boolean H;
    public Bundle I;
    public boolean J;
    public final eb9 K;
    public final eb9 L;
    public boolean M;
    public final ju5 N;
    public TLRPC.FileLocation O;
    public TLRPC.FileLocation P;
    public final /* synthetic */ lo6 Q;
    public final y28 a;
    public final y28 b;
    public final EditTextBoldCursor c;
    public final EditTextBoldCursor d;
    public final vc0 e;
    public final ad0 f;
    public final n91 h;
    public final oj1 n;
    public final pj1 r;
    public AnimatorSet s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym6(lo6 lo6Var, Context context) {
        super(context);
        this.Q = lo6Var;
        final byte b = 0;
        this.J = false;
        final byte b2 = 1;
        this.M = true;
        setOrientation(1);
        ju5 ju5Var = new ju5(0, false, false);
        this.N = ju5Var;
        ju5Var.I = true;
        ju5Var.K = false;
        ju5Var.H = false;
        ju5Var.L = false;
        ju5Var.a = lo6Var;
        ju5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, j3f.r(78, 78, 1));
        ad0 ad0Var = new ad0((ayb) null);
        this.f = ad0Var;
        vc0 vc0Var = new vc0((byte) 7, context, this);
        this.e = vc0Var;
        vc0Var.setRoundRadius(bm.M(64.0f));
        ad0Var.f(13);
        ad0Var.j(5L, null, null, null);
        vc0Var.setImageDrawable(ad0Var);
        frameLayout.addView(vc0Var, j3f.c(-1.0f, -1));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        n91 n91Var = new n91(this, context, paint, (byte) 13);
        this.h = n91Var;
        frameLayout.addView(n91Var, j3f.c(-1.0f, -1));
        n91Var.setOnClickListener(new View.OnClickListener(this) { // from class: tm6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        oj1 oj1Var = ym6Var.n;
                        eb9 eb9Var = ym6Var.K;
                        ym6Var.N.n(ym6Var.O != null, new ml6(ym6Var, (byte) 1), new o1(ym6Var, (byte) 26), 0);
                        ym6Var.M = false;
                        oj1Var.setAnimation(eb9Var);
                        eb9Var.I(0);
                        eb9Var.L(43);
                        oj1Var.d();
                        break;
                    default:
                        if (ym6Var.Q.W.getTag() == null) {
                            ym6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        eb9 eb9Var = new eb9(R.raw.camera, bm.M(70.0f), bm.M(70.0f), false, null);
        this.K = eb9Var;
        this.L = new eb9(R.raw.camera_wait, bm.M(70.0f), bm.M(70.0f), false, null);
        oj1 oj1Var = new oj1((byte) 4, context, this);
        this.n = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        oj1Var.setAnimation(eb9Var);
        oj1Var.setEnabled(false);
        oj1Var.setClickable(false);
        frameLayout.addView(oj1Var, j3f.c(-1.0f, -1));
        oj1Var.addOnAttachStateChangeListener(new xm6(this));
        pj1 pj1Var = new pj1((iu5) this, context, (byte) 2);
        this.r = pj1Var;
        pj1Var.setSize(bm.M(30.0f));
        pj1Var.setProgressColor(-1);
        frameLayout.addView(pj1Var, j3f.c(-1.0f, -1));
        o(false);
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setText(ii6.M0(2131745980, null));
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setGravity(1);
        addView(textView, j3f.t(-2, -2, 1, 8, 12, 8, 0));
        TextView textView2 = new TextView(context);
        this.w = textView2;
        textView2.setText(ii6.M0(2131745981, "RegisterText2"));
        textView2.setGravity(1);
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, j3f.t(-2, -2, 1, 8, 6, 8, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        addView(frameLayout2, j3f.k(8.0f, 21.0f, 8.0f, 0.0f, -1, -2));
        y28 y28Var = new y28(context, null);
        this.a = y28Var;
        y28Var.setText(ii6.M0(2131750648, null));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435461);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(TLObject.FLAG_13);
        editTextBoldCursor.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: um6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        y28 y28Var2 = ym6Var.a;
                        f = z ? 1.0f : 0.0f;
                        y28Var2.b(f, f, true);
                        break;
                    default:
                        y28 y28Var3 = ym6Var.b;
                        f = z ? 1.0f : 0.0f;
                        y28Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        y28Var.e(editTextBoldCursor);
        y28Var.addView(editTextBoldCursor, j3f.e(-1, -2, 48));
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vm6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        ym6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        ym6Var.h(null);
                        return true;
                }
            }
        });
        y28 y28Var2 = new y28(context, null);
        this.b = y28Var2;
        y28Var2.setText(ii6.M0(2131748750, null));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor2;
        editTextBoldCursor2.setCursorSize(bm.M(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setInputType(TLObject.FLAG_13);
        editTextBoldCursor2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: um6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                float f;
                byte b3 = b2;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        y28 y28Var22 = ym6Var.a;
                        f = z ? 1.0f : 0.0f;
                        y28Var22.b(f, f, true);
                        break;
                    default:
                        y28 y28Var3 = ym6Var.b;
                        f = z ? 1.0f : 0.0f;
                        y28Var3.b(f, f, true);
                        break;
                }
            }
        });
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        y28Var2.e(editTextBoldCursor2);
        y28Var2.addView(editTextBoldCursor2, j3f.e(-1, -2, 48));
        editTextBoldCursor2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vm6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i, KeyEvent keyEvent) {
                byte b3 = b2;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        if (i != 5) {
                            return false;
                        }
                        ym6Var.d.requestFocus();
                        return true;
                    default:
                        if (i != 6 && i != 5) {
                            return false;
                        }
                        ym6Var.h(null);
                        return true;
                }
            }
        });
        boolean P1 = bm.P1();
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean hasFocus2 = editTextBoldCursor2.hasFocus();
        frameLayout2.removeAllViews();
        if (P1) {
            LinearLayout linearLayout = new LinearLayout(lo6Var.getParentActivity());
            linearLayout.setOrientation(0);
            y28Var.setText(ii6.M0(2131750647, null));
            y28Var2.setText(ii6.M0(2131748749, null));
            linearLayout.addView(y28Var, j3f.m(1.0f, 0, -2, 0, 8, 0));
            linearLayout.addView(y28Var2, j3f.m(1.0f, 0, -2, 8, 0, 0));
            frameLayout2.addView(linearLayout);
            if (hasFocus) {
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
            } else if (hasFocus2) {
                editTextBoldCursor2.requestFocus();
                bm.H3(editTextBoldCursor2);
            }
        } else {
            y28Var.setText(ii6.M0(2131750648, null));
            y28Var2.setText(ii6.M0(2131748750, null));
            frameLayout2.addView(y28Var, j3f.d(-1, -2.0f, 48, 8.0f, 0.0f, 8.0f, 0.0f));
            frameLayout2.addView(y28Var2, j3f.d(-1, -2.0f, 48, 8.0f, 82.0f, 8.0f, 0.0f));
        }
        TextView textView3 = new TextView(context);
        this.x = textView3;
        textView3.setText(ii6.M0(2131752547, "CancelRegistration"));
        textView3.setGravity((ii6.a0 ? 5 : 3) | 1);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        textView3.setPadding(0, bm.M(24.0f), 0, 0);
        textView3.setVisibility(8);
        addView(textView3, j3f.t(-2, -2, (ii6.a0 ? 5 : 3) | 48, 0, 20, 0, 0));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: tm6
            public final /* synthetic */ ym6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ym6 ym6Var = this.b;
                switch (b3) {
                    case 0:
                        oj1 oj1Var2 = ym6Var.n;
                        eb9 eb9Var2 = ym6Var.K;
                        ym6Var.N.n(ym6Var.O != null, new ml6(ym6Var, (byte) 1), new o1(ym6Var, (byte) 26), 0);
                        ym6Var.M = false;
                        oj1Var2.setAnimation(eb9Var2);
                        eb9Var2.I(0);
                        eb9Var2.L(43);
                        oj1Var2.d();
                        break;
                    default:
                        if (ym6Var.Q.W.getTag() == null) {
                            ym6Var.c(false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        addView(frameLayout3, j3f.r(-1, -1, 83));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setMovementMethod(new xl((byte) 0));
        textView4.setTextSize(1, bm.P1() ? 13.0f : 14.0f);
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        textView4.setGravity(16);
        frameLayout3.addView(textView4, j3f.d(-2, 56.0f, 83, 14.0f, 0.0f, 70.0f, 32.0f));
        cn9.e(textView4);
        String M0 = ii6.M0(2131743753, "TermsOfServiceLogin");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new j41(this, (byte) 9), indexOf, lastIndexOf - 1, 33);
        }
        textView4.setText(spannableStringBuilder);
    }

    @Override // iu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new sz5(this, photoSize2, photoSize, (byte) 26));
    }

    @Override // twa
    public final boolean b() {
        return true;
    }

    @Override // twa
    public final boolean c(boolean z) {
        byte b = 0;
        lo6 lo6Var = this.Q;
        if (z) {
            lo6Var.z1(true, true);
            this.J = false;
            this.I = null;
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
        String M0 = ii6.M0(2131742405, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131754065, "AreYouSureRegistration");
        alertDialog$Builder.g(ii6.M0(2131744401, "Stop"), new sm6(this, b));
        alertDialog$Builder.j(ii6.M0(2131751730, "Continue"), null);
        lo6Var.showDialog(deVar);
        return false;
    }

    @Override // twa
    public final void d() {
        this.J = false;
    }

    @Override // iu5
    public final boolean e() {
        return true;
    }

    @Override // iu5
    public zl8 getCloseIntoObject() {
        return null;
    }

    @Override // twa
    public String getHeaderName() {
        return ii6.M0(2131742267, "YourName");
    }

    @Override // iu5
    public String getInitialSearchString() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // twa
    public final void h(String str) {
        TLRPC.TL_auth_signUp tL_auth_signUp;
        int i;
        if (this.J) {
            return;
        }
        lo6 lo6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = lo6Var.u0;
        if (tL_help_termsOfService != null && tL_help_termsOfService.popup) {
            p(true);
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor.length() == 0) {
            lo6.F1(this.a, true);
            return;
        }
        this.J = true;
        boolean z = this.H;
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        if (z) {
            TLRPC.TL_auth_firebasePnvSignUp tL_auth_firebasePnvSignUp = new TLRPC.TL_auth_firebasePnvSignUp();
            tL_auth_firebasePnvSignUp.first_name = editTextBoldCursor.getText().toString();
            tL_auth_firebasePnvSignUp.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_firebasePnvSignUp;
        } else {
            TLRPC.TL_auth_signUp tL_auth_signUp2 = new TLRPC.TL_auth_signUp();
            tL_auth_signUp2.phone_code_hash = this.G;
            tL_auth_signUp2.phone_number = this.F;
            tL_auth_signUp2.first_name = editTextBoldCursor.getText().toString();
            tL_auth_signUp2.last_name = editTextBoldCursor2.getText().toString();
            tL_auth_signUp = tL_auth_signUp2;
        }
        lo6Var.C1(0, true);
        i = ((e) lo6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_signUp, new tc((byte) 0), new hy4((Object) this, (byte) 16), 10);
    }

    @Override // twa
    public final void j() {
        TextView textView = this.y;
        if (textView != null) {
            if (this.Q.f) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.0f);
                textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(300L).setInterpolator(bm.F).start();
            }
        }
        EditTextBoldCursor editTextBoldCursor = this.c;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            bm.H3(editTextBoldCursor);
        }
        bm.g3(new ml6(this, (byte) 3), lo6.C0);
    }

    @Override // twa
    public final void k(Bundle bundle) {
        byte[] decode;
        Bundle bundle2 = bundle.getBundle("registerview_params");
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        try {
            String string = bundle.getString("terms");
            if (string != null && (decode = Base64.decode(string, 0)) != null) {
                SerializedData serializedData = new SerializedData(decode);
                this.Q.u0 = TLRPC.TL_help_termsOfService.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        String string2 = bundle.getString("registerview_first");
        if (string2 != null) {
            this.c.setText(string2);
        }
        String string3 = bundle.getString("registerview_last");
        if (string3 != null) {
            this.d.setText(string3);
        }
    }

    @Override // twa
    public final void l(Bundle bundle) {
        String obj = this.c.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("registerview_first", obj);
        }
        String obj2 = this.d.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("registerview_last", obj2);
        }
        lo6 lo6Var = this.Q;
        TLRPC.TL_help_termsOfService tL_help_termsOfService = lo6Var.u0;
        if (tL_help_termsOfService != null) {
            SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
            lo6Var.u0.serializeToStream(serializedData);
            bundle.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
            serializedData.cleanup();
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle("registerview_params", bundle2);
        }
    }

    @Override // twa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.c.setText("");
        this.d.setText("");
        this.F = bundle.getString("phoneFormated");
        this.G = bundle.getString("phoneHash");
        this.H = bundle.getBoolean("fromFirebasePhoneNumberVerification");
        this.I = bundle;
    }

    public final void n() {
        this.y.animate().alpha(0.0f).setDuration(150L).setStartDelay(0L).setInterpolator(bm.G).start();
    }

    public final void o(boolean z) {
        oj1 oj1Var = this.n;
        if (oj1Var == null) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        pj1 pj1Var = this.r;
        if (!z) {
            oj1Var.setAlpha(1.0f);
            oj1Var.setVisibility(0);
            pj1Var.setAlpha(0.0f);
            pj1Var.setVisibility(4);
            return;
        }
        this.s = new AnimatorSet();
        oj1Var.setVisibility(0);
        AnimatorSet animatorSet2 = this.s;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var, (Property<oj1, Float>) property, 1.0f), ObjectAnimator.ofFloat(pj1Var, (Property<pj1, Float>) property, 0.0f));
        this.s.setDuration(180L);
        this.s.addListener(new qx4((Object) this, (byte) 22));
        this.s.start();
    }

    public final void p(boolean z) {
        lo6 lo6Var = this.Q;
        if (lo6Var.u0 == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
        String M0 = ii6.M0(2131743754, "TermsOfService");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        if (z) {
            alertDialog$Builder.j(ii6.M0(2131754712, "Accept"), new sm6(this, (byte) 1));
            alertDialog$Builder.g(ii6.M0(2131751563, "Decline"), new sm6(this, (byte) 2));
        } else {
            alertDialog$Builder.j(ii6.M0(2131747473, "OK"), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lo6Var.u0.text);
        bb7.b(spannableStringBuilder, lo6Var.u0.entities, false, false, false, false, 0);
        deVar.U = spannableStringBuilder;
        lo6Var.showDialog(deVar);
    }

    @Override // twa
    public final void updateColors() {
        this.f.invalidateSelf();
        int i = eyb.A6;
        this.E.setTextColor(eyb.v0(null, i, false));
        int i2 = eyb.x6;
        this.w.setTextColor(eyb.v0(null, i2, false));
        int v0 = eyb.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.c;
        editTextBoldCursor.setTextColor(v0);
        int i3 = eyb.f6;
        editTextBoldCursor.setCursorColor(eyb.v0(null, i3, false));
        int v02 = eyb.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor2 = this.d;
        editTextBoldCursor2.setTextColor(v02);
        editTextBoldCursor2.setCursorColor(eyb.v0(null, i3, false));
        this.x.setTextColor(eyb.v0(null, eyb.k6, false));
        int v03 = eyb.v0(null, i2, false);
        TextView textView = this.y;
        textView.setTextColor(v03);
        textView.setLinkTextColor(eyb.v0(null, eyb.D6, false));
        this.a.f();
        this.b.f();
    }

    @Override // iu5
    public final boolean y() {
        return false;
    }

    @Override // iu5
    public final void J(float f) {
    }

    @Override // iu5
    public final void U() {
    }

    @Override // iu5
    public final void P(boolean z, boolean z2) {
    }
}
