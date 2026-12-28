// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;
    public final /* synthetic */ n74 c;

    public /* synthetic */ z48(y58 y58Var, n74 n74Var, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = n74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final n74 n74Var = this.c;
        final y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.v0(n74Var);
                break;
            default:
                u58 u58Var = y58Var.v0;
                k58 k58Var = y58Var.u1;
                hr5 hr5Var = y58Var.m1;
                LinearLayout linearLayout = new LinearLayout(y58Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = n74Var instanceof ha7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(y58Var.getContext());
                    cke.X(textView, aje.y8, hr5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(nm.o());
                    textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(ki6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b4 = b2;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b4) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, nqh.o(-2, 44));
                }
                final byte b4 = 3;
                if (n74Var instanceof tge) {
                    TextView textView2 = new TextView(y58Var.getContext());
                    cke.X(textView2, aje.y8, hr5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(nm.o());
                    textView2.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!k58Var.c() || k58Var.d) && y58Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(ki6.M0(2131747235, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: d58
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                n74 n74Var2;
                                byte b42 = b5;
                                n74 n74Var3 = n74Var;
                                y58 y58Var2 = y58Var;
                                switch (b42) {
                                    case 0:
                                        if (n74Var3 instanceof by9) {
                                            njb njbVar = ((bjb) y58Var2).k2.g1;
                                            if (njbVar != null) {
                                                njbVar.B();
                                            }
                                        } else {
                                            y58Var2.v0(n74Var3);
                                        }
                                        m8 m8Var = y58Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        m8 m8Var2 = y58Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        y58Var2.x0(n74Var3, true);
                                        y58Var2.i0();
                                        m8 m8Var3 = y58Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        y58Var2.x0(null, true);
                                        y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                        m8 m8Var4 = y58Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        y58Var2.x0(null, true);
                                        y58Var2.E0((nd6) n74Var3);
                                        m8 m8Var5 = y58Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (n74Var3 instanceof xbb) {
                                            ((xbb) n74Var3).r(true);
                                        } else if (n74Var3 instanceof hc9) {
                                            ((hc9) n74Var3).r(true);
                                        } else if (n74Var3 instanceof by9) {
                                            by9 by9Var = (by9) n74Var3;
                                            by9Var.w0 = !by9Var.w0;
                                            by9Var.invalidate();
                                        } else {
                                            ((ei8) n74Var3).r(true);
                                        }
                                        m8 m8Var6 = y58Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        n74Var3.bringToFront();
                                        m8 m8Var7 = y58Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        u58 u58Var2 = y58Var2.v0;
                                        if (n74Var3 != null) {
                                            PointF K0 = y58Var2.K0(n74Var3);
                                            if (n74Var3 instanceof xbb) {
                                                n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                                xbbVar.setDelegate(y58Var2);
                                                u58Var2.addView(xbbVar);
                                                y58Var2.W();
                                                n74Var2 = xbbVar;
                                            } else if (n74Var3 instanceof tge) {
                                                tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                                tgeVar.setDelegate(y58Var2);
                                                tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                                u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                                y58Var2.W();
                                                n74Var2 = tgeVar;
                                            }
                                            y58Var2.u0(n74Var2);
                                            y58Var2.x0(null, true);
                                            y58Var2.U(n74Var2);
                                        }
                                        m8 m8Var8 = y58Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(ki6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: d58
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                n74 n74Var2;
                                byte b42 = b3;
                                n74 n74Var3 = n74Var;
                                y58 y58Var2 = y58Var;
                                switch (b42) {
                                    case 0:
                                        if (n74Var3 instanceof by9) {
                                            njb njbVar = ((bjb) y58Var2).k2.g1;
                                            if (njbVar != null) {
                                                njbVar.B();
                                            }
                                        } else {
                                            y58Var2.v0(n74Var3);
                                        }
                                        m8 m8Var = y58Var2.n1;
                                        if (m8Var != null && m8Var.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        m8 m8Var2 = y58Var2.n1;
                                        if (m8Var2 != null && m8Var2.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        y58Var2.x0(n74Var3, true);
                                        y58Var2.i0();
                                        m8 m8Var3 = y58Var2.n1;
                                        if (m8Var3 != null && m8Var3.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        y58Var2.x0(null, true);
                                        y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                        m8 m8Var4 = y58Var2.n1;
                                        if (m8Var4 != null && m8Var4.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        y58Var2.x0(null, true);
                                        y58Var2.E0((nd6) n74Var3);
                                        m8 m8Var5 = y58Var2.n1;
                                        if (m8Var5 != null && m8Var5.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (n74Var3 instanceof xbb) {
                                            ((xbb) n74Var3).r(true);
                                        } else if (n74Var3 instanceof hc9) {
                                            ((hc9) n74Var3).r(true);
                                        } else if (n74Var3 instanceof by9) {
                                            by9 by9Var = (by9) n74Var3;
                                            by9Var.w0 = !by9Var.w0;
                                            by9Var.invalidate();
                                        } else {
                                            ((ei8) n74Var3).r(true);
                                        }
                                        m8 m8Var6 = y58Var2.n1;
                                        if (m8Var6 != null && m8Var6.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        n74Var3.bringToFront();
                                        m8 m8Var7 = y58Var2.n1;
                                        if (m8Var7 != null && m8Var7.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        u58 u58Var2 = y58Var2.v0;
                                        if (n74Var3 != null) {
                                            PointF K0 = y58Var2.K0(n74Var3);
                                            if (n74Var3 instanceof xbb) {
                                                n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                                xbbVar.setDelegate(y58Var2);
                                                u58Var2.addView(xbbVar);
                                                y58Var2.W();
                                                n74Var2 = xbbVar;
                                            } else if (n74Var3 instanceof tge) {
                                                tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                                tgeVar.setDelegate(y58Var2);
                                                tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                                u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                                y58Var2.W();
                                                n74Var2 = tgeVar;
                                            }
                                            y58Var2.u0(n74Var2);
                                            y58Var2.x0(null, true);
                                            y58Var2.U(n74Var2);
                                        }
                                        m8 m8Var8 = y58Var2.n1;
                                        if (m8Var8 != null && m8Var8.isShowing()) {
                                            y58Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, nqh.o(-2, 44));
                } else if (n74Var instanceof pk6) {
                    TextView X = y58Var.X(1, ki6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b42 = b4;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b42) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, nqh.o(-2, 44));
                } else if (n74Var instanceof nd6) {
                    TextView X2 = y58Var.X(1, ki6.M0(2131747235, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b42 = b6;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b42) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, nqh.o(-2, 44));
                }
                if ((n74Var instanceof xbb) || (n74Var instanceof by9) || (n74Var instanceof ei8) || (n74Var instanceof hc9)) {
                    TextView X3 = y58Var.X(4, ki6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b42 = b7;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b42) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, nqh.o(-2, 44));
                }
                boolean z2 = n74Var instanceof ei8;
                if (u58Var.indexOfChild(n74Var) != u58Var.getChildCount() - 1 && !(n74Var instanceof hc9)) {
                    TextView textView3 = new TextView(y58Var.getContext());
                    cke.X(textView3, aje.y8, hr5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(nm.o());
                    textView3.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ki6.M0(2131747240, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b42 = b8;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b42) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, nqh.o(-2, 44));
                } else if (!(n74Var instanceof ae1) && !z2 && !z && !(n74Var instanceof by9) && !(n74Var instanceof pk6) && !(n74Var instanceof nuf) && !(n74Var instanceof nd6) && !(n74Var instanceof hc9)) {
                    TextView textView4 = new TextView(y58Var.getContext());
                    cke.X(textView4, aje.y8, hr5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(nm.o());
                    textView4.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ki6.M0(2131747236, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: d58
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n74 n74Var2;
                            byte b42 = b9;
                            n74 n74Var3 = n74Var;
                            y58 y58Var2 = y58Var;
                            switch (b42) {
                                case 0:
                                    if (n74Var3 instanceof by9) {
                                        njb njbVar = ((bjb) y58Var2).k2.g1;
                                        if (njbVar != null) {
                                            njbVar.B();
                                        }
                                    } else {
                                        y58Var2.v0(n74Var3);
                                    }
                                    m8 m8Var = y58Var2.n1;
                                    if (m8Var != null && m8Var.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((tge) n74Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    m8 m8Var2 = y58Var2.n1;
                                    if (m8Var2 != null && m8Var2.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y58Var2.x0(n74Var3, true);
                                    y58Var2.i0();
                                    m8 m8Var3 = y58Var2.n1;
                                    if (m8Var3 != null && m8Var3.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y58Var2.x0(null, true);
                                    y58Var2.F0((pk6) n74Var3, new yf7(y58Var2, n74Var3, (byte) 7));
                                    m8 m8Var4 = y58Var2.n1;
                                    if (m8Var4 != null && m8Var4.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y58Var2.x0(null, true);
                                    y58Var2.E0((nd6) n74Var3);
                                    m8 m8Var5 = y58Var2.n1;
                                    if (m8Var5 != null && m8Var5.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (n74Var3 instanceof xbb) {
                                        ((xbb) n74Var3).r(true);
                                    } else if (n74Var3 instanceof hc9) {
                                        ((hc9) n74Var3).r(true);
                                    } else if (n74Var3 instanceof by9) {
                                        by9 by9Var = (by9) n74Var3;
                                        by9Var.w0 = !by9Var.w0;
                                        by9Var.invalidate();
                                    } else {
                                        ((ei8) n74Var3).r(true);
                                    }
                                    m8 m8Var6 = y58Var2.n1;
                                    if (m8Var6 != null && m8Var6.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    n74Var3.bringToFront();
                                    m8 m8Var7 = y58Var2.n1;
                                    if (m8Var7 != null && m8Var7.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    u58 u58Var2 = y58Var2.v0;
                                    if (n74Var3 != null) {
                                        PointF K0 = y58Var2.K0(n74Var3);
                                        if (n74Var3 instanceof xbb) {
                                            n74 xbbVar = new xbb(y58Var2.getContext(), (xbb) n74Var3, K0);
                                            xbbVar.setDelegate(y58Var2);
                                            u58Var2.addView(xbbVar);
                                            y58Var2.W();
                                            n74Var2 = xbbVar;
                                        } else if (n74Var3 instanceof tge) {
                                            tge tgeVar = new tge(y58Var2.getContext(), (tge) n74Var3, K0);
                                            tgeVar.setDelegate(y58Var2);
                                            tgeVar.setMaxWidth(y58Var2.x1 - nm.M(32.0f));
                                            u58Var2.addView(tgeVar, nqh.c(-2.0f, -2));
                                            y58Var2.W();
                                            n74Var2 = tgeVar;
                                        }
                                        y58Var2.u0(n74Var2);
                                        y58Var2.x0(null, true);
                                        y58Var2.U(n74Var2);
                                    }
                                    m8 m8Var8 = y58Var2.n1;
                                    if (m8Var8 != null && m8Var8.isShowing()) {
                                        y58Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, nqh.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = aje.c6;
                    int u0 = aje.u0(i2, hr5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    cke.R(childAt, aje.Y(u0, i4, i5, i6, i3), null, cke.M(i2), hr5Var);
                    i++;
                }
                y58Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
