// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ys6 extends h6b {
    public boolean H;
    public int I;
    public int J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public Bundle P;
    public boolean Q;
    public Timer R;
    public final Object S;
    public int T;
    public double U;
    public boolean V;
    public Bundle W;
    public final byte a;
    public TLRPC.TL_auth_sentCode a0;
    public final wa8 b;
    public final vs6 b0;
    public final n7 c;
    public final vs6 c0;
    public final xr6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ xu6 e0;
    public final TextView f;
    public final tj9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final au6 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ys6(xu6 xu6Var, Context context, int i) {
        super(context);
        boolean z;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        this.e0 = xu6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new vs6(this, (byte) 1);
        this.c0 = new vs6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        tj9 tj9Var = new tj9(context);
        this.h = tj9Var;
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var.f(R.raw.bubble, 95, 95, null);
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                z = false;
                tj9Var.setVisibility(!z ? 8 : 0);
                addView(tj9Var, tzg.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(an.o());
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(qo6.M0(z2 ? 2131745512 : 2131745520, null));
                addView(textView, tzg.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView2, tzg.t(-2, -2, 1, 8, 5, 8, 16));
                wa8 wa8Var = new wa8(context, null);
                this.b = wa8Var;
                wa8Var.setText(qo6.M0(z2 ? 2131745519 : 2131745527, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(an.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(qo6.M0(z2 ? 2131745515 : 2131745523, null));
                n7Var.addTextChangedListener(new ak(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!qo6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new lv0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(an.o());
                textView3.setText(qo6.M0(2131747000, null));
                textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = ord.i6;
                krdVar = ((e) xu6Var).resourceProvider;
                int u0 = ord.u0(i2, krdVar);
                krdVar2 = ((e) xu6Var).resourceProvider;
                qsd.X(textView3, i2, krdVar2);
                int M = an.M(6.0f);
                int q1 = ord.q1(0.12f, u0);
                int q12 = ord.q1(0.15f, u0);
                e4a h0 = ord.h0(M, M, M, M, q1, q12, q12);
                msd K = qsd.K(0.12f, i2);
                msd K2 = qsd.K(0.15f, i2);
                krdVar3 = ((e) xu6Var).resourceProvider;
                textView3.setBackground(h0);
                qsd.j(textView3, h0, K, K2, krdVar3);
                m6h.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(an.M(16.0f), an.M(13.34f), an.M(16.0f), an.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
                    public final /* synthetic */ ys6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b2;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ys6 ys6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ys6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ys6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ys6Var.p(true);
                                break;
                            case 1:
                                ys6Var.c(true);
                                break;
                            default:
                                xu6 xu6Var2 = ys6Var.e0;
                                au6 au6Var = ys6Var.w;
                                if (ys6Var.T <= 0 || ys6Var.R == null) {
                                    Bundle bundle = ys6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                        xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ys6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                                    ys6Var.Q = true;
                                                    au6Var.invalidate();
                                                    qsd.X(au6Var, ord.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ys6Var.N);
                                                    bundle2.putString("ephone", ys6Var.M);
                                                    bundle2.putString("phoneFormated", ys6Var.K);
                                                    ys6Var.V = true;
                                                    twc twcVar = new twc();
                                                    twcVar.phone_number = ys6Var.K;
                                                    twcVar.phone_code_hash = ys6Var.L;
                                                    i4 = ((e) xu6Var2).currentAccount;
                                                    xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle3 = bundle2;
                                                            ys6 ys6Var2 = ys6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new ws6(ys6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new ws6(ys6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ys6Var.Q = true;
                                            au6Var.invalidate();
                                            qsd.X(au6Var, ord.C6, null);
                                            au6Var.setTextSize(1, 15.0f);
                                            int i6 = ys6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                au6Var.setText(qo6.M0(2131752540, null));
                                            } else {
                                                au6Var.setText(qo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ys6Var.N);
                                            bundle3.putString("ephone", ys6Var.M);
                                            bundle3.putString("phoneFormated", ys6Var.K);
                                            bundle3.putInt("prevType", ys6Var.a);
                                            twc twcVar2 = new twc();
                                            twcVar2.phone_number = ys6Var.K;
                                            twcVar2.phone_code_hash = ys6Var.L;
                                            i3 = ((e) xu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                wa8Var.addView(n7Var, tzg.d(-1, -2.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                wa8Var.e(n7Var);
                wa8Var.addView(textView3, tzg.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(wa8Var, tzg.r(-1, -2, 1));
                addView(linearLayout, tzg.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, tzg.o(-1, -2));
                xr6 xr6Var = new xr6(xu6Var, context);
                this.d = xr6Var;
                int i3 = ord.C6;
                qsd.G(xr6Var, i3, null);
                qsd.X(xr6Var, i3, xu6Var.getResourceProvider());
                xr6Var.setTextSize(1, 14.0f);
                xr6Var.setLineSpacing(an.M(2.0f), 1.0f);
                xr6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                xr6Var.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
                    public final /* synthetic */ ys6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ys6 ys6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ys6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ys6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ys6Var.p(true);
                                break;
                            case 1:
                                ys6Var.c(true);
                                break;
                            default:
                                xu6 xu6Var2 = ys6Var.e0;
                                au6 au6Var = ys6Var.w;
                                if (ys6Var.T <= 0 || ys6Var.R == null) {
                                    Bundle bundle = ys6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                        xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ys6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                                    ys6Var.Q = true;
                                                    au6Var.invalidate();
                                                    qsd.X(au6Var, ord.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ys6Var.N);
                                                    bundle2.putString("ephone", ys6Var.M);
                                                    bundle2.putString("phoneFormated", ys6Var.K);
                                                    ys6Var.V = true;
                                                    twc twcVar = new twc();
                                                    twcVar.phone_number = ys6Var.K;
                                                    twcVar.phone_code_hash = ys6Var.L;
                                                    i4 = ((e) xu6Var2).currentAccount;
                                                    xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ys6 ys6Var2 = ys6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ys6Var.Q = true;
                                            au6Var.invalidate();
                                            qsd.X(au6Var, ord.C6, null);
                                            au6Var.setTextSize(1, 15.0f);
                                            int i6 = ys6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                au6Var.setText(qo6.M0(2131752540, null));
                                            } else {
                                                au6Var.setText(qo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ys6Var.N);
                                            bundle3.putString("ephone", ys6Var.M);
                                            bundle3.putString("phoneFormated", ys6Var.K);
                                            bundle3.putInt("prevType", ys6Var.a);
                                            twc twcVar2 = new twc();
                                            twcVar2.phone_number = ys6Var.K;
                                            twcVar2.phone_code_hash = ys6Var.L;
                                            i32 = ((e) xu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                addView(xr6Var, tzg.t(-2, -2, 1, 0, 18, 0, 0));
                xr6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(qo6.M0(z2 ? 2131745516 : 2131745524, null));
                qsd.X(textView4, ord.j7, xu6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, tzg.d(-1, -2.0f, e38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-an.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(qo6.M0(z2 ? 2131745514 : 2131745522, null));
                qsd.X(textView5, ord.s6, xu6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, tzg.d(-1, -2.0f, e38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                au6 au6Var = new au6(this, context);
                this.w = au6Var;
                qsd.G(au6Var, i3, null);
                au6Var.setLineSpacing(an.M(2.0f), 1.0f);
                au6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                au6Var.setTextSize(1, 15.0f);
                au6Var.setGravity(19);
                final byte b4 = 2;
                au6Var.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
                    public final /* synthetic */ ys6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b42 = b4;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ys6 ys6Var = this.b;
                        final byte b6 = 1;
                        switch (b42) {
                            case 0:
                                n7 n7Var2 = ys6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ys6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ys6Var.p(true);
                                break;
                            case 1:
                                ys6Var.c(true);
                                break;
                            default:
                                xu6 xu6Var2 = ys6Var.e0;
                                au6 au6Var2 = ys6Var.w;
                                if (ys6Var.T <= 0 || ys6Var.R == null) {
                                    Bundle bundle = ys6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                        xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ys6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                                    ys6Var.Q = true;
                                                    au6Var2.invalidate();
                                                    qsd.X(au6Var2, ord.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ys6Var.N);
                                                    bundle2.putString("ephone", ys6Var.M);
                                                    bundle2.putString("phoneFormated", ys6Var.K);
                                                    ys6Var.V = true;
                                                    twc twcVar = new twc();
                                                    twcVar.phone_number = ys6Var.K;
                                                    twcVar.phone_code_hash = ys6Var.L;
                                                    i4 = ((e) xu6Var2).currentAccount;
                                                    xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ys6 ys6Var2 = ys6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ys6Var.Q = true;
                                            au6Var2.invalidate();
                                            qsd.X(au6Var2, ord.C6, null);
                                            au6Var2.setTextSize(1, 15.0f);
                                            int i6 = ys6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                au6Var2.setText(qo6.M0(2131752540, null));
                                            } else {
                                                au6Var2.setText(qo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ys6Var.N);
                                            bundle3.putString("ephone", ys6Var.M);
                                            bundle3.putString("phoneFormated", ys6Var.K);
                                            bundle3.putInt("prevType", ys6Var.a);
                                            twc twcVar2 = new twc();
                                            twcVar2.phone_number = ys6Var.K;
                                            twcVar2.phone_code_hash = ys6Var.L;
                                            i32 = ((e) xu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(au6Var, tzg.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, tzg.r(-1, -1, 80));
                sh8.o(au6Var);
            }
        }
        z = true;
        tj9Var.setVisibility(!z ? 8 : 0);
        addView(tj9Var, tzg.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(an.o());
        textView6.setLineSpacing(an.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(qo6.M0(z2 ? 2131745512 : 2131745520, null));
        addView(textView6, tzg.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView22, tzg.t(-2, -2, 1, 8, 5, 8, 16));
        wa8 wa8Var2 = new wa8(context, null);
        this.b = wa8Var2;
        wa8Var2.setText(qo6.M0(z2 ? 2131745519 : 2131745527, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(an.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(qo6.M0(z2 ? 2131745515 : 2131745523, null));
        n7Var2.addTextChangedListener(new ak(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!qo6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new lv0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(an.o());
        textView32.setText(qo6.M0(2131747000, null));
        textView32.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = ord.i6;
        krdVar = ((e) xu6Var).resourceProvider;
        int u02 = ord.u0(i22, krdVar);
        krdVar2 = ((e) xu6Var).resourceProvider;
        qsd.X(textView32, i22, krdVar2);
        int M2 = an.M(6.0f);
        int q13 = ord.q1(0.12f, u02);
        int q122 = ord.q1(0.15f, u02);
        e4a h02 = ord.h0(M2, M2, M2, M2, q13, q122, q122);
        msd K3 = qsd.K(0.12f, i22);
        msd K22 = qsd.K(0.15f, i22);
        krdVar3 = ((e) xu6Var).resourceProvider;
        textView32.setBackground(h02);
        qsd.j(textView32, h02, K3, K22, krdVar3);
        m6h.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(an.M(16.0f), an.M(13.34f), an.M(16.0f), an.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
            public final /* synthetic */ ys6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b2;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ys6 ys6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ys6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ys6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ys6Var.p(true);
                        break;
                    case 1:
                        ys6Var.c(true);
                        break;
                    default:
                        xu6 xu6Var2 = ys6Var.e0;
                        au6 au6Var2 = ys6Var.w;
                        if (ys6Var.T <= 0 || ys6Var.R == null) {
                            Bundle bundle = ys6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ys6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                            ys6Var.Q = true;
                                            au6Var2.invalidate();
                                            qsd.X(au6Var2, ord.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ys6Var.N);
                                            bundle2.putString("ephone", ys6Var.M);
                                            bundle2.putString("phoneFormated", ys6Var.K);
                                            ys6Var.V = true;
                                            twc twcVar = new twc();
                                            twcVar.phone_number = ys6Var.K;
                                            twcVar.phone_code_hash = ys6Var.L;
                                            i4 = ((e) xu6Var2).currentAccount;
                                            xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ys6Var.Q = true;
                                    au6Var2.invalidate();
                                    qsd.X(au6Var2, ord.C6, null);
                                    au6Var2.setTextSize(1, 15.0f);
                                    int i6 = ys6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        au6Var2.setText(qo6.M0(2131752540, null));
                                    } else {
                                        au6Var2.setText(qo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ys6Var.N);
                                    bundle3.putString("ephone", ys6Var.M);
                                    bundle3.putString("phoneFormated", ys6Var.K);
                                    bundle3.putInt("prevType", ys6Var.a);
                                    twc twcVar2 = new twc();
                                    twcVar2.phone_number = ys6Var.K;
                                    twcVar2.phone_code_hash = ys6Var.L;
                                    i32 = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ys6 ys6Var2 = ys6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        wa8Var2.addView(n7Var2, tzg.d(-1, -2.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        wa8Var2.e(n7Var2);
        wa8Var2.addView(textView32, tzg.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(wa8Var2, tzg.r(-1, -2, 1));
        addView(linearLayout2, tzg.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, tzg.o(-1, -2));
        xr6 xr6Var2 = new xr6(xu6Var, context);
        this.d = xr6Var2;
        int i32 = ord.C6;
        qsd.G(xr6Var2, i32, null);
        qsd.X(xr6Var2, i32, xu6Var.getResourceProvider());
        xr6Var2.setTextSize(1, 14.0f);
        xr6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        xr6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        xr6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
            public final /* synthetic */ ys6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ys6 ys6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ys6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ys6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ys6Var.p(true);
                        break;
                    case 1:
                        ys6Var.c(true);
                        break;
                    default:
                        xu6 xu6Var2 = ys6Var.e0;
                        au6 au6Var2 = ys6Var.w;
                        if (ys6Var.T <= 0 || ys6Var.R == null) {
                            Bundle bundle = ys6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ys6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                            ys6Var.Q = true;
                                            au6Var2.invalidate();
                                            qsd.X(au6Var2, ord.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ys6Var.N);
                                            bundle2.putString("ephone", ys6Var.M);
                                            bundle2.putString("phoneFormated", ys6Var.K);
                                            ys6Var.V = true;
                                            twc twcVar = new twc();
                                            twcVar.phone_number = ys6Var.K;
                                            twcVar.phone_code_hash = ys6Var.L;
                                            i4 = ((e) xu6Var2).currentAccount;
                                            xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ys6Var.Q = true;
                                    au6Var2.invalidate();
                                    qsd.X(au6Var2, ord.C6, null);
                                    au6Var2.setTextSize(1, 15.0f);
                                    int i6 = ys6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        au6Var2.setText(qo6.M0(2131752540, null));
                                    } else {
                                        au6Var2.setText(qo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ys6Var.N);
                                    bundle3.putString("ephone", ys6Var.M);
                                    bundle3.putString("phoneFormated", ys6Var.K);
                                    bundle3.putInt("prevType", ys6Var.a);
                                    twc twcVar2 = new twc();
                                    twcVar2.phone_number = ys6Var.K;
                                    twcVar2.phone_code_hash = ys6Var.L;
                                    i322 = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ys6 ys6Var2 = ys6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        addView(xr6Var2, tzg.t(-2, -2, 1, 0, 18, 0, 0));
        xr6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(qo6.M0(z2 ? 2131745516 : 2131745524, null));
        qsd.X(textView42, ord.j7, xu6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, tzg.d(-1, -2.0f, e38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-an.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(qo6.M0(z2 ? 2131745514 : 2131745522, null));
        qsd.X(textView52, ord.s6, xu6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, tzg.d(-1, -2.0f, e38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        au6 au6Var2 = new au6(this, context);
        this.w = au6Var2;
        qsd.G(au6Var2, i32, null);
        au6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        au6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        au6Var2.setTextSize(1, 15.0f);
        au6Var2.setGravity(19);
        final byte b42 = 2;
        au6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xs6
            public final /* synthetic */ ys6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b422 = b42;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ys6 ys6Var = this.b;
                final byte b6 = 1;
                switch (b422) {
                    case 0:
                        n7 n7Var22 = ys6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ys6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ys6Var.getContext());
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ys6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ys6Var.p(true);
                        break;
                    case 1:
                        ys6Var.c(true);
                        break;
                    default:
                        xu6 xu6Var2 = ys6Var.e0;
                        au6 au6Var22 = ys6Var.w;
                        if (ys6Var.T <= 0 || ys6Var.R == null) {
                            Bundle bundle = ys6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ys6Var.a0) != null) {
                                xu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ys6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ys6Var.V && !ys6Var.Q && !xu6Var2.x0) {
                                            ys6Var.Q = true;
                                            au6Var22.invalidate();
                                            qsd.X(au6Var22, ord.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ys6Var.N);
                                            bundle2.putString("ephone", ys6Var.M);
                                            bundle2.putString("phoneFormated", ys6Var.K);
                                            ys6Var.V = true;
                                            twc twcVar = new twc();
                                            twcVar.phone_number = ys6Var.K;
                                            twcVar.phone_code_hash = ys6Var.L;
                                            i4 = ((e) xu6Var2).currentAccount;
                                            xu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(twcVar, new RequestDelegate() { // from class: us6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ys6 ys6Var2 = ys6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ys6Var.Q = true;
                                    au6Var22.invalidate();
                                    qsd.X(au6Var22, ord.C6, null);
                                    au6Var22.setTextSize(1, 15.0f);
                                    int i6 = ys6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        au6Var22.setText(qo6.M0(2131752540, null));
                                    } else {
                                        au6Var22.setText(qo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ys6Var.N);
                                    bundle3.putString("ephone", ys6Var.M);
                                    bundle3.putString("phoneFormated", ys6Var.K);
                                    bundle3.putInt("prevType", ys6Var.a);
                                    twc twcVar2 = new twc();
                                    twcVar2.phone_number = ys6Var.K;
                                    twcVar2.phone_code_hash = ys6Var.L;
                                    i322 = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(twcVar2, new RequestDelegate() { // from class: us6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ys6 ys6Var2 = ys6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new ws6(ys6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new ws6(ys6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(au6Var2, tzg.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, tzg.r(-1, -1, 80));
        sh8.o(au6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // h6b
    public final boolean b() {
        return true;
    }

    @Override // h6b
    public final boolean c(boolean z) {
        xu6 xu6Var = this.e0;
        xu6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            xu6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // h6b
    public final void d() {
        this.V = false;
    }

    @Override // h6b
    public final void f() {
        an.r(this.b0);
    }

    @Override // h6b
    public String getHeaderName() {
        return qo6.M0(2131747900, "NewPassword");
    }

    @Override // h6b
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        if (obj.length() == 0) {
            r(false);
            return;
        }
        if (!o(obj)) {
            r(true);
            return;
        }
        this.V = true;
        xwc xwcVar = new xwc();
        xwcVar.phone_number = this.K;
        xwcVar.phone_code = obj;
        xwcVar.phone_code_hash = this.L;
        xu6 xu6Var = this.e0;
        xu6Var.R1(xu6Var.getConnectionsManager().sendRequest(xwcVar, new ss6(this, xwcVar, (byte) 0), 10), true);
        xu6Var.b2(true, true);
    }

    @Override // h6b
    public final void i() {
        p(true);
    }

    @Override // h6b
    public final void j() {
        an.i3(new vs6(this, (byte) 3), xu6.G0);
    }

    @Override // h6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // h6b
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // h6b
    public final void m(Bundle bundle, boolean z) {
        au6 au6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            qsd.X(au6Var, ord.C6, null);
            int i = this.I;
            au6Var.setText(an.J2(qo6.M0(i == 17 ? 2131745611 : i == 16 ? 2131745609 : i == 3 ? 2131745608 : 2131745610, null), true, an.M(1.0f), an.M(1.0f)));
            return;
        }
        n7 n7Var = this.c;
        n7Var.setText("");
        this.P = bundle;
        this.O = null;
        this.I = bundle.getInt("nextType");
        this.J = bundle.getInt("prevType", 0);
        this.M = bundle.getString("ephone");
        if (this.P.containsKey("beginning")) {
            this.O = this.P.getString("beginning");
        }
        this.K = bundle.getString("phoneFormated");
        this.L = bundle.getString("phoneHash");
        this.N = this.P.getString("phone");
        this.T = bundle.getInt("timeout");
        int i2 = this.J;
        xr6 xr6Var = this.d;
        if (i2 == 17) {
            xr6Var.setVisibility(0);
            xr6Var.setText(an.J2(qo6.M0(2131753708, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i2 == 16) {
            xr6Var.setVisibility(0);
            xr6Var.setText(an.J2(qo6.M0(2131753707, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            xr6Var.setVisibility(0);
            xr6Var.setText(an.J2(qo6.M0(2131753709, null), true, an.M(-1.0f), an.M(1.0f)));
        } else {
            xr6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        xu6 xu6Var = this.e0;
        xu6Var.x0 = false;
        au6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + wn8.g().f(wn8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            de9.q(null, null, !z2 ? 2131745513 : 2131745521, new Object[]{str}, textView);
        } else {
            de9.q(null, null, !z2 ? 2131745517 : 2131745525, new Object[]{str, str2}, textView);
        }
        xu6Var.d2(n7Var);
        n7Var.requestFocus();
        tj9 tj9Var = this.h;
        if (tj9Var.getAnimatedDrawable() != null) {
            tj9Var.getAnimatedDrawable().J(0, false, false);
        }
        an.i3(new m46(tj9Var, (byte) 18), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = ord.s6;
        qsd.X(au6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            au6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        qsd.X(au6Var, i3, null);
        au6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new u34(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * an.M(-5.0f));
        d93 d93Var = d93.h;
        g19.u(translationY, d93Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * an.M(this.y ? 5.0f : -5.0f)).setInterpolator(d93Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O == null) {
            return true;
        }
        String lowerCase = s(str).toLowerCase();
        String lowerCase2 = this.O.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void p(boolean z) {
        vs6 vs6Var = this.b0;
        an.r(vs6Var);
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        boolean z2 = TextUtils.isEmpty(this.c.getText()) && clipboardManager != null && clipboardManager.hasPrimaryClip();
        if (this.x != z2) {
            this.x = z2;
            TextView textView = this.s;
            float f = 0.9f;
            TextView textView2 = this.f;
            float f2 = 0.0f;
            if (z) {
                ViewPropertyAnimator scaleY = textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f);
                d93 d93Var = d93.h;
                scaleY.setInterpolator(d93Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = an.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(d93Var).setDuration(300L).start();
            } else {
                textView.setAlpha(z2 ? 1.0f : 0.0f);
                textView.setScaleX(z2 ? 1.0f : 0.7f);
                textView.setScaleY(z2 ? 1.0f : 0.7f);
                textView2.setScaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                textView2.setScaleY(f);
                textView2.setAlpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = an.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        an.i3(vs6Var, 5000L);
    }

    public final void q() {
        au6 au6Var = this.w;
        int i = ord.s6;
        qsd.X(au6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.S) {
                Timer timer = this.R;
                if (timer != null) {
                    timer.cancel();
                    this.R = null;
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void r(boolean z) {
        n7 n7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            n7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(qo6.M0(!z2 ? 2131745518 : 2131745526, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(qo6.M0(!z2 ? 2131745516 : 2131745524, null));
        }
        if (!this.y && !this.H) {
            an.F3(this.d0, n7Var, null);
            an.F3(this.d0, textView, null);
        }
        vs6 vs6Var = this.c0;
        an.r(vs6Var);
        n(true);
        an.i3(vs6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // h6b
    public final void updateColors() {
        int i = ord.A6;
        xu6 xu6Var = this.e0;
        this.n.setTextColor(xu6Var.getThemedColor(i));
        this.r.setTextColor(xu6Var.getThemedColor(ord.x6));
        int themedColor = xu6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(xu6Var.getThemedColor(ord.f6));
        n7Var.setHintTextColor(xu6Var.getThemedColor(ord.B6));
        this.b.f();
    }
}
