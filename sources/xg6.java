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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xg6 extends ppa {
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
    public final vg6 V;
    public final vg6 W;
    public final byte a;
    public float a0;
    public final hw7 b;
    public final /* synthetic */ vi6 b0;
    public final l7 c;
    public final yf6 d;
    public final TextView e;
    public final TextView f;
    public final m49 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final wh6 w;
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
    public xg6(vi6 vi6Var, Context context, int i) {
        super(context);
        boolean z;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        this.b0 = vi6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new vg6(this, (byte) 1);
        this.W = new vg6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        m49 m49Var = new m49(context);
        this.h = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.f(R.raw.bubble, 95, 95, null);
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                z = false;
                m49Var.setVisibility(!z ? 8 : 0);
                addView(m49Var, que.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(gl.o());
                textView.setLineSpacing(gl.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(sc6.M0(z2 ? 2131745670 : 2131745678, null));
                addView(textView, que.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                addView(textView2, que.t(-2, -2, 1, 8, 5, 8, 16));
                hw7 hw7Var = new hw7(context, null);
                this.b = hw7Var;
                hw7Var.setText(sc6.M0(z2 ? 2131745677 : 2131745685, null));
                l7 l7Var = new l7((byte) 4, context, this);
                this.c = l7Var;
                l7Var.setSingleLine();
                l7Var.setLines(1);
                l7Var.setCursorSize(gl.M(20.0f));
                l7Var.setCursorWidth(1.5f);
                l7Var.setImeOptions(268435461);
                l7Var.setTextSize(1, 18.0f);
                l7Var.setMaxLines(1);
                l7Var.setBackground(null);
                l7Var.setHint(sc6.M0(z2 ? 2131745673 : 2131745681, null));
                l7Var.addTextChangedListener(new fi(this));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!sc6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new ts0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(gl.o());
                textView3.setText(sc6.M0(2131747154, null));
                textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = pqb.o6;
                kqbVar = ((e) vi6Var).resourceProvider;
                int v0 = pqb.v0(i2, kqbVar);
                kqbVar2 = ((e) vi6Var).resourceProvider;
                nrb.X(textView3, i2, kqbVar2);
                int M = gl.M(6.0f);
                int p1 = pqb.p1(0.12f, v0);
                int p12 = pqb.p1(0.15f, v0);
                hf0 i0 = pqb.i0(M, M, M, M, p1, p12, p12);
                jrb K = nrb.K(0.12f, i2);
                jrb K2 = nrb.K(0.15f, i2);
                kqbVar3 = ((e) vi6Var).resourceProvider;
                textView3.setBackground(i0);
                nrb.j(textView3, i0, K, K2, kqbVar3);
                g1f.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(gl.M(16.0f), gl.M(13.34f), gl.M(16.0f), gl.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
                    public final /* synthetic */ xg6 b;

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
                        final xg6 xg6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = xg6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    xg6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                xg6Var.p(true);
                                break;
                            case 1:
                                xg6Var.c(true);
                                break;
                            default:
                                vi6 vi6Var2 = xg6Var.b0;
                                wh6 wh6Var = xg6Var.w;
                                if (xg6Var.Q <= 0 || xg6Var.O == null) {
                                    Bundle bundle = xg6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                        vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = xg6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                gl.z3(false);
                                                if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                                    xg6Var.N = true;
                                                    wh6Var.invalidate();
                                                    nrb.X(wh6Var, pqb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", xg6Var.K);
                                                    bundle2.putString("ephone", xg6Var.J);
                                                    bundle2.putString("phoneFormated", xg6Var.H);
                                                    xg6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = xg6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                                    i4 = ((e) vi6Var2).currentAccount;
                                                    vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            xg6 xg6Var2 = xg6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            xg6Var.N = true;
                                            wh6Var.invalidate();
                                            nrb.X(wh6Var, pqb.I6, null);
                                            wh6Var.setTextSize(1, 15.0f);
                                            int i6 = xg6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                wh6Var.setText(sc6.M0(2131752570, null));
                                            } else {
                                                wh6Var.setText(sc6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", xg6Var.K);
                                            bundle3.putString("ephone", xg6Var.J);
                                            bundle3.putString("phoneFormated", xg6Var.H);
                                            bundle3.putInt("prevType", xg6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = xg6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                            i3 = ((e) vi6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
                hw7Var.addView(l7Var, que.d(-1, -2.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                hw7Var.e(l7Var);
                hw7Var.addView(textView3, que.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(hw7Var, que.r(-1, -2, 1));
                addView(linearLayout, que.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new j(this, (byte) 14));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, que.o(-1, -2));
                yf6 yf6Var = new yf6(vi6Var, context);
                this.d = yf6Var;
                int i3 = pqb.I6;
                nrb.G(yf6Var, i3, null);
                nrb.X(yf6Var, i3, vi6Var.getResourceProvider());
                yf6Var.setTextSize(1, 14.0f);
                yf6Var.setLineSpacing(gl.M(2.0f), 1.0f);
                yf6Var.setPadding(gl.M(14.0f), gl.M(8.0f), gl.M(14.0f), gl.M(16.0f));
                yf6Var.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
                    public final /* synthetic */ xg6 b;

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
                        final xg6 xg6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = xg6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    xg6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                xg6Var.p(true);
                                break;
                            case 1:
                                xg6Var.c(true);
                                break;
                            default:
                                vi6 vi6Var2 = xg6Var.b0;
                                wh6 wh6Var = xg6Var.w;
                                if (xg6Var.Q <= 0 || xg6Var.O == null) {
                                    Bundle bundle = xg6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                        vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = xg6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                gl.z3(false);
                                                if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                                    xg6Var.N = true;
                                                    wh6Var.invalidate();
                                                    nrb.X(wh6Var, pqb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", xg6Var.K);
                                                    bundle2.putString("ephone", xg6Var.J);
                                                    bundle2.putString("phoneFormated", xg6Var.H);
                                                    xg6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = xg6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                                    i4 = ((e) vi6Var2).currentAccount;
                                                    vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            xg6 xg6Var2 = xg6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            xg6Var.N = true;
                                            wh6Var.invalidate();
                                            nrb.X(wh6Var, pqb.I6, null);
                                            wh6Var.setTextSize(1, 15.0f);
                                            int i6 = xg6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                wh6Var.setText(sc6.M0(2131752570, null));
                                            } else {
                                                wh6Var.setText(sc6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", xg6Var.K);
                                            bundle3.putString("ephone", xg6Var.J);
                                            bundle3.putString("phoneFormated", xg6Var.H);
                                            bundle3.putInt("prevType", xg6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = xg6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                            i32 = ((e) vi6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
                addView(yf6Var, que.t(-2, -2, 1, 0, 18, 0, 0));
                yf6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(sc6.M0(z2 ? 2131745674 : 2131745682, null));
                nrb.X(textView4, pqb.p7, vi6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, que.d(-1, -2.0f, ep7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-gl.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(sc6.M0(z2 ? 2131745672 : 2131745680, null));
                nrb.X(textView5, pqb.y6, vi6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, que.d(-1, -2.0f, ep7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                wh6 wh6Var = new wh6(this, context);
                this.w = wh6Var;
                nrb.G(wh6Var, i3, null);
                wh6Var.setLineSpacing(gl.M(2.0f), 1.0f);
                wh6Var.setPadding(gl.M(14.0f), gl.M(8.0f), gl.M(14.0f), gl.M(16.0f));
                wh6Var.setTextSize(1, 15.0f);
                wh6Var.setGravity(19);
                final byte b3 = 2;
                wh6Var.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
                    public final /* synthetic */ xg6 b;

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
                        final xg6 xg6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                l7 l7Var2 = xg6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    xg6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                xg6Var.p(true);
                                break;
                            case 1:
                                xg6Var.c(true);
                                break;
                            default:
                                vi6 vi6Var2 = xg6Var.b0;
                                wh6 wh6Var2 = xg6Var.w;
                                if (xg6Var.Q <= 0 || xg6Var.O == null) {
                                    Bundle bundle = xg6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                        vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = xg6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                gl.z3(false);
                                                if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                                    xg6Var.N = true;
                                                    wh6Var2.invalidate();
                                                    nrb.X(wh6Var2, pqb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", xg6Var.K);
                                                    bundle2.putString("ephone", xg6Var.J);
                                                    bundle2.putString("phoneFormated", xg6Var.H);
                                                    xg6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = xg6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                                    i4 = ((e) vi6Var2).currentAccount;
                                                    vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            xg6 xg6Var2 = xg6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            xg6Var.N = true;
                                            wh6Var2.invalidate();
                                            nrb.X(wh6Var2, pqb.I6, null);
                                            wh6Var2.setTextSize(1, 15.0f);
                                            int i6 = xg6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                wh6Var2.setText(sc6.M0(2131752570, null));
                                            } else {
                                                wh6Var2.setText(sc6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", xg6Var.K);
                                            bundle3.putString("ephone", xg6Var.J);
                                            bundle3.putString("phoneFormated", xg6Var.H);
                                            bundle3.putInt("prevType", xg6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = xg6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                            i32 = ((e) vi6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(wh6Var, que.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, que.r(-1, -1, 80));
                uq9.c(wh6Var);
            }
        }
        z = true;
        m49Var.setVisibility(!z ? 8 : 0);
        addView(m49Var, que.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(gl.o());
        textView6.setLineSpacing(gl.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(sc6.M0(z2 ? 2131745670 : 2131745678, null));
        addView(textView6, que.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView22, que.t(-2, -2, 1, 8, 5, 8, 16));
        hw7 hw7Var2 = new hw7(context, null);
        this.b = hw7Var2;
        hw7Var2.setText(sc6.M0(z2 ? 2131745677 : 2131745685, null));
        l7 l7Var2 = new l7((byte) 4, context, this);
        this.c = l7Var2;
        l7Var2.setSingleLine();
        l7Var2.setLines(1);
        l7Var2.setCursorSize(gl.M(20.0f));
        l7Var2.setCursorWidth(1.5f);
        l7Var2.setImeOptions(268435461);
        l7Var2.setTextSize(1, 18.0f);
        l7Var2.setMaxLines(1);
        l7Var2.setBackground(null);
        l7Var2.setHint(sc6.M0(z2 ? 2131745673 : 2131745681, null));
        l7Var2.addTextChangedListener(new fi(this));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!sc6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new ts0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(gl.o());
        textView32.setText(sc6.M0(2131747154, null));
        textView32.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = pqb.o6;
        kqbVar = ((e) vi6Var).resourceProvider;
        int v02 = pqb.v0(i22, kqbVar);
        kqbVar2 = ((e) vi6Var).resourceProvider;
        nrb.X(textView32, i22, kqbVar2);
        int M2 = gl.M(6.0f);
        int p13 = pqb.p1(0.12f, v02);
        int p122 = pqb.p1(0.15f, v02);
        hf0 i02 = pqb.i0(M2, M2, M2, M2, p13, p122, p122);
        jrb K3 = nrb.K(0.12f, i22);
        jrb K22 = nrb.K(0.15f, i22);
        kqbVar3 = ((e) vi6Var).resourceProvider;
        textView32.setBackground(i02);
        nrb.j(textView32, i02, K3, K22, kqbVar3);
        g1f.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(gl.M(16.0f), gl.M(13.34f), gl.M(16.0f), gl.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
            public final /* synthetic */ xg6 b;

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
                final xg6 xg6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = xg6Var.c;
                        try {
                            charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            xg6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        xg6Var.p(true);
                        break;
                    case 1:
                        xg6Var.c(true);
                        break;
                    default:
                        vi6 vi6Var2 = xg6Var.b0;
                        wh6 wh6Var2 = xg6Var.w;
                        if (xg6Var.Q <= 0 || xg6Var.O == null) {
                            Bundle bundle = xg6Var.T;
                            if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = xg6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        gl.z3(false);
                                        if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                            xg6Var.N = true;
                                            wh6Var2.invalidate();
                                            nrb.X(wh6Var2, pqb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", xg6Var.K);
                                            bundle2.putString("ephone", xg6Var.J);
                                            bundle2.putString("phoneFormated", xg6Var.H);
                                            xg6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = xg6Var.H;
                                            tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                            i4 = ((e) vi6Var2).currentAccount;
                                            vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    xg6Var.N = true;
                                    wh6Var2.invalidate();
                                    nrb.X(wh6Var2, pqb.I6, null);
                                    wh6Var2.setTextSize(1, 15.0f);
                                    int i6 = xg6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        wh6Var2.setText(sc6.M0(2131752570, null));
                                    } else {
                                        wh6Var2.setText(sc6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", xg6Var.K);
                                    bundle3.putString("ephone", xg6Var.J);
                                    bundle3.putString("phoneFormated", xg6Var.H);
                                    bundle3.putInt("prevType", xg6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = xg6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                    i32 = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            xg6 xg6Var2 = xg6Var;
                                            switch (b6) {
                                                case 0:
                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
        hw7Var2.addView(l7Var2, que.d(-1, -2.0f, ep7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        hw7Var2.e(l7Var2);
        hw7Var2.addView(textView32, que.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(hw7Var2, que.r(-1, -2, 1));
        addView(linearLayout2, que.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new j(this, (byte) 14));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, que.o(-1, -2));
        yf6 yf6Var2 = new yf6(vi6Var, context);
        this.d = yf6Var2;
        int i32 = pqb.I6;
        nrb.G(yf6Var2, i32, null);
        nrb.X(yf6Var2, i32, vi6Var.getResourceProvider());
        yf6Var2.setTextSize(1, 14.0f);
        yf6Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        yf6Var2.setPadding(gl.M(14.0f), gl.M(8.0f), gl.M(14.0f), gl.M(16.0f));
        yf6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
            public final /* synthetic */ xg6 b;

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
                final xg6 xg6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = xg6Var.c;
                        try {
                            charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            xg6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        xg6Var.p(true);
                        break;
                    case 1:
                        xg6Var.c(true);
                        break;
                    default:
                        vi6 vi6Var2 = xg6Var.b0;
                        wh6 wh6Var2 = xg6Var.w;
                        if (xg6Var.Q <= 0 || xg6Var.O == null) {
                            Bundle bundle = xg6Var.T;
                            if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = xg6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        gl.z3(false);
                                        if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                            xg6Var.N = true;
                                            wh6Var2.invalidate();
                                            nrb.X(wh6Var2, pqb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", xg6Var.K);
                                            bundle2.putString("ephone", xg6Var.J);
                                            bundle2.putString("phoneFormated", xg6Var.H);
                                            xg6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = xg6Var.H;
                                            tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                            i4 = ((e) vi6Var2).currentAccount;
                                            vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    xg6Var.N = true;
                                    wh6Var2.invalidate();
                                    nrb.X(wh6Var2, pqb.I6, null);
                                    wh6Var2.setTextSize(1, 15.0f);
                                    int i6 = xg6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        wh6Var2.setText(sc6.M0(2131752570, null));
                                    } else {
                                        wh6Var2.setText(sc6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", xg6Var.K);
                                    bundle3.putString("ephone", xg6Var.J);
                                    bundle3.putString("phoneFormated", xg6Var.H);
                                    bundle3.putInt("prevType", xg6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = xg6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                    i322 = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            xg6 xg6Var2 = xg6Var;
                                            switch (b6) {
                                                case 0:
                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
        addView(yf6Var2, que.t(-2, -2, 1, 0, 18, 0, 0));
        yf6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(sc6.M0(z2 ? 2131745674 : 2131745682, null));
        nrb.X(textView42, pqb.p7, vi6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, que.d(-1, -2.0f, ep7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-gl.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(sc6.M0(z2 ? 2131745672 : 2131745680, null));
        nrb.X(textView52, pqb.y6, vi6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, que.d(-1, -2.0f, ep7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        wh6 wh6Var2 = new wh6(this, context);
        this.w = wh6Var2;
        nrb.G(wh6Var2, i32, null);
        wh6Var2.setLineSpacing(gl.M(2.0f), 1.0f);
        wh6Var2.setPadding(gl.M(14.0f), gl.M(8.0f), gl.M(14.0f), gl.M(16.0f));
        wh6Var2.setTextSize(1, 15.0f);
        wh6Var2.setGravity(19);
        final byte b32 = 2;
        wh6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wg6
            public final /* synthetic */ xg6 b;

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
                final xg6 xg6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        l7 l7Var22 = xg6Var.c;
                        try {
                            charSequence = ((ClipboardManager) xg6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xg6Var.getContext());
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            xg6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        xg6Var.p(true);
                        break;
                    case 1:
                        xg6Var.c(true);
                        break;
                    default:
                        vi6 vi6Var2 = xg6Var.b0;
                        wh6 wh6Var22 = xg6Var.w;
                        if (xg6Var.Q <= 0 || xg6Var.O == null) {
                            Bundle bundle = xg6Var.T;
                            if (bundle != null && (tL_auth_sentCode = xg6Var.U) != null) {
                                vi6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = xg6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        gl.z3(false);
                                        if (!xg6Var.S && !xg6Var.N && !vi6Var2.r0) {
                                            xg6Var.N = true;
                                            wh6Var22.invalidate();
                                            nrb.X(wh6Var22, pqb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", xg6Var.K);
                                            bundle2.putString("ephone", xg6Var.J);
                                            bundle2.putString("phoneFormated", xg6Var.H);
                                            xg6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = xg6Var.H;
                                            tL_auth_resendCode.phone_code_hash = xg6Var.I;
                                            i4 = ((e) vi6Var2).currentAccount;
                                            vi6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: sg6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    xg6 xg6Var2 = xg6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    xg6Var.N = true;
                                    wh6Var22.invalidate();
                                    nrb.X(wh6Var22, pqb.I6, null);
                                    wh6Var22.setTextSize(1, 15.0f);
                                    int i6 = xg6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        wh6Var22.setText(sc6.M0(2131752570, null));
                                    } else {
                                        wh6Var22.setText(sc6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", xg6Var.K);
                                    bundle3.putString("ephone", xg6Var.J);
                                    bundle3.putString("phoneFormated", xg6Var.H);
                                    bundle3.putInt("prevType", xg6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = xg6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = xg6Var.I;
                                    i322 = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: sg6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            xg6 xg6Var2 = xg6Var;
                                            switch (b6) {
                                                case 0:
                                                    gl.d3(new ug6(xg6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    gl.d3(new ug6(xg6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(wh6Var2, que.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, que.r(-1, -1, 80));
        uq9.c(wh6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // ppa
    public final boolean b() {
        return true;
    }

    @Override // ppa
    public final boolean c(boolean z) {
        vi6 vi6Var = this.b0;
        vi6Var.x1(true, true);
        int i = this.G;
        if (i != 0) {
            vi6Var.I1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // ppa
    public final void d() {
        this.S = false;
    }

    @Override // ppa
    public final void g() {
        gl.r(this.V);
    }

    @Override // ppa
    public String getHeaderName() {
        return sc6.M0(2131748012, "NewPassword");
    }

    @Override // ppa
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
        vi6 vi6Var = this.b0;
        vi6Var.A1(vi6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new rg6(this, tL_auth_signIn, (byte) 0), 10), true);
        vi6Var.J1(true, true);
    }

    @Override // ppa
    public final void i() {
        p(true);
    }

    @Override // ppa
    public final void j() {
        gl.e3(new vg6(this, (byte) 3), vi6.A0);
    }

    @Override // ppa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // ppa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // ppa
    public final void m(Bundle bundle, boolean z) {
        wh6 wh6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            nrb.X(wh6Var, pqb.I6, null);
            int i = this.F;
            wh6Var.setText(gl.F2(sc6.M0(i == 17 ? 2131745769 : i == 16 ? 2131745767 : i == 3 ? 2131745766 : 2131745768, null), true, gl.M(1.0f), gl.M(1.0f)));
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
        yf6 yf6Var = this.d;
        if (i2 == 17) {
            yf6Var.setVisibility(0);
            yf6Var.setText(gl.F2(sc6.M0(2131753739, null), true, gl.M(-1.0f), gl.M(1.0f)));
        } else if (i2 == 16) {
            yf6Var.setVisibility(0);
            yf6Var.setText(gl.F2(sc6.M0(2131753738, null), true, gl.M(-1.0f), gl.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            yf6Var.setVisibility(0);
            yf6Var.setText(gl.F2(sc6.M0(2131753740, null), true, gl.M(-1.0f), gl.M(1.0f)));
        } else {
            yf6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        vi6 vi6Var = this.b0;
        vi6Var.r0 = false;
        wh6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + d98.f().e(d98.h(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            ck9.r(null, null, !z2 ? 2131745671 : 2131745679, new Object[]{str}, textView);
        } else {
            ck9.r(null, null, !z2 ? 2131745675 : 2131745683, new Object[]{str, str2}, textView);
        }
        vi6Var.L1(l7Var);
        l7Var.requestFocus();
        m49 m49Var = this.h;
        if (m49Var.getAnimatedDrawable() != null) {
            m49Var.getAnimatedDrawable().I(0, false, false);
        }
        gl.e3(new gb6(m49Var, (byte) 5), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = pqb.y6;
        nrb.X(wh6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            wh6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        nrb.X(wh6Var, i3, null);
        wh6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new ex3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * gl.M(-5.0f));
        t43 t43Var = t43.h;
        km8.t(translationY, t43Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * gl.M(this.y ? 5.0f : -5.0f)).setInterpolator(t43Var).setDuration(290L).start();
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
        vg6 vg6Var = this.V;
        gl.r(vg6Var);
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
                t43 t43Var = t43.h;
                scaleY.setInterpolator(t43Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = gl.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(t43Var).setDuration(300L).start();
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
                    f2 = gl.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        gl.e3(vg6Var, 5000L);
    }

    public final void q() {
        wh6 wh6Var = this.w;
        int i = pqb.y6;
        nrb.X(wh6Var, i, null);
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
            yc4.g(e, true);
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
            textView.setText(sc6.M0(!z2 ? 2131745676 : 2131745684, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(sc6.M0(!z2 ? 2131745674 : 2131745682, null));
        }
        if (!this.y && !this.E) {
            gl.B3(this.a0, l7Var, null);
            gl.B3(this.a0, textView, null);
        }
        vg6 vg6Var = this.W;
        gl.r(vg6Var);
        n(true);
        gl.e3(vg6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // ppa
    public final void updateColors() {
        int i = pqb.G6;
        vi6 vi6Var = this.b0;
        this.n.setTextColor(vi6Var.getThemedColor(i));
        this.r.setTextColor(vi6Var.getThemedColor(pqb.D6));
        int themedColor = vi6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(vi6Var.getThemedColor(pqb.l6));
        l7Var.setHintTextColor(vi6Var.getThemedColor(pqb.H6));
        this.b.f();
    }
}
