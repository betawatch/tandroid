// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class vhc extends e {
    public fva E;
    public ValueAnimator F;
    public boolean G;
    public e7 H;
    public boolean I;
    public int J;
    public boolean K;
    public final ArrayList L;
    public boolean M;
    public boolean N;
    public final byte O;
    public String P;
    public String Q;
    public String R;
    public boolean S;
    public boolean T;
    public TL_account.Password U;
    public byte[] V;
    public long W;
    public byte[] X;
    public boolean Y;
    public boolean Z;
    public hb9 a;
    public String a0;
    public TextView b;
    public f83 b0;
    public TextView c;
    public eb9[] c0;
    public lza d;
    public nhc d0;
    public TextView e;
    public final Runnable e0;
    public TextView f;
    public final Runnable f0;
    public oc6 g0;
    public TextView h;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public wl6 s;
    public k7a w;
    public u1 x;
    public ama y;

    /* JADX WARN: Multi-variable type inference failed */
    public vhc(int i, int i2, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new nhc(this, (byte) 8);
        this.f0 = new nhc(this, (byte) 0);
        this.currentAccount = i;
        this.O = i2;
        this.U = password;
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.U == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new phc(this, (byte) 0), 10);
            }
        }
    }

    public static TextView f0(Context context) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ii6.a0 ? 5 : 3) | 16);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(textView, eyb.k6, null);
        textView.setBackground(eyb.K0(false));
        return textView;
    }

    public final void A0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.n.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.n.setText("");
        }
        bm.D3(5.0f, this.r, null);
    }

    public final void B0() {
        TL_account.Password password = this.U;
        if (password.has_recovery) {
            this.R = "";
            F0(false);
            return;
        }
        vhc vhcVar = new vhc(this.currentAccount, 3, password);
        vhcVar.K = this.K;
        vhcVar.E0(this.V, this.W, this.X, this.Z);
        vhcVar.P = this.P;
        vhcVar.Q = this.Q;
        ArrayList arrayList = this.L;
        ArrayList arrayList2 = vhcVar.L;
        arrayList2.addAll(arrayList);
        arrayList2.add(this);
        vhcVar.Y = this.Y;
        vhcVar.J = this.J;
        presentFragment(vhcVar);
    }

    public final void D0() {
        if (getParentActivity() != null) {
            byte b = 0;
            switch (this.O) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        A0(false);
                        break;
                    } else if (this.n.getText().toString().equals(this.P) || this.O != 1) {
                        vhc vhcVar = new vhc(this.currentAccount, this.O == 0 ? (byte) 1 : (byte) 2, this.U);
                        vhcVar.K = this.K;
                        vhcVar.P = this.n.getText().toString();
                        vhcVar.E0(this.V, this.W, this.X, this.Z);
                        vhcVar.a0 = this.a0;
                        vhcVar.L.addAll(this.L);
                        vhcVar.L.add(this);
                        vhcVar.Y = this.Y;
                        vhcVar.J = this.J;
                        presentFragment(vhcVar);
                        break;
                    } else {
                        bm.D3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), ii6.M0(2131747088, null), 0).show();
                            break;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.Q = obj;
                    if (!obj.equalsIgnoreCase(this.P)) {
                        B0();
                        break;
                    } else {
                        try {
                            Toast.makeText(getParentActivity(), ii6.M0(2131747090, null), 0).show();
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                        }
                        A0(false);
                        break;
                    }
                case 3:
                    if (!this.Z && this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                        K0();
                    }
                    String obj2 = this.n.getText().toString();
                    this.R = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            F0(false);
                            break;
                        }
                    }
                    A0(false);
                    break;
                case 4:
                    String code = this.s.getCode();
                    TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
                    tL_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new u2b(this, code, (byte) 18), 10);
                    break;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new phc(this, r1), 10);
                    y0();
                    break;
                case 6:
                    TL_account.Password password = this.U;
                    if (password != null) {
                        vhc vhcVar2 = new vhc(this.currentAccount, 0, password);
                        vhcVar2.K = this.K;
                        vhcVar2.Y = this.Y;
                        vhcVar2.J = this.J;
                        presentFragment(vhcVar2, true);
                        break;
                    } else {
                        y0();
                        this.N = true;
                        break;
                    }
                case 7:
                    if (!this.Y) {
                        if (!this.K) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.B0(this.U, this.V, this.W, this.X);
                            twoStepVerificationActivity.Y = this.J;
                            presentFragment(twoStepVerificationActivity, true);
                            oc6 oc6Var = this.g0;
                            if (oc6Var != null) {
                                bm.f3(oc6Var);
                                this.g0 = null;
                                break;
                            }
                        } else {
                            Bundle j = zu2.j("afterSignup", true);
                            zp6 zp6Var = new zp6();
                            zp6Var.u0(j);
                            presentFragment(zp6Var, true);
                            break;
                        }
                    } else {
                        finishFragment();
                        break;
                    }
                    break;
                case 8:
                    if (this.U != null) {
                        String obj3 = this.n.getText().toString();
                        if (obj3.length() != 0) {
                            byte[] j1 = bm.j1(obj3);
                            y0();
                            Utilities.e.b(new qhc(this, j1, b));
                            break;
                        } else {
                            A0(false);
                            break;
                        }
                    } else {
                        y0();
                        this.N = true;
                        break;
                    }
                case 9:
                    finishFragment();
                    break;
            }
        }
    }

    public final void E0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.V = bArr;
        this.X = bArr2;
        this.W = j;
        this.Z = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(boolean z) {
        TL_account.Password password;
        TL_account.updatePasswordSettings updatepasswordsettings;
        byte b = 3;
        if (z && this.T && this.U.has_password) {
            y0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new phc(this, b));
            return;
        }
        String str = this.P;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            glc.h(this.currentAccount).t();
            this.X = null;
            if (this.T) {
                passwordinputsettings.flags = 2;
                passwordinputsettings.email = "";
            } else {
                passwordinputsettings.flags = 3;
                passwordinputsettings.hint = "";
                passwordinputsettings.new_password_hash = new byte[0];
                passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
                passwordinputsettings.email = "";
            }
        } else {
            String str3 = this.Q;
            if (str3 == null && (password = this.U) != null) {
                str3 = password.hint;
                this.Q = str3;
            }
            if (str3 == null) {
                this.Q = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                passwordinputsettings.flags |= 1;
                passwordinputsettings.hint = str2;
                passwordinputsettings.new_algo = this.U.new_algo;
            }
            if (this.R.length() > 0) {
                passwordinputsettings.flags |= 2;
                passwordinputsettings.email = this.R.trim();
            }
        }
        if (this.a0 != null) {
            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
            tL_auth_recoverPassword.code = this.a0;
            tL_auth_recoverPassword.new_settings = passwordinputsettings;
            tL_auth_recoverPassword.flags |= 1;
            updatepasswordsettings = tL_auth_recoverPassword;
        } else {
            TL_account.updatePasswordSettings updatepasswordsettings2 = new TL_account.updatePasswordSettings();
            byte[] bArr = this.V;
            if (bArr == null || bArr.length == 0 || (z && this.T)) {
                updatepasswordsettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            updatepasswordsettings2.new_settings = passwordinputsettings;
            updatepasswordsettings = updatepasswordsettings2;
        }
        TL_account.updatePasswordSettings updatepasswordsettings3 = updatepasswordsettings;
        y0();
        Utilities.e.b(new jh7((Object) this, (Object) updatepasswordsettings3, z, (Object) str, (Object) passwordinputsettings, (byte) 23));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        if (r0.l0 != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(boolean z) {
        if (this.O != 0) {
            return;
        }
        nhc nhcVar = this.d0;
        if (nhcVar != null) {
            bm.r(nhcVar);
        }
        eb9 animatedDrawable = this.a.getAnimatedDrawable();
        if (!z) {
            eb9[] eb9VarArr = this.c0;
            if (animatedDrawable != eb9VarArr[0]) {
                if (animatedDrawable != eb9VarArr[1]) {
                    if (this.n.length() == 0) {
                        if (animatedDrawable != null) {
                        }
                    }
                    nhc nhcVar2 = new nhc(this, (byte) 3);
                    this.d0 = nhcVar2;
                    bm.g3(nhcVar2, Utilities.b.nextInt(2000) + 5000);
                }
            }
        }
        int nextInt = Utilities.b.nextInt() % 2;
        hb9 hb9Var = this.a;
        eb9[] eb9VarArr2 = this.c0;
        if (nextInt == 0) {
            hb9Var.setAnimation(eb9VarArr2[0]);
            this.c0[0].P(true, 0.0f);
        } else {
            hb9Var.setAnimation(eb9VarArr2[1]);
            this.c0[1].P(true, 0.0f);
        }
        if (!z) {
            this.a.d();
        }
        nhc nhcVar22 = new nhc(this, (byte) 3);
        this.d0 = nhcVar22;
        bm.g3(nhcVar22, Utilities.b.nextInt(2000) + 5000);
    }

    public final void H0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void I0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131742405, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.G(this.J, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ii6.M0(2131743491, null), null);
        alertDialog$Builder.g(ii6.M0(2131750548, null), new ohc(this, (byte) 0));
        gzb.X((TextView) alertDialog$Builder.o().d(-2), eyb.k7, null);
    }

    public final void J0() {
        if (this.c == null || this.simpleActionBar == null) {
            return;
        }
        boolean z = this.w.getScrollY() > this.c.getBottom() - bm.M(8.0f);
        if (z != this.G) {
            this.G = z;
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = 1.0f;
            float f2 = 0.0f;
            if (!z) {
                f2 = 1.0f;
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new wjb(this, (byte) 16));
            this.F.setDuration(150L);
            this.F.start();
        }
    }

    public final void K0() {
        TextView textView;
        if (this.y == null) {
            return;
        }
        this.y.setVisibility(this.e.getVisibility() == 0 || this.h.getVisibility() == 0 || ((textView = this.f) != null && textView.getVisibility() == 0) ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        char c;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new thc(this));
        final byte b = 1;
        final byte b2 = 0;
        byte b3 = this.O;
        if (b3 == 5) {
            this.simpleActionBar.D().a(0, R.drawable.ic_ab_other).g(1, ii6.M0(2131754943, null));
        }
        final byte b4 = 2;
        if (!h0()) {
            fva C = this.simpleActionBar.C(2, ii6.M0(2131747896, null), null, null);
            this.E = C;
            if (b3 == 5 || b3 == 4) {
                C.c(false, false);
            } else if (b3 != 2) {
                C.a(false, false);
            }
        }
        TextView f0 = f0(context);
        this.h = f0;
        f0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
            public final /* synthetic */ vhc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                byte b6 = 1;
                vhc vhcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = vhcVar.O;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    vhcVar.B0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                String M0 = ii6.M0(2131742272, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                deVar.S = ii6.M0(2131742273, null);
                                alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                vhcVar.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    break;
                                }
                            }
                        } else {
                            vhcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = vhcVar.a0;
                            vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (vhcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = vhcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = vhcVar.J;
                            vhcVar.presentFragment(twoStepVerificationActivity, true);
                            oc6 oc6Var = vhcVar.g0;
                            if (oc6Var != null) {
                                bm.f3(oc6Var);
                                vhcVar.g0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        vhcVar.D0();
                        break;
                    case 3:
                        byte b8 = vhcVar.O;
                        vhcVar.M = true;
                        TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = vhcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(-1);
                                eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var = vhcVar.c0[3];
                                if (animatedDrawable != eb9Var) {
                                    vhcVar.a.setAnimation(eb9Var);
                                    vhcVar.c0[3].J(18, false, false);
                                }
                                vhcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(18);
                                eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var2 = vhcVar.c0[3];
                                if (animatedDrawable2 != eb9Var2) {
                                    vhcVar.a.setAnimation(eb9Var2);
                                }
                                vhcVar.c0[3].P(false, 0.0f);
                                vhcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        vhcVar.M = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                        alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                        String M02 = ii6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = ii6.M0(2131745713, null);
                        vhcVar.showDialog(deVar2);
                        break;
                    default:
                        vhcVar.i0();
                        break;
                }
            }
        });
        hb9 hb9Var = new hb9(context);
        this.a = hb9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hb9Var.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b3 == 2 && bm.P1()) {
            this.a.setVisibility(8);
        } else if (!h0()) {
            hb9 hb9Var2 = this.a;
            Point point = bm.q;
            hb9Var2.setVisibility(point.x > point.y ? 8 : 0);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i = eyb.A6;
        gzb.X(textView2, i, null);
        this.c.setGravity(1);
        this.c.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        lza lzaVar = new lza(context);
        this.d = lzaVar;
        lzaVar.setTag(-33024);
        gzb.X(this.d, eyb.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(bm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        TextView f02 = f0(context);
        this.e = f02;
        f02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
            public final /* synthetic */ vhc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b;
                byte b6 = 1;
                vhc vhcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = vhcVar.O;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    vhcVar.B0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                String M0 = ii6.M0(2131742272, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                deVar.S = ii6.M0(2131742273, null);
                                alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                vhcVar.showDialog(deVar);
                                TextView textView3 = (TextView) deVar.d(-1);
                                if (textView3 != null) {
                                    gzb.X(textView3, eyb.k7, null);
                                    break;
                                }
                            }
                        } else {
                            vhcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = vhcVar.a0;
                            vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (vhcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = vhcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = vhcVar.J;
                            vhcVar.presentFragment(twoStepVerificationActivity, true);
                            oc6 oc6Var = vhcVar.g0;
                            if (oc6Var != null) {
                                bm.f3(oc6Var);
                                vhcVar.g0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        vhcVar.D0();
                        break;
                    case 3:
                        byte b8 = vhcVar.O;
                        vhcVar.M = true;
                        TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = vhcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(-1);
                                eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var = vhcVar.c0[3];
                                if (animatedDrawable != eb9Var) {
                                    vhcVar.a.setAnimation(eb9Var);
                                    vhcVar.c0[3].J(18, false, false);
                                }
                                vhcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(18);
                                eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var2 = vhcVar.c0[3];
                                if (animatedDrawable2 != eb9Var2) {
                                    vhcVar.a.setAnimation(eb9Var2);
                                }
                                vhcVar.c0[3].P(false, 0.0f);
                                vhcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        vhcVar.M = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                        alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                        String M02 = ii6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = ii6.M0(2131745713, null);
                        vhcVar.showDialog(deVar2);
                        break;
                    default:
                        vhcVar.i0();
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.b.setGravity(17);
        gzb.X(this.b, eyb.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(bm.o());
        this.b.setBackground(wxb.f(eyb.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
            public final /* synthetic */ vhc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                byte b6 = 1;
                vhc vhcVar = this.b;
                switch (b5) {
                    case 0:
                        byte b7 = vhcVar.O;
                        if (b7 != 0) {
                            if (b7 != 3) {
                                if (b7 == 2) {
                                    vhcVar.B0();
                                    break;
                                }
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                String M0 = ii6.M0(2131742272, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                deVar.S = ii6.M0(2131742273, null);
                                alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                vhcVar.showDialog(deVar);
                                TextView textView32 = (TextView) deVar.d(-1);
                                if (textView32 != null) {
                                    gzb.X(textView32, eyb.k7, null);
                                    break;
                                }
                            }
                        } else {
                            vhcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = vhcVar.a0;
                            vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b6));
                            break;
                        }
                        break;
                    case 1:
                        if (vhcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = vhcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = vhcVar.J;
                            vhcVar.presentFragment(twoStepVerificationActivity, true);
                            oc6 oc6Var = vhcVar.g0;
                            if (oc6Var != null) {
                                bm.f3(oc6Var);
                                vhcVar.g0 = null;
                                break;
                            }
                        }
                        break;
                    case 2:
                        vhcVar.D0();
                        break;
                    case 3:
                        byte b8 = vhcVar.O;
                        vhcVar.M = true;
                        TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = vhcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(-1);
                                eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var = vhcVar.c0[3];
                                if (animatedDrawable != eb9Var) {
                                    vhcVar.a.setAnimation(eb9Var);
                                    vhcVar.c0[3].J(18, false, false);
                                }
                                vhcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                vhcVar.c0[3].L(18);
                                eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                eb9 eb9Var2 = vhcVar.c0[3];
                                if (animatedDrawable2 != eb9Var2) {
                                    vhcVar.a.setAnimation(eb9Var2);
                                }
                                vhcVar.c0[3].P(false, 0.0f);
                                vhcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        vhcVar.M = false;
                        break;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                        alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                        String M02 = ii6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = ii6.M0(2131745713, null);
                        vhcVar.showDialog(deVar2);
                        break;
                    default:
                        vhcVar.i0();
                        break;
                }
            }
        });
        byte b5 = 6;
        if (b3 == 6 || b3 == 7 || b3 == 9) {
            c = 2;
            this.c.setTypeface(bm.o());
            this.c.setTextSize(1, 24.0f);
        } else {
            c = 2;
            this.c.setTypeface(bm.o());
            this.c.setTextSize(1, 20.0f);
        }
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        u1Var.setOrientation(1);
        k7a k7aVar = new k7a(context, this.x, this.resourceProvider, false);
        this.w = k7aVar;
        k7aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (h0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, j3f.r(-2, -2, 1));
            this.x.addView(this.c, j3f.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, j3f.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), j3f.o(-1, 82));
            lib libVar = new lib(b5, context, this);
            libVar.addView(this.w, j3f.c(-1.0f, -1));
            libVar.addView(this.b, j3f.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = libVar;
        } else {
            ka1 ka1Var = new ka1((byte) 10, context, this);
            ka1Var.addView(this.w);
            this.w.M.add(new nhc(this, b5));
            this.x.addView(this.a, j3f.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, j3f.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, j3f.t(-1, -2, 49, 0, 8, 0, 0));
            byte b6 = 20;
            this.x.addView(new Space(context), j3f.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            gzb.v(this.n, eyb.f6, null);
            gzb.X(this.n, i, null);
            gzb.D(this.n, eyb.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(bm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new t6(this, (byte) 29));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, j3f.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.H = e7Var;
            e7Var.setImageResource(R.drawable.msg_message);
            this.H.setScaleType(scaleType);
            this.H.setContentDescription(ii6.M0(2131743490, null));
            e7 e7Var2 = this.H;
            int i2 = eyb.c6;
            gzb.R(e7Var2, eyb.c0(eyb.v0(null, i2, false), 1, -1), null, gzb.M(i2), null);
            gzb.s(this.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
            bm.W3(this.H, false, 0.1f, true, false);
            final byte b7 = 3;
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
                public final /* synthetic */ vhc b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b7;
                    byte b62 = 1;
                    vhc vhcVar = this.b;
                    switch (b52) {
                        case 0:
                            byte b72 = vhcVar.O;
                            if (b72 != 0) {
                                if (b72 != 3) {
                                    if (b72 == 2) {
                                        vhcVar.B0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                    String M0 = ii6.M0(2131742272, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M0;
                                    deVar.S = ii6.M0(2131742273, null);
                                    alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                    vhcVar.showDialog(deVar);
                                    TextView textView32 = (TextView) deVar.d(-1);
                                    if (textView32 != null) {
                                        gzb.X(textView32, eyb.k7, null);
                                        break;
                                    }
                                }
                            } else {
                                vhcVar.y0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = vhcVar.a0;
                                vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b62));
                                break;
                            }
                            break;
                        case 1:
                            if (vhcVar.O == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.X = true;
                                twoStepVerificationActivity.E = vhcVar.U;
                                twoStepVerificationActivity.F = false;
                                twoStepVerificationActivity.Y = vhcVar.J;
                                vhcVar.presentFragment(twoStepVerificationActivity, true);
                                oc6 oc6Var = vhcVar.g0;
                                if (oc6Var != null) {
                                    bm.f3(oc6Var);
                                    vhcVar.g0 = null;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            vhcVar.D0();
                            break;
                        case 3:
                            byte b8 = vhcVar.O;
                            vhcVar.M = true;
                            TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                    vhcVar.c0[3].L(-1);
                                    eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                    eb9 eb9Var = vhcVar.c0[3];
                                    if (animatedDrawable != eb9Var) {
                                        vhcVar.a.setAnimation(eb9Var);
                                        vhcVar.c0[3].J(18, false, false);
                                    }
                                    vhcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b8 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                    vhcVar.c0[3].L(18);
                                    eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                    eb9 eb9Var2 = vhcVar.c0[3];
                                    if (animatedDrawable2 != eb9Var2) {
                                        vhcVar.a.setAnimation(eb9Var2);
                                    }
                                    vhcVar.c0[3].P(false, 0.0f);
                                    vhcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = vhcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            vhcVar.M = false;
                            break;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                            String M02 = ii6.M0(2131745732, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = ii6.M0(2131745713, null);
                            vhcVar.showDialog(deVar2);
                            break;
                        default:
                            vhcVar.i0();
                            break;
                    }
                }
            });
            linearLayout.addView(this.H, j3f.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new uhc(this, b2));
            this.r.addView(linearLayout, j3f.e(-1, -2, 16));
            this.x.addView(this.r, j3f.o(-1, -2));
            f83 f83Var = new f83(context);
            this.b0 = f83Var;
            f83Var.setVisibility(8);
            ka1Var.addView(this.b0);
            wl6 wl6Var = new wl6((byte) 3, context, this);
            this.s = wl6Var;
            wl6Var.setTag(-33024);
            this.s.b(6, 1);
            for (zm2 zm2Var : this.s.f) {
                zm2Var.setShowSoftInputOnFocusCompat(!g0());
                zm2Var.addTextChangedListener(new db2(this));
                zm2Var.setOnFocusChangeListener(new cu0(this, b6));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, j3f.t(-2, -2, 1, 0, 4, 0, 8));
            ama amaVar = new ama(context, (qs9) null);
            this.y = amaVar;
            this.x.addView(amaVar, j3f.o(-1, -2));
            this.x.addView(this.e, j3f.o(-1, 50));
            if (b3 == 4) {
                TextView f03 = f0(context);
                this.f = f03;
                f03.setText(ii6.M0(2131745715, null));
                this.x.addView(this.f, j3f.o(-1, 50));
                final byte b8 = 4;
                this.f.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
                    public final /* synthetic */ vhc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 1;
                        vhc vhcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = vhcVar.O;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            vhcVar.B0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                        String M0 = ii6.M0(2131742272, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = M0;
                                        deVar.S = ii6.M0(2131742273, null);
                                        alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                        vhcVar.showDialog(deVar);
                                        TextView textView32 = (TextView) deVar.d(-1);
                                        if (textView32 != null) {
                                            gzb.X(textView32, eyb.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    vhcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = vhcVar.a0;
                                    vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (vhcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = vhcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = vhcVar.J;
                                    vhcVar.presentFragment(twoStepVerificationActivity, true);
                                    oc6 oc6Var = vhcVar.g0;
                                    if (oc6Var != null) {
                                        bm.f3(oc6Var);
                                        vhcVar.g0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                vhcVar.D0();
                                break;
                            case 3:
                                byte b82 = vhcVar.O;
                                vhcVar.M = true;
                                TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                        vhcVar.c0[3].L(-1);
                                        eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                        eb9 eb9Var = vhcVar.c0[3];
                                        if (animatedDrawable != eb9Var) {
                                            vhcVar.a.setAnimation(eb9Var);
                                            vhcVar.c0[3].J(18, false, false);
                                        }
                                        vhcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                        vhcVar.c0[3].L(18);
                                        eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                        eb9 eb9Var2 = vhcVar.c0[3];
                                        if (animatedDrawable2 != eb9Var2) {
                                            vhcVar.a.setAnimation(eb9Var2);
                                        }
                                        vhcVar.c0[3].P(false, 0.0f);
                                        vhcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = vhcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                vhcVar.M = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                                String M02 = ii6.M0(2131745732, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = ii6.M0(2131745713, null);
                                vhcVar.showDialog(deVar2);
                                break;
                            default:
                                vhcVar.i0();
                                break;
                        }
                    }
                });
            }
            this.x.addView(this.h, j3f.o(-1, 50));
            this.fragmentView = ka1Var;
        }
        gzb.h(eyb.U6, null, this.fragmentView);
        switch (b3) {
            case 0:
            case 1:
                if (this.U.has_password) {
                    this.simpleActionBar.setTitle(ii6.M0(2131746853, null));
                    this.c.setText(ii6.M0(2131746853, null));
                } else {
                    String M0 = ii6.M0(b3 == 0 ? 2131751664 : 2131746055, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.a0)) {
                    this.h.setVisibility(0);
                    this.h.setText(ii6.M0(2131742274, null));
                }
                this.n.setHint(ii6.M0(b3 == 0 ? 2131751075 : 2131746055, null));
                this.n.setContentDescription(ii6.M0(b3 == 0 ? 2131751075 : 2131746055, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(sv7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.I = b3 == 0;
                bm.W3(this.H, false, 0.1f, true, false);
                eb9[] eb9VarArr = new eb9[7];
                this.c0 = eb9VarArr;
                eb9VarArr[0] = new eb9(R.raw.tsv_setup_monkey_idle1, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[1] = new eb9(R.raw.tsv_setup_monkey_idle2, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[c] = new eb9(R.raw.tsv_monkey_close, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[3] = new eb9(R.raw.tsv_setup_monkey_peek, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[4] = new eb9(R.raw.tsv_setup_monkey_close_and_peek_to_idle, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[5] = new eb9(R.raw.tsv_setup_monkey_close_and_peek, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[6] = new eb9(R.raw.tsv_setup_monkey_tracking, bm.M(120.0f), bm.M(120.0f), true, null);
                eb9 eb9Var = this.c0[6];
                eb9Var.h = true;
                eb9Var.L(19);
                this.c0[c].O(97, this.f0);
                G0(true);
                if (b3 == 1) {
                    nhc nhcVar = this.d0;
                    if (nhcVar != null) {
                        bm.r(nhcVar);
                    }
                    this.a.setAnimation(this.c0[6]);
                    this.a.d();
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor2 = this.n;
                    ArrayList arrayList = editTextBoldCursor2.g1;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        TextWatcher textWatcher = (TextWatcher) obj;
                        textWatcher.beforeTextChanged("", 0, editTextBoldCursor2.length(), editTextBoldCursor2.length());
                        textWatcher.onTextChanged(editTextBoldCursor2.getText(), 0, editTextBoldCursor2.length(), editTextBoldCursor2.length());
                        textWatcher.afterTextChanged(editTextBoldCursor2.getText());
                    }
                    G0(true);
                    break;
                }
            case 2:
                this.simpleActionBar.setTitle(ii6.M0(2131747086, null));
                this.h.setVisibility(0);
                this.h.setText(ii6.M0(2131742274, null));
                this.c.setText(ii6.M0(2131747086, null));
                this.d.setText(ii6.M0(2131747085, null));
                this.d.setVisibility(0);
                this.n.setHint(ii6.M0(2131747084, null));
                this.n.setContentDescription(ii6.M0(2131747084, null));
                this.n.setImeOptions(268435461);
                this.a.f(R.raw.tsv_setup_hint, sv7.E1, sv7.E1, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(ii6.M0(2131745986, null));
                if (!this.Z) {
                    this.h.setText(ii6.M0(2131742274, null));
                }
                this.c.setText(ii6.M0(2131745986, null));
                this.d.setText(ii6.M0(2131745987, null));
                this.d.setVisibility(0);
                this.n.setHint(ii6.M0(2131747018, null));
                this.n.setContentDescription(ii6.M0(2131747018, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(R.raw.tsv_setup_email_sent, sv7.E1, sv7.E1, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(ii6.M0(2131747079, null));
                this.c.setText(ii6.M0(2131747079, null));
                this.b0.setVisibility(0);
                this.r.setVisibility(8);
                String str = this.U.email_unconfirmed_pattern;
                String str2 = str != null ? str : "";
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    xwb xwbVar = new xwb();
                    xwbVar.a |= 256;
                    xwbVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    xwbVar.c = i4;
                    valueOf.setSpan(new ywb(xwbVar, 0), indexOf, i4, 0);
                }
                this.d.setText(bm.n0(ii6.M0(2131745719, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, sv7.E1, sv7.E1, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(ii6.M0(2131743177, null));
                this.c.setText(ii6.M0(2131743177, null));
                this.r.setVisibility(8);
                this.b0.setVisibility(0);
                lza lzaVar2 = this.d;
                String str3 = this.U.email_unconfirmed_pattern;
                lzaVar2.setText(ii6.a0("EmailPasswordConfirmText2", null, 2131751158, str3 != null ? str3 : ""));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(ii6.M0(2131745760, null));
                final byte b9 = 5;
                this.h.setOnClickListener(new View.OnClickListener(this) { // from class: mhc
                    public final /* synthetic */ vhc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 1;
                        vhc vhcVar = this.b;
                        switch (b52) {
                            case 0:
                                byte b72 = vhcVar.O;
                                if (b72 != 0) {
                                    if (b72 != 3) {
                                        if (b72 == 2) {
                                            vhcVar.B0();
                                            break;
                                        }
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                                        String M02 = ii6.M0(2131742272, null);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = M02;
                                        deVar.S = ii6.M0(2131742273, null);
                                        alertDialog$Builder.j(ii6.M0(2131742274, null), new ohc(vhcVar, (byte) 2));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                        vhcVar.showDialog(deVar);
                                        TextView textView32 = (TextView) deVar.d(-1);
                                        if (textView32 != null) {
                                            gzb.X(textView32, eyb.k7, null);
                                            break;
                                        }
                                    }
                                } else {
                                    vhcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = vhcVar.a0;
                                    vhcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new phc(vhcVar, b62));
                                    break;
                                }
                                break;
                            case 1:
                                if (vhcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = vhcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = vhcVar.J;
                                    vhcVar.presentFragment(twoStepVerificationActivity, true);
                                    oc6 oc6Var = vhcVar.g0;
                                    if (oc6Var != null) {
                                        bm.f3(oc6Var);
                                        vhcVar.g0 = null;
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                vhcVar.D0();
                                break;
                            case 3:
                                byte b82 = vhcVar.O;
                                vhcVar.M = true;
                                TransformationMethod transformationMethod = vhcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = vhcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    gzb.s(vhcVar.H, eyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                        vhcVar.c0[3].L(-1);
                                        eb9 animatedDrawable = vhcVar.a.getAnimatedDrawable();
                                        eb9 eb9Var2 = vhcVar.c0[3];
                                        if (animatedDrawable != eb9Var2) {
                                            vhcVar.a.setAnimation(eb9Var2);
                                            vhcVar.c0[3].J(18, false, false);
                                        }
                                        vhcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    gzb.s(vhcVar.H, eyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b82 == 0 && vhcVar.n.length() > 0 && vhcVar.n.hasFocus()) {
                                        vhcVar.c0[3].L(18);
                                        eb9 animatedDrawable2 = vhcVar.a.getAnimatedDrawable();
                                        eb9 eb9Var22 = vhcVar.c0[3];
                                        if (animatedDrawable2 != eb9Var22) {
                                            vhcVar.a.setAnimation(eb9Var22);
                                        }
                                        vhcVar.c0[3].P(false, 0.0f);
                                        vhcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = vhcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                vhcVar.M = false;
                                break;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vhcVar.getParentActivity());
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(ii6.M0(2131745757, null), new ohc(vhcVar, (byte) 1));
                                String M022 = ii6.M0(2131745732, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M022;
                                deVar2.U = ii6.M0(2131745713, null);
                                vhcVar.showDialog(deVar2);
                                break;
                            default:
                                vhcVar.i0();
                                break;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(R.raw.tsv_setup_mail, sv7.E1, sv7.E1, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(ii6.M0(2131743489, null));
                this.d.setText(ii6.M0(2131745182, null));
                this.b.setText(ii6.M0(2131743491, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.tsv_setup_intro, sv7.V1, sv7.V1, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(ii6.M0(2131743493, null));
                this.d.setText(ii6.M0(2131743492, null));
                if (this.Y) {
                    this.b.setText(ii6.M0(2131743495, null));
                } else {
                    boolean z = this.K;
                    TextView textView4 = this.b;
                    if (z) {
                        textView4.setText(ii6.M0(2131751730, null));
                    } else {
                        textView4.setText(ii6.M0(2131743494, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_allset, sv7.p2, sv7.p2, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(ii6.M0(2131746859, null));
                this.c.setText(ii6.M0(2131746859, null));
                this.d.setText(ii6.M0(2131752119, null));
                this.d.setVisibility(0);
                this.e.setText(ii6.M0(2131750545, null));
                this.e.setVisibility(0);
                this.n.setHint(ii6.M0(2131748444, null));
                this.n.setContentDescription(ii6.M0(2131748444, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(sv7.M1);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(R.raw.wallet_science, sv7.E1, sv7.E1, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(ii6.M0(2131752118, null));
                this.d.setText(ii6.M0(2131752117, null));
                this.b.setText(ii6.M0(2131752120, null));
                this.d.setVisibility(0);
                this.a.f(R.raw.wallet_perfect, sv7.V1, sv7.V1, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor3 = this.n;
        if (editTextBoldCursor3 != null) {
            editTextBoldCursor3.addTextChangedListener(new uhc(this, b));
        }
        K0();
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    public final void e0(Runnable runnable) {
        int i = 0;
        while (true) {
            wl6 wl6Var = this.s;
            zm2[] zm2VarArr = wl6Var.f;
            if (i >= zm2VarArr.length) {
                wl6Var.postDelayed(new apb((Object) this, (Object) runnable, (byte) 27), (zm2VarArr.length * 75) + 350);
                return;
            } else {
                zm2 zm2Var = zm2VarArr[i];
                zm2Var.postDelayed(new c78(zm2Var, (byte) 1), i * 75);
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.J < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            super.finishFragment();
            return;
        }
        Bundle j = zu2.j("afterSignup", true);
        zp6 zp6Var = new zp6();
        zp6Var.u0(j);
        presentFragment(zp6Var, true);
    }

    public final boolean g0() {
        byte b = this.O;
        if ((b != 5 && b != 4) || bm.R1()) {
            return false;
        }
        Point point = bm.q;
        return point.x < point.y && !bm.D1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k7a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.n, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
        return arrayList;
    }

    public final boolean h0() {
        byte b = this.O;
        return b == 6 || b == 9 || b == 7;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        byte b = this.O;
        return b == 7 || b == 9;
    }

    public final void i0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new eh2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131745759, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ii6.M0(2131743489, null);
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        showDialog(deVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.J < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final /* synthetic */ void j0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        sv7.f(this.currentAccount).k(sv7.r0, new Object[0]);
        finishFragment();
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            if (!TwoStepVerificationActivity.c0(password, false)) {
                dk.u0(getParentActivity(), ii6.M0(2131743378, null), true);
                return;
            }
            this.T = !TextUtils.isEmpty(this.U.email_unconfirmed_pattern);
            TwoStepVerificationActivity.g0(this.U);
            if (!this.S && this.Y) {
                TL_account.Password password2 = this.U;
                if (password2.has_password) {
                    TLRPC.PasswordKdfAlgo passwordKdfAlgo = password2.current_algo;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
                    byte[] bArr = password2.secure_random;
                    String str = password2.has_recovery ? "1" : null;
                    String str2 = password2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.T && passwordKdfAlgo != null) {
                        sv7.f(this.currentAccount).k(sv7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.N) {
                x0();
                D0();
            }
            sv7.f(this.currentAccount).k(sv7.s0, this.U);
        }
    }

    public final /* synthetic */ void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.g0(password);
            sv7.f(this.currentAccount).k(sv7.s0, this.U);
            D0();
        }
    }

    public final void m0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new phc(this, (byte) 4), 8);
            return;
        }
        x0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(ii6.M0(2131752116, null));
            gzb.X(this.d, eyb.j7, null);
            A0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            H0(ii6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            H0(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void n0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.U.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? c1a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        u2b u2bVar = new u2b(this, c, (byte) 19);
        TL_account.Password password = this.U;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            u2bVar.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = c1a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, u2bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        u2bVar.run(null, tL_error2);
    }

    public final void o0(String str) {
        vhc vhcVar = new vhc(this.currentAccount, 0, this.U);
        vhcVar.K = this.K;
        vhcVar.L.addAll(this.L);
        vhcVar.L.add(this);
        vhcVar.a0 = str;
        vhcVar.J = this.J;
        presentFragment(vhcVar, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.J < 0 || this.parentLayout.getFragmentStack().size() != 1) {
            if (z) {
                finishFragment();
            }
            return true;
        }
        if (!z) {
            return false;
        }
        I0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.a != null) {
            if (this.O == 2 && bm.P1()) {
                this.a.setVisibility(8);
            } else if (!h0()) {
                hb9 hb9Var = this.a;
                Point point = bm.q;
                hb9Var.setVisibility(point.x > point.y ? 8 : 0);
            }
        }
        f83 f83Var = this.b0;
        if (f83Var != null) {
            f83Var.setVisibility(g0() ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = false;
        nhc nhcVar = this.d0;
        if (nhcVar != null) {
            bm.r(nhcVar);
            this.d0 = null;
        }
        if (this.c0 != null) {
            int i = 0;
            while (true) {
                eb9[] eb9VarArr = this.c0;
                if (i >= eb9VarArr.length) {
                    break;
                }
                eb9VarArr[i].y(false);
                i++;
            }
            this.c0 = null;
        }
        bm.B2(getParentActivity(), this.classGuid);
        if (g0()) {
            bm.C2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.S = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.S = false;
        bm.Y2(getParentActivity(), this.classGuid);
        if (g0()) {
            bm.Z2(getParentActivity(), this.classGuid);
            bm.w1(this.fragmentView);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !g0()) {
                bm.g3(new nhc(this, (byte) 1), 200L);
            }
            wl6 wl6Var = this.s;
            if (wl6Var == null || wl6Var.getVisibility() != 0) {
                return;
            }
            bm.g3(new nhc(this, (byte) 2), 200L);
        }
    }

    public final void p0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        sv7 f = sv7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password = this.U;
        f.k(sv7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.R, this.Q, null, this.P);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.U;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.B0(password2, this.V, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        sv7.f(this.currentAccount).k(sv7.s0, this.U);
        oc6 oc6Var = this.g0;
        if (oc6Var != null) {
            bm.f3(oc6Var);
            this.g0 = null;
        }
    }

    public final void q0() {
        byte b = 4;
        if (this.U.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ii6.M0(2131747473, null), new ohc(this, b));
            boolean z = this.U.has_recovery;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.U = ii6.M0(2131742271, null);
            } else {
                deVar.U = ii6.M0(2131742270, null);
            }
            deVar.S = ii6.M0(2131742255, null);
            Dialog showDialog = showDialog(deVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TL_account.Password password = this.U;
        password.has_password = true;
        password.has_recovery = true;
        password.email_unconfirmed_pattern = "";
        vhc vhcVar = new vhc(7, password);
        vhcVar.K = this.K;
        vhcVar.E0(this.V, this.W, this.X, this.Z);
        vhcVar.L.addAll(arrayList);
        vhcVar.Y = this.Y;
        vhcVar.J = this.J;
        presentFragment(vhcVar, true);
        sv7 f = sv7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password2 = this.U;
        f.k(sv7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.R, this.Q, null, this.P);
        sv7.f(this.currentAccount).k(sv7.s0, this.U);
    }

    public final void r0(TLRPC.TL_error tL_error) {
        x0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.U;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.B0(password, this.V, this.W, this.X);
            twoStepVerificationActivity.Y = this.J;
            presentFragment(twoStepVerificationActivity, true);
            sv7.f(this.currentAccount).k(sv7.t0, new Object[0]);
            oc6 oc6Var = this.g0;
            if (oc6Var != null) {
                bm.f3(oc6Var);
                this.g0 = null;
            }
        }
    }

    public final /* synthetic */ void s0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.g0(password);
            F0(z);
            sv7.f(this.currentAccount).k(sv7.s0, this.U);
        }
    }

    public final void t0(byte[] bArr) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password = this.U;
        password.has_password = true;
        if (!password.has_recovery) {
            password.has_recovery = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
        TL_account.Password password2 = this.U;
        if (bArr == null) {
            bArr = this.V;
        }
        twoStepVerificationActivity.B0(password2, bArr, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        sv7.f(this.currentAccount).k(sv7.s0, this.U);
        oc6 oc6Var = this.g0;
        if (oc6Var != null) {
            bm.f3(oc6Var);
            this.g0 = null;
        }
    }

    public final void u0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new fa1((byte) 11, this, z), 8);
            return;
        }
        x0();
        int i = sv7.r0;
        ArrayList arrayList = this.L;
        if (tL_error != null) {
            if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
                if ("EMAIL_INVALID".equals(tL_error.text)) {
                    H0(ii6.M0(R.string.AppName, null), ii6.M0(2131747087, null));
                    return;
                }
                if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                    H0(ii6.M0(R.string.AppName, null), ii6.M0(2131751159, null));
                    return;
                } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    H0(ii6.M0(R.string.AppName, null), tL_error.text);
                    return;
                } else {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    H0(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                    return;
                }
            }
            sv7.f(this.currentAccount).k(i, new Object[0]);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((e) arrayList.get(i2)).removeSelfFromStack();
            }
            sv7 f = sv7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password2 = this.U;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
            byte[] bArr2 = password2.secure_random;
            String str2 = this.R;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr2, str2, this.Q, str2, this.P);
            TL_account.Password password3 = this.U;
            password3.email_unconfirmed_pattern = this.R;
            vhc vhcVar = new vhc(5, password3);
            vhcVar.K = this.K;
            vhcVar.E0(bArr != null ? bArr : this.V, this.W, this.X, this.Z);
            vhcVar.Y = this.Y;
            vhcVar.J = this.J;
            presentFragment(vhcVar, true);
            return;
        }
        if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
            getMessagesController().w4(0L, "VALIDATE_PASSWORD");
            int i3 = sv7.s0;
            if (z) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((e) arrayList.get(i4)).removeSelfFromStack();
                }
                sv7.f(this.currentAccount).k(sv7.t0, new Object[0]);
                sv7.f(this.currentAccount).k(i3, new Object[0]);
                finishFragment();
                return;
            }
            if (getParentActivity() != null) {
                if (this.U.has_password) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(ii6.M0(2131747473, null), new y0a(this, bArr, (byte) 20));
                    de deVar = alertDialog$Builder.a;
                    if (str == null && (password = this.U) != null && password.has_password) {
                        deVar.U = ii6.M0(2131742270, null);
                    } else {
                        deVar.U = ii6.M0(2131742261, null);
                    }
                    deVar.S = ii6.M0(2131742255, null);
                    Dialog showDialog = showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                }
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ((e) arrayList.get(i5)).removeSelfFromStack();
                }
                TL_account.Password password4 = this.U;
                password4.has_password = true;
                if (!password4.has_recovery) {
                    password4.has_recovery = !TextUtils.isEmpty(password4.email_unconfirmed_pattern);
                }
                if (this.Y) {
                    sv7.f(this.currentAccount).k(i, new Object[0]);
                }
                vhc vhcVar2 = new vhc(7, this.U);
                vhcVar2.K = this.K;
                vhcVar2.E0(bArr != null ? bArr : this.V, this.W, this.X, this.Z);
                vhcVar2.Y = this.Y;
                vhcVar2.J = this.J;
                presentFragment(vhcVar2, true);
                sv7.f(this.currentAccount).k(i3, this.U);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLObject tLObject, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        if (tLObject instanceof TL_account.updatePasswordSettings) {
            TL_account.updatePasswordSettings updatepasswordsettings = (TL_account.updatePasswordSettings) tLObject;
            if (updatepasswordsettings.password == null) {
                TL_account.Password password = this.U;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                updatepasswordsettings.password = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? c1a.d(this.V, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
            }
        }
        if (z || str == null) {
            bArr = null;
            bArr2 = null;
        } else {
            byte[] j1 = bm.j1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.U.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = j1;
                bArr = c1a.c(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = j1;
                bArr = null;
            }
        }
        qi2 qi2Var = new qi2(this, z, bArr, str, passwordinputsettings, (byte) 5);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, qi2Var, 10);
            return;
        }
        if (str != null && (bArr3 = this.X) != null && bArr3.length == 32) {
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = this.U.new_secure_algo;
            if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                byte[] m = Utilities.m(bArr2, tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                byte[] bArr4 = new byte[32];
                System.arraycopy(m, 0, bArr4, 0, 32);
                byte[] bArr5 = new byte[16];
                System.arraycopy(m, 32, bArr5, 0, 16);
                byte[] bArr6 = new byte[32];
                System.arraycopy(this.X, 0, bArr6, 0, 32);
                Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = new TLRPC.TL_secureSecretSettings();
                passwordinputsettings.new_secure_settings = tL_secureSecretSettings;
                tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                tL_secureSecretSettings.secure_secret = bArr6;
                tL_secureSecretSettings.secure_secret_id = this.W;
                passwordinputsettings.flags |= 4;
            }
        }
        TLRPC.PasswordKdfAlgo passwordKdfAlgo3 = this.U.new_algo;
        if (!(passwordKdfAlgo3 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            qi2Var.run(null, tL_error);
            return;
        }
        if (str != null) {
            byte[] b = c1a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
            passwordinputsettings.new_password_hash = b;
            if (b == null) {
                TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                tL_error2.text = "ALGO_INVALID";
                qi2Var.run(null, tL_error2);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, qi2Var, 10);
    }

    public final /* synthetic */ void w0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void x0() {
        fva fvaVar = this.E;
        if (fvaVar != null) {
            fvaVar.b(false);
        }
    }

    public final void y0() {
        fva fvaVar;
        if (getParentActivity() == null || getParentActivity().isFinishing() || (fvaVar = this.E) == null) {
            return;
        }
        fvaVar.b(true);
    }

    public final void z0() {
        for (zm2 zm2Var : this.s.f) {
            zm2Var.setText("");
            zm2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        bm.D3(8.0f, this.s, new nhc(this, (byte) 5));
    }

    public void C0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vhc(int i, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new nhc(this, (byte) 8);
        this.f0 = new nhc(this, (byte) 0);
        this.O = i;
        this.U = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new phc(this, (byte) 0), 10);
        } else {
            this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
    }
}
