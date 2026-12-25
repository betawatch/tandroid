// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;
    public final /* synthetic */ hb4 c;

    public /* synthetic */ yb8(xc8 xc8Var, hb4 hb4Var, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = hb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final hb4 hb4Var = this.c;
        final xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.v0(hb4Var);
                break;
            default:
                tc8 tc8Var = xc8Var.v0;
                jc8 jc8Var = xc8Var.u1;
                bx5 bx5Var = xc8Var.m1;
                LinearLayout linearLayout = new LinearLayout(xc8Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = hb4Var instanceof ah7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(xc8Var.getContext());
                    f8c.X(textView, d7c.y8, bx5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(cn.o());
                    textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(uo6.M0(2131747237, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b4 = b2;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b4) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, eff.o(-2, 44));
                }
                final byte b4 = 3;
                if (hb4Var instanceof w4c) {
                    TextView textView2 = new TextView(xc8Var.getContext());
                    f8c.X(textView2, d7c.y8, bx5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(cn.o());
                    textView2.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!jc8Var.c() || jc8Var.d) && xc8Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(uo6.M0(2131747235, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: cc8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                hb4 hb4Var2;
                                byte b42 = b5;
                                hb4 hb4Var3 = hb4Var;
                                xc8 xc8Var2 = xc8Var;
                                switch (b42) {
                                    case 0:
                                        if (hb4Var3 instanceof r6a) {
                                            kub kubVar = ((ytb) xc8Var2).k2.g1;
                                            if (kubVar != null) {
                                                kubVar.B();
                                            }
                                        } else {
                                            xc8Var2.v0(hb4Var3);
                                        }
                                        o8 o8Var = xc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        o8 o8Var2 = xc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        xc8Var2.x0(hb4Var3, true);
                                        xc8Var2.i0();
                                        o8 o8Var3 = xc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                        o8 o8Var4 = xc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.E0((wj6) hb4Var3);
                                        o8 o8Var5 = xc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (hb4Var3 instanceof nmb) {
                                            ((nmb) hb4Var3).r(true);
                                        } else if (hb4Var3 instanceof nk9) {
                                            ((nk9) hb4Var3).r(true);
                                        } else if (hb4Var3 instanceof r6a) {
                                            r6a r6aVar = (r6a) hb4Var3;
                                            r6aVar.w0 = !r6aVar.w0;
                                            r6aVar.invalidate();
                                        } else {
                                            ((sp8) hb4Var3).r(true);
                                        }
                                        o8 o8Var6 = xc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        hb4Var3.bringToFront();
                                        o8 o8Var7 = xc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        tc8 tc8Var2 = xc8Var2.v0;
                                        if (hb4Var3 != null) {
                                            PointF K0 = xc8Var2.K0(hb4Var3);
                                            if (hb4Var3 instanceof nmb) {
                                                hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                                nmbVar.setDelegate(xc8Var2);
                                                tc8Var2.addView(nmbVar);
                                                xc8Var2.W();
                                                hb4Var2 = nmbVar;
                                            } else if (hb4Var3 instanceof w4c) {
                                                w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                                w4cVar.setDelegate(xc8Var2);
                                                w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                                tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                                xc8Var2.W();
                                                hb4Var2 = w4cVar;
                                            }
                                            xc8Var2.u0(hb4Var2);
                                            xc8Var2.x0(null, true);
                                            xc8Var2.U(hb4Var2);
                                        }
                                        o8 o8Var8 = xc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(uo6.M0(2131747000, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: cc8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                hb4 hb4Var2;
                                byte b42 = b3;
                                hb4 hb4Var3 = hb4Var;
                                xc8 xc8Var2 = xc8Var;
                                switch (b42) {
                                    case 0:
                                        if (hb4Var3 instanceof r6a) {
                                            kub kubVar = ((ytb) xc8Var2).k2.g1;
                                            if (kubVar != null) {
                                                kubVar.B();
                                            }
                                        } else {
                                            xc8Var2.v0(hb4Var3);
                                        }
                                        o8 o8Var = xc8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        o8 o8Var2 = xc8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        xc8Var2.x0(hb4Var3, true);
                                        xc8Var2.i0();
                                        o8 o8Var3 = xc8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                        o8 o8Var4 = xc8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        xc8Var2.x0(null, true);
                                        xc8Var2.E0((wj6) hb4Var3);
                                        o8 o8Var5 = xc8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (hb4Var3 instanceof nmb) {
                                            ((nmb) hb4Var3).r(true);
                                        } else if (hb4Var3 instanceof nk9) {
                                            ((nk9) hb4Var3).r(true);
                                        } else if (hb4Var3 instanceof r6a) {
                                            r6a r6aVar = (r6a) hb4Var3;
                                            r6aVar.w0 = !r6aVar.w0;
                                            r6aVar.invalidate();
                                        } else {
                                            ((sp8) hb4Var3).r(true);
                                        }
                                        o8 o8Var6 = xc8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        hb4Var3.bringToFront();
                                        o8 o8Var7 = xc8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        tc8 tc8Var2 = xc8Var2.v0;
                                        if (hb4Var3 != null) {
                                            PointF K0 = xc8Var2.K0(hb4Var3);
                                            if (hb4Var3 instanceof nmb) {
                                                hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                                nmbVar.setDelegate(xc8Var2);
                                                tc8Var2.addView(nmbVar);
                                                xc8Var2.W();
                                                hb4Var2 = nmbVar;
                                            } else if (hb4Var3 instanceof w4c) {
                                                w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                                w4cVar.setDelegate(xc8Var2);
                                                w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                                tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                                xc8Var2.W();
                                                hb4Var2 = w4cVar;
                                            }
                                            xc8Var2.u0(hb4Var2);
                                            xc8Var2.x0(null, true);
                                            xc8Var2.U(hb4Var2);
                                        }
                                        o8 o8Var8 = xc8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xc8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, eff.o(-2, 44));
                } else if (hb4Var instanceof ar6) {
                    TextView X = xc8Var.X(1, uo6.M0(2131747235, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b42 = b4;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b42) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, eff.o(-2, 44));
                } else if (hb4Var instanceof wj6) {
                    TextView X2 = xc8Var.X(1, uo6.M0(2131747235, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b42 = b6;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b42) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, eff.o(-2, 44));
                }
                if ((hb4Var instanceof nmb) || (hb4Var instanceof r6a) || (hb4Var instanceof sp8) || (hb4Var instanceof nk9)) {
                    TextView X3 = xc8Var.X(4, uo6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b42 = b7;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b42) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, eff.o(-2, 44));
                }
                boolean z2 = hb4Var instanceof sp8;
                if (tc8Var.indexOfChild(hb4Var) != tc8Var.getChildCount() - 1 && !(hb4Var instanceof nk9)) {
                    TextView textView3 = new TextView(xc8Var.getContext());
                    f8c.X(textView3, d7c.y8, bx5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(cn.o());
                    textView3.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(uo6.M0(2131747240, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b42 = b8;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b42) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, eff.o(-2, 44));
                } else if (!(hb4Var instanceof nf1) && !z2 && !z && !(hb4Var instanceof r6a) && !(hb4Var instanceof ar6) && !(hb4Var instanceof njd) && !(hb4Var instanceof wj6) && !(hb4Var instanceof nk9)) {
                    TextView textView4 = new TextView(xc8Var.getContext());
                    f8c.X(textView4, d7c.y8, bx5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(cn.o());
                    textView4.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(uo6.M0(2131747236, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: cc8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            hb4 hb4Var2;
                            byte b42 = b9;
                            hb4 hb4Var3 = hb4Var;
                            xc8 xc8Var2 = xc8Var;
                            switch (b42) {
                                case 0:
                                    if (hb4Var3 instanceof r6a) {
                                        kub kubVar = ((ytb) xc8Var2).k2.g1;
                                        if (kubVar != null) {
                                            kubVar.B();
                                        }
                                    } else {
                                        xc8Var2.v0(hb4Var3);
                                    }
                                    o8 o8Var = xc8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((w4c) hb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    o8 o8Var2 = xc8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xc8Var2.x0(hb4Var3, true);
                                    xc8Var2.i0();
                                    o8 o8Var3 = xc8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.F0((ar6) hb4Var3, new ym7(xc8Var2, hb4Var3, (byte) 7));
                                    o8 o8Var4 = xc8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xc8Var2.x0(null, true);
                                    xc8Var2.E0((wj6) hb4Var3);
                                    o8 o8Var5 = xc8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (hb4Var3 instanceof nmb) {
                                        ((nmb) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof nk9) {
                                        ((nk9) hb4Var3).r(true);
                                    } else if (hb4Var3 instanceof r6a) {
                                        r6a r6aVar = (r6a) hb4Var3;
                                        r6aVar.w0 = !r6aVar.w0;
                                        r6aVar.invalidate();
                                    } else {
                                        ((sp8) hb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xc8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    hb4Var3.bringToFront();
                                    o8 o8Var7 = xc8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    tc8 tc8Var2 = xc8Var2.v0;
                                    if (hb4Var3 != null) {
                                        PointF K0 = xc8Var2.K0(hb4Var3);
                                        if (hb4Var3 instanceof nmb) {
                                            hb4 nmbVar = new nmb(xc8Var2.getContext(), (nmb) hb4Var3, K0);
                                            nmbVar.setDelegate(xc8Var2);
                                            tc8Var2.addView(nmbVar);
                                            xc8Var2.W();
                                            hb4Var2 = nmbVar;
                                        } else if (hb4Var3 instanceof w4c) {
                                            w4c w4cVar = new w4c(xc8Var2.getContext(), (w4c) hb4Var3, K0);
                                            w4cVar.setDelegate(xc8Var2);
                                            w4cVar.setMaxWidth(xc8Var2.x1 - cn.M(32.0f));
                                            tc8Var2.addView(w4cVar, eff.c(-2.0f, -2));
                                            xc8Var2.W();
                                            hb4Var2 = w4cVar;
                                        }
                                        xc8Var2.u0(hb4Var2);
                                        xc8Var2.x0(null, true);
                                        xc8Var2.U(hb4Var2);
                                    }
                                    o8 o8Var8 = xc8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xc8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, eff.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = d7c.c6;
                    int u0 = d7c.u0(i2, bx5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    f8c.R(childAt, d7c.Y(u0, i4, i5, i6, i3), null, f8c.M(i2), bx5Var);
                    i++;
                }
                xc8Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
