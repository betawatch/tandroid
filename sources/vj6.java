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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vj6 extends vsa {
    public boolean E;
    public int F;
    public int G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public Bundle M;
    public boolean N;
    public Timer O;
    public final Object P;
    public int Q;
    public double R;
    public boolean S;
    public Bundle T;
    public TLRPC.TL_auth_sentCode U;
    public final tj6 V;
    public final tj6 W;
    public final byte a;
    public float a0;
    public final iz7 b;
    public final /* synthetic */ tl6 b0;
    public final l7 c;
    public final wi6 d;
    public final TextView e;
    public final TextView f;
    public final o79 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final uk6 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vj6(tl6 tl6Var, Context context, int i) {
        super(context);
        boolean z;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        this.b0 = tl6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new tj6(this, (byte) 1);
        this.W = new tj6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        o79 o79Var = new o79(context);
        this.h = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.f(R.raw.bubble, 95, 95, null);
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                z = false;
                o79Var.setVisibility(!z ? 8 : 0);
                addView(o79Var, sye.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pl.o());
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(qf6.M0(z2 ? 2131745663 : 2131745671, null));
                addView(textView, sye.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView2, sye.t(-2, -2, 1, 8, 5, 8, 16));
                iz7 iz7Var = new iz7(context, null);
                this.b = iz7Var;
                iz7Var.setText(qf6.M0(z2 ? 2131745670 : 2131745678, null));
                l7 l7Var = new l7((byte) 4, context, this);
                this.c = l7Var;
                l7Var.setSingleLine();
                l7Var.setLines(1);
                l7Var.setCursorSize(pl.M(20.0f));
                l7Var.setCursorWidth(1.5f);
                l7Var.setImeOptions(268435461);
                l7Var.setTextSize(1, 18.0f);
                l7Var.setMaxLines(1);
                l7Var.setBackground(null);
                l7Var.setHint(qf6.M0(z2 ? 2131745666 : 2131745674, null));
                l7Var.addTextChangedListener(new oi(this));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!qf6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new st0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(pl.o());
                textView3.setText(qf6.M0(2131747149, null));
                textView3.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = wtb.o6;
                stbVar = ((e) tl6Var).resourceProvider;
                int v0 = wtb.v0(i2, stbVar);
                stbVar2 = ((e) tl6Var).resourceProvider;
                uub.X(textView3, i2, stbVar2);
                int M = pl.M(6.0f);
                int p1 = wtb.p1(0.12f, v0);
                int p12 = wtb.p1(0.15f, v0);
                fg0 i0 = wtb.i0(M, M, M, M, p1, p12, p12);
                qub K = uub.K(0.12f, i2);
                qub K2 = uub.K(0.15f, i2);
                stbVar3 = ((e) tl6Var).resourceProvider;
                textView3.setBackground(i0);
                uub.j(textView3, i0, K, K2, stbVar3);
                d5f.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(pl.M(16.0f), pl.M(13.34f), pl.M(16.0f), pl.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b3 = b2;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final vj6 vj6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = vj6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    vj6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                vj6Var.p(true);
                                break;
                            case 1:
                                vj6Var.c(true);
                                break;
                            default:
                                tl6 tl6Var2 = vj6Var.b0;
                                uk6 uk6Var = vj6Var.w;
                                if (vj6Var.Q <= 0 || vj6Var.O == null) {
                                    Bundle bundle = vj6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                        tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = vj6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                                    vj6Var.N = true;
                                                    uk6Var.invalidate();
                                                    uub.X(uk6Var, wtb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", vj6Var.K);
                                                    bundle2.putString("ephone", vj6Var.J);
                                                    bundle2.putString("phoneFormated", vj6Var.H);
                                                    vj6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = vj6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                                    i4 = ((e) tl6Var2).currentAccount;
                                                    tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            vj6 vj6Var2 = vj6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            vj6Var.N = true;
                                            uk6Var.invalidate();
                                            uub.X(uk6Var, wtb.I6, null);
                                            uk6Var.setTextSize(1, 15.0f);
                                            int i6 = vj6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                uk6Var.setText(qf6.M0(2131752570, null));
                                            } else {
                                                uk6Var.setText(qf6.M0(2131745290, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", vj6Var.K);
                                            bundle3.putString("ephone", vj6Var.J);
                                            bundle3.putString("phoneFormated", vj6Var.H);
                                            bundle3.putInt("prevType", vj6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = vj6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                            i3 = ((e) tl6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
                iz7Var.addView(l7Var, sye.d(-1, -2.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                iz7Var.e(l7Var);
                iz7Var.addView(textView3, sye.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(iz7Var, sye.r(-1, -2, 1));
                addView(linearLayout, sye.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new j(this, (byte) 14));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, sye.o(-1, -2));
                wi6 wi6Var = new wi6(tl6Var, context);
                this.d = wi6Var;
                int i3 = wtb.I6;
                uub.G(wi6Var, i3, null);
                uub.X(wi6Var, i3, tl6Var.getResourceProvider());
                wi6Var.setTextSize(1, 14.0f);
                wi6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                wi6Var.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
                wi6Var.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b3 = b;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final vj6 vj6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = vj6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    vj6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                vj6Var.p(true);
                                break;
                            case 1:
                                vj6Var.c(true);
                                break;
                            default:
                                tl6 tl6Var2 = vj6Var.b0;
                                uk6 uk6Var = vj6Var.w;
                                if (vj6Var.Q <= 0 || vj6Var.O == null) {
                                    Bundle bundle = vj6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                        tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = vj6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                                    vj6Var.N = true;
                                                    uk6Var.invalidate();
                                                    uub.X(uk6Var, wtb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", vj6Var.K);
                                                    bundle2.putString("ephone", vj6Var.J);
                                                    bundle2.putString("phoneFormated", vj6Var.H);
                                                    vj6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = vj6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                                    i4 = ((e) tl6Var2).currentAccount;
                                                    tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            vj6 vj6Var2 = vj6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            vj6Var.N = true;
                                            uk6Var.invalidate();
                                            uub.X(uk6Var, wtb.I6, null);
                                            uk6Var.setTextSize(1, 15.0f);
                                            int i6 = vj6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                uk6Var.setText(qf6.M0(2131752570, null));
                                            } else {
                                                uk6Var.setText(qf6.M0(2131745290, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", vj6Var.K);
                                            bundle3.putString("ephone", vj6Var.J);
                                            bundle3.putString("phoneFormated", vj6Var.H);
                                            bundle3.putInt("prevType", vj6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = vj6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                            i32 = ((e) tl6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
                addView(wi6Var, sye.t(-2, -2, 1, 0, 18, 0, 0));
                wi6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(qf6.M0(z2 ? 2131745667 : 2131745675, null));
                uub.X(textView4, wtb.p7, tl6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, sye.d(-1, -2.0f, es7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-pl.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(qf6.M0(z2 ? 2131745665 : 2131745673, null));
                uub.X(textView5, wtb.y6, tl6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, sye.d(-1, -2.0f, es7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                uk6 uk6Var = new uk6(this, context);
                this.w = uk6Var;
                uub.G(uk6Var, i3, null);
                uk6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                uk6Var.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
                uk6Var.setTextSize(1, 15.0f);
                uk6Var.setGravity(19);
                final byte b3 = 2;
                uk6Var.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b32 = b3;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final vj6 vj6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                l7 l7Var2 = vj6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    vj6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                vj6Var.p(true);
                                break;
                            case 1:
                                vj6Var.c(true);
                                break;
                            default:
                                tl6 tl6Var2 = vj6Var.b0;
                                uk6 uk6Var2 = vj6Var.w;
                                if (vj6Var.Q <= 0 || vj6Var.O == null) {
                                    Bundle bundle = vj6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                        tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = vj6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                                    vj6Var.N = true;
                                                    uk6Var2.invalidate();
                                                    uub.X(uk6Var2, wtb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", vj6Var.K);
                                                    bundle2.putString("ephone", vj6Var.J);
                                                    bundle2.putString("phoneFormated", vj6Var.H);
                                                    vj6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = vj6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                                    i4 = ((e) tl6Var2).currentAccount;
                                                    tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            vj6 vj6Var2 = vj6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            vj6Var.N = true;
                                            uk6Var2.invalidate();
                                            uub.X(uk6Var2, wtb.I6, null);
                                            uk6Var2.setTextSize(1, 15.0f);
                                            int i6 = vj6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                uk6Var2.setText(qf6.M0(2131752570, null));
                                            } else {
                                                uk6Var2.setText(qf6.M0(2131745290, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", vj6Var.K);
                                            bundle3.putString("ephone", vj6Var.J);
                                            bundle3.putString("phoneFormated", vj6Var.H);
                                            bundle3.putInt("prevType", vj6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = vj6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                            i32 = ((e) tl6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(uk6Var, sye.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, sye.r(-1, -1, 80));
                ys9.b(uk6Var);
            }
        }
        z = true;
        o79Var.setVisibility(!z ? 8 : 0);
        addView(o79Var, sye.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(pl.o());
        textView6.setLineSpacing(pl.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(qf6.M0(z2 ? 2131745663 : 2131745671, null));
        addView(textView6, sye.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView22, sye.t(-2, -2, 1, 8, 5, 8, 16));
        iz7 iz7Var2 = new iz7(context, null);
        this.b = iz7Var2;
        iz7Var2.setText(qf6.M0(z2 ? 2131745670 : 2131745678, null));
        l7 l7Var2 = new l7((byte) 4, context, this);
        this.c = l7Var2;
        l7Var2.setSingleLine();
        l7Var2.setLines(1);
        l7Var2.setCursorSize(pl.M(20.0f));
        l7Var2.setCursorWidth(1.5f);
        l7Var2.setImeOptions(268435461);
        l7Var2.setTextSize(1, 18.0f);
        l7Var2.setMaxLines(1);
        l7Var2.setBackground(null);
        l7Var2.setHint(qf6.M0(z2 ? 2131745666 : 2131745674, null));
        l7Var2.addTextChangedListener(new oi(this));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!qf6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new st0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(pl.o());
        textView32.setText(qf6.M0(2131747149, null));
        textView32.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = wtb.o6;
        stbVar = ((e) tl6Var).resourceProvider;
        int v02 = wtb.v0(i22, stbVar);
        stbVar2 = ((e) tl6Var).resourceProvider;
        uub.X(textView32, i22, stbVar2);
        int M2 = pl.M(6.0f);
        int p13 = wtb.p1(0.12f, v02);
        int p122 = wtb.p1(0.15f, v02);
        fg0 i02 = wtb.i0(M2, M2, M2, M2, p13, p122, p122);
        qub K3 = uub.K(0.12f, i22);
        qub K22 = uub.K(0.15f, i22);
        stbVar3 = ((e) tl6Var).resourceProvider;
        textView32.setBackground(i02);
        uub.j(textView32, i02, K3, K22, stbVar3);
        d5f.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(pl.M(16.0f), pl.M(13.34f), pl.M(16.0f), pl.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b32 = b2;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final vj6 vj6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = vj6Var.c;
                        try {
                            charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            vj6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        vj6Var.p(true);
                        break;
                    case 1:
                        vj6Var.c(true);
                        break;
                    default:
                        tl6 tl6Var2 = vj6Var.b0;
                        uk6 uk6Var2 = vj6Var.w;
                        if (vj6Var.Q <= 0 || vj6Var.O == null) {
                            Bundle bundle = vj6Var.T;
                            if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = vj6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                            vj6Var.N = true;
                                            uk6Var2.invalidate();
                                            uub.X(uk6Var2, wtb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", vj6Var.K);
                                            bundle2.putString("ephone", vj6Var.J);
                                            bundle2.putString("phoneFormated", vj6Var.H);
                                            vj6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = vj6Var.H;
                                            tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                            i4 = ((e) tl6Var2).currentAccount;
                                            tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    vj6Var.N = true;
                                    uk6Var2.invalidate();
                                    uub.X(uk6Var2, wtb.I6, null);
                                    uk6Var2.setTextSize(1, 15.0f);
                                    int i6 = vj6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        uk6Var2.setText(qf6.M0(2131752570, null));
                                    } else {
                                        uk6Var2.setText(qf6.M0(2131745290, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", vj6Var.K);
                                    bundle3.putString("ephone", vj6Var.J);
                                    bundle3.putString("phoneFormated", vj6Var.H);
                                    bundle3.putInt("prevType", vj6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = vj6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                    i32 = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            vj6 vj6Var2 = vj6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
        iz7Var2.addView(l7Var2, sye.d(-1, -2.0f, es7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        iz7Var2.e(l7Var2);
        iz7Var2.addView(textView32, sye.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(iz7Var2, sye.r(-1, -2, 1));
        addView(linearLayout2, sye.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new j(this, (byte) 14));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, sye.o(-1, -2));
        wi6 wi6Var2 = new wi6(tl6Var, context);
        this.d = wi6Var2;
        int i32 = wtb.I6;
        uub.G(wi6Var2, i32, null);
        uub.X(wi6Var2, i32, tl6Var.getResourceProvider());
        wi6Var2.setTextSize(1, 14.0f);
        wi6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        wi6Var2.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
        wi6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b32 = b;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final vj6 vj6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = vj6Var.c;
                        try {
                            charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            vj6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        vj6Var.p(true);
                        break;
                    case 1:
                        vj6Var.c(true);
                        break;
                    default:
                        tl6 tl6Var2 = vj6Var.b0;
                        uk6 uk6Var2 = vj6Var.w;
                        if (vj6Var.Q <= 0 || vj6Var.O == null) {
                            Bundle bundle = vj6Var.T;
                            if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = vj6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                            vj6Var.N = true;
                                            uk6Var2.invalidate();
                                            uub.X(uk6Var2, wtb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", vj6Var.K);
                                            bundle2.putString("ephone", vj6Var.J);
                                            bundle2.putString("phoneFormated", vj6Var.H);
                                            vj6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = vj6Var.H;
                                            tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                            i4 = ((e) tl6Var2).currentAccount;
                                            tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    vj6Var.N = true;
                                    uk6Var2.invalidate();
                                    uub.X(uk6Var2, wtb.I6, null);
                                    uk6Var2.setTextSize(1, 15.0f);
                                    int i6 = vj6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        uk6Var2.setText(qf6.M0(2131752570, null));
                                    } else {
                                        uk6Var2.setText(qf6.M0(2131745290, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", vj6Var.K);
                                    bundle3.putString("ephone", vj6Var.J);
                                    bundle3.putString("phoneFormated", vj6Var.H);
                                    bundle3.putInt("prevType", vj6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = vj6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                    i322 = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            vj6 vj6Var2 = vj6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
        addView(wi6Var2, sye.t(-2, -2, 1, 0, 18, 0, 0));
        wi6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(qf6.M0(z2 ? 2131745667 : 2131745675, null));
        uub.X(textView42, wtb.p7, tl6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, sye.d(-1, -2.0f, es7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-pl.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(qf6.M0(z2 ? 2131745665 : 2131745673, null));
        uub.X(textView52, wtb.y6, tl6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, sye.d(-1, -2.0f, es7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        uk6 uk6Var2 = new uk6(this, context);
        this.w = uk6Var2;
        uub.G(uk6Var2, i32, null);
        uk6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        uk6Var2.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
        uk6Var2.setTextSize(1, 15.0f);
        uk6Var2.setGravity(19);
        final byte b32 = 2;
        uk6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: uj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b322 = b32;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final vj6 vj6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        l7 l7Var22 = vj6Var.c;
                        try {
                            charSequence = ((ClipboardManager) vj6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vj6Var.getContext());
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            vj6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        vj6Var.p(true);
                        break;
                    case 1:
                        vj6Var.c(true);
                        break;
                    default:
                        tl6 tl6Var2 = vj6Var.b0;
                        uk6 uk6Var22 = vj6Var.w;
                        if (vj6Var.Q <= 0 || vj6Var.O == null) {
                            Bundle bundle = vj6Var.T;
                            if (bundle != null && (tL_auth_sentCode = vj6Var.U) != null) {
                                tl6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = vj6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!vj6Var.S && !vj6Var.N && !tl6Var2.r0) {
                                            vj6Var.N = true;
                                            uk6Var22.invalidate();
                                            uub.X(uk6Var22, wtb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", vj6Var.K);
                                            bundle2.putString("ephone", vj6Var.J);
                                            bundle2.putString("phoneFormated", vj6Var.H);
                                            vj6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = vj6Var.H;
                                            tL_auth_resendCode.phone_code_hash = vj6Var.I;
                                            i4 = ((e) tl6Var2).currentAccount;
                                            tl6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: qj6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    vj6 vj6Var2 = vj6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    vj6Var.N = true;
                                    uk6Var22.invalidate();
                                    uub.X(uk6Var22, wtb.I6, null);
                                    uk6Var22.setTextSize(1, 15.0f);
                                    int i6 = vj6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        uk6Var22.setText(qf6.M0(2131752570, null));
                                    } else {
                                        uk6Var22.setText(qf6.M0(2131745290, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", vj6Var.K);
                                    bundle3.putString("ephone", vj6Var.J);
                                    bundle3.putString("phoneFormated", vj6Var.H);
                                    bundle3.putInt("prevType", vj6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = vj6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = vj6Var.I;
                                    i322 = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: qj6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            vj6 vj6Var2 = vj6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new sj6(vj6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new sj6(vj6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(uk6Var2, sye.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, sye.r(-1, -1, 80));
        ys9.b(uk6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // vsa
    public final boolean b() {
        return true;
    }

    @Override // vsa
    public final boolean c(boolean z) {
        tl6 tl6Var = this.b0;
        tl6Var.y1(true, true);
        int i = this.G;
        if (i != 0) {
            tl6Var.J1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // vsa
    public final void e() {
        this.S = false;
    }

    @Override // vsa
    public final void g() {
        pl.r(this.V);
    }

    @Override // vsa
    public String getHeaderName() {
        return qf6.M0(2131748009, "NewPassword");
    }

    @Override // vsa
    public final void h(String str) {
        if (this.S) {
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
        this.S = true;
        TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
        tL_auth_signIn.phone_number = this.H;
        tL_auth_signIn.phone_code = obj;
        tL_auth_signIn.phone_code_hash = this.I;
        tL_auth_signIn.flags |= 1;
        tl6 tl6Var = this.b0;
        tl6Var.B1(tl6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new pj6(this, tL_auth_signIn, (byte) 0), 10), true);
        tl6Var.K1(true, true);
    }

    @Override // vsa
    public final void i() {
        p(true);
    }

    @Override // vsa
    public final void j() {
        pl.f3(new tj6(this, (byte) 3), tl6.A0);
    }

    @Override // vsa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // vsa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // vsa
    public final void m(Bundle bundle, boolean z) {
        uk6 uk6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            uub.X(uk6Var, wtb.I6, null);
            int i = this.F;
            uk6Var.setText(pl.G2(qf6.M0(i == 17 ? 2131745762 : i == 16 ? 2131745760 : i == 3 ? 2131745759 : 2131745761, null), true, pl.M(1.0f), pl.M(1.0f)));
            return;
        }
        l7 l7Var = this.c;
        l7Var.setText("");
        this.M = bundle;
        this.L = null;
        this.F = bundle.getInt("nextType");
        this.G = bundle.getInt("prevType", 0);
        this.J = bundle.getString("ephone");
        if (this.M.containsKey("beginning")) {
            this.L = this.M.getString("beginning");
        }
        this.H = bundle.getString("phoneFormated");
        this.I = bundle.getString("phoneHash");
        this.K = this.M.getString("phone");
        this.Q = bundle.getInt("timeout");
        int i2 = this.G;
        wi6 wi6Var = this.d;
        if (i2 == 17) {
            wi6Var.setVisibility(0);
            wi6Var.setText(pl.G2(qf6.M0(2131753739, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else if (i2 == 16) {
            wi6Var.setVisibility(0);
            wi6Var.setText(pl.G2(qf6.M0(2131753738, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            wi6Var.setVisibility(0);
            wi6Var.setText(pl.G2(qf6.M0(2131753740, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else {
            wi6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        tl6 tl6Var = this.b0;
        tl6Var.r0 = false;
        uk6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + fc8.g().f(fc8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            ep9.q(null, null, !z2 ? 2131745664 : 2131745672, new Object[]{str}, textView);
        } else {
            ep9.q(null, null, !z2 ? 2131745668 : 2131745676, new Object[]{str, str2}, textView);
        }
        tl6Var.M1(l7Var);
        l7Var.requestFocus();
        o79 o79Var = this.h;
        if (o79Var.getAnimatedDrawable() != null) {
            o79Var.getAnimatedDrawable().J(0, false, false);
        }
        pl.f3(new rc6(o79Var, (byte) 9), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = wtb.y6;
        uub.X(uk6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            uk6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        uub.X(uk6Var, i3, null);
        uk6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new zy3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * pl.M(-5.0f));
        k63 k63Var = k63.h;
        op8.t(translationY, k63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * pl.M(this.y ? 5.0f : -5.0f)).setInterpolator(k63Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.L == null) {
            return true;
        }
        String lowerCase = s(str).toLowerCase();
        String lowerCase2 = this.L.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void p(boolean z) {
        tj6 tj6Var = this.V;
        pl.r(tj6Var);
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
                k63 k63Var = k63.h;
                scaleY.setInterpolator(k63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = pl.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(k63Var).setDuration(300L).start();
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
                    f2 = pl.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        pl.f3(tj6Var, 5000L);
    }

    public final void q() {
        uk6 uk6Var = this.w;
        int i = wtb.y6;
        uub.X(uk6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.P) {
                Timer timer = this.O;
                if (timer != null) {
                    timer.cancel();
                    this.O = null;
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void r(boolean z) {
        l7 l7Var = this.c;
        if (this.b0.getParentActivity() == null) {
            return;
        }
        try {
            l7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(qf6.M0(!z2 ? 2131745669 : 2131745677, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(qf6.M0(!z2 ? 2131745667 : 2131745675, null));
        }
        if (!this.y && !this.E) {
            pl.C3(this.a0, l7Var, null);
            pl.C3(this.a0, textView, null);
        }
        tj6 tj6Var = this.W;
        pl.r(tj6Var);
        n(true);
        pl.f3(tj6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // vsa
    public final void updateColors() {
        int i = wtb.G6;
        tl6 tl6Var = this.b0;
        this.n.setTextColor(tl6Var.getThemedColor(i));
        this.r.setTextColor(tl6Var.getThemedColor(wtb.D6));
        int themedColor = tl6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(tl6Var.getThemedColor(wtb.l6));
        l7Var.setHintTextColor(tl6Var.getThemedColor(wtb.H6));
        this.b.f();
    }
}
