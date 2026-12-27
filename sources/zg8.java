// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class zg8 {
    public static void a(final int i, final fge fgeVar, final ex0 ex0Var, final w2c w2cVar, final yg8 yg8Var, final zfe zfeVar, final boolean z, final boolean z2, final w94 w94Var) {
        if (w94Var.b) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            w94Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        TLRPC.User f = aee.h(i).f();
        if (parentActivity == null || f == null) {
            w94Var.f();
            return;
        }
        final df dfVar = new df(3, null, T.getContext());
        if (z2) {
            dfVar.r(250L);
        }
        ege egeVar = new ege() { // from class: ug8
            @Override // ege
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final w94 w94Var2 = w94Var;
                boolean z3 = w94Var2.b;
                final df dfVar2 = dfVar;
                if (z3 || tLMethod == null) {
                    dfVar2.dismiss();
                    w94Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                oc ocVar = new oc((byte) 0);
                final ex0 ex0Var2 = ex0Var;
                final yg8 yg8Var2 = yg8Var;
                final w2c w2cVar2 = w2cVar;
                final zfe zfeVar2 = zfeVar;
                final fge fgeVar2 = fgeVar;
                final Activity activity = parentActivity;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, ocVar, new xfe() { // from class: vg8
                    @Override // xfe
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        dfVar2.dismiss();
                        final w94 w94Var3 = w94Var2;
                        if (w94Var3.b) {
                            return;
                        }
                        final yg8 yg8Var3 = yg8Var2;
                        final zfe zfeVar3 = zfeVar2;
                        w2c w2cVar3 = w2cVar2;
                        if (tL_error == null) {
                            w94Var3.c = true;
                            if (yg8Var3 != null) {
                                try {
                                    yg8Var3.B0();
                                    yg8Var3.finishFragment();
                                } finally {
                                }
                            }
                            zfeVar3.a(tLObject, tL_error, w2cVar3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        byte b = 0;
                        final int i3 = i2;
                        final fge fgeVar3 = fgeVar2;
                        final ex0 ex0Var3 = ex0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (yg8Var3 != null) {
                                yg8Var3.B0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            hrc hrcVar = new hrc();
                            oc ocVar2 = new oc(b);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(hrcVar, ocVar2, new xfe() { // from class: wg8
                                @Override // xfe
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    w94 w94Var4 = w94.this;
                                    if (w94Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        yg8 yg8Var4 = new yg8(w94Var4);
                                        int i4 = i3;
                                        yg8Var4.setCurrentAccount(i4);
                                        fge fgeVar4 = fgeVar3;
                                        ex0 ex0Var4 = ex0Var3;
                                        zfe zfeVar4 = zfeVar3;
                                        boolean z8 = z6;
                                        tg8 tg8Var = new tg8(i4, fgeVar4, ex0Var4, yg8Var4, zfeVar4, z8, z7, w94Var4, (byte) 0);
                                        yg8Var4.c0 = (byte) 1;
                                        yg8Var4.e0 = tg8Var;
                                        yg8Var4.H = password;
                                        yg8Var4.I = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            w94Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(yg8Var4);
                                                return;
                                            }
                                            ti0 ti0Var = new ti0();
                                            ti0Var.a = true;
                                            T2.showAsSheet(yg8Var4, ti0Var);
                                            return;
                                        }
                                    }
                                    w94Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = oo6.M0(2131751220, null);
                                    df dfVar3 = alertDialog$Builder.a;
                                    dfVar3.V = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = fqd.d5;
                                    hrd.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((oo6.a0 ? 5 : 3) | 48);
                                    textView.setText(an.X2(oo6.M0(2131742210, null)));
                                    linearLayout.addView(textView, hyg.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    hrd.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    hrd.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
                                    textView2.setText(an.X2(oo6.M0(2131751223, null)));
                                    if (oo6.a0) {
                                        linearLayout2.addView(textView2, hyg.o(-1, -2));
                                        linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, hyg.o(-2, -2));
                                        linearLayout2.addView(textView2, hyg.o(-1, -2));
                                    }
                                    LinearLayout m = jl4.m(activity3, 0);
                                    linearLayout.addView(m, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                                    hrd.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    hrd.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
                                    textView3.setText(an.X2(oo6.M0(2131751222, null)));
                                    if (oo6.a0) {
                                        m.addView(textView3, hyg.o(-1, -2));
                                        m.addView(imageView2, hyg.r(-2, -2, 5));
                                    } else {
                                        m.addView(imageView2, hyg.o(-2, -2));
                                        m.addView(textView3, hyg.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(oo6.M0(2131751214, null), new i6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        hrd.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        dd9.p(textView4, (oo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                        linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                                    }
                                    yg8 yg8Var5 = yg8Var3;
                                    if (yg8Var5 != null) {
                                        yg8Var5.showDialog(dfVar3);
                                    } else {
                                        eVar3.showDialog(dfVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new hrc(), new oc(b), new xfe() { // from class: xg8
                                @Override // xfe
                                public final void a(Object obj4, Object obj5) {
                                    ex0 ex0Var4;
                                    fge fgeVar4;
                                    int i4;
                                    yg8 yg8Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    w94 w94Var4 = w94.this;
                                    if (w94Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        w94Var4.f();
                                        return;
                                    }
                                    yg8 yg8Var5 = yg8Var3;
                                    int i5 = i3;
                                    fge fgeVar5 = fgeVar3;
                                    ex0 ex0Var5 = ex0Var3;
                                    zfe zfeVar4 = zfeVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (yg8Var5 == null) {
                                        yg8Var4 = new yg8(w94Var4);
                                        yg8Var4.setCurrentAccount(i5);
                                        ex0Var4 = ex0Var5;
                                        fgeVar4 = fgeVar5;
                                        i4 = i5;
                                        tg8 tg8Var = new tg8(i4, fgeVar4, ex0Var4, yg8Var4, zfeVar4, z8, z9, w94Var4, (byte) 1);
                                        yg8Var4.c0 = (byte) 1;
                                        yg8Var4.e0 = tg8Var;
                                        yg8Var4.F0(new k47((Object) w94Var4, z8, (Object) yg8Var4, (byte) 11));
                                    } else {
                                        ex0Var4 = ex0Var5;
                                        fgeVar4 = fgeVar5;
                                        i4 = i5;
                                        yg8Var4 = yg8Var5;
                                    }
                                    yg8Var4.H = password;
                                    TwoStepVerificationActivity.n0(password);
                                    zg8.a(i4, fgeVar4, ex0Var4, yg8Var4.m0(), yg8Var4, zfeVar4, z8, z9, w94Var4);
                                }
                            }, 8);
                            return;
                        }
                        w94Var3.c = true;
                        if (yg8Var3 != null) {
                            try {
                                yg8Var3.B0();
                                yg8Var3.finishFragment();
                            } finally {
                            }
                        }
                        zfeVar3.a(tLObject, tL_error, w2cVar3);
                    }
                });
            }
        };
        if (fgeVar != null) {
            egeVar.a((TLMethod) fgeVar.a(w2cVar));
        } else if (ex0Var != null) {
            ex0Var.a(w2cVar, egeVar);
        }
    }
}
