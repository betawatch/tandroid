// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd8 b;
    public final /* synthetic */ jb4 c;

    public /* synthetic */ yc8(xd8 xd8Var, jb4 jb4Var, byte b) {
        this.a = b;
        this.b = xd8Var;
        this.c = jb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final jb4 jb4Var = this.c;
        final xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.v0(jb4Var);
                break;
            default:
                td8 td8Var = xd8Var.v0;
                jd8 jd8Var = xd8Var.u1;
                fx5 fx5Var = xd8Var.m1;
                LinearLayout linearLayout = new LinearLayout(xd8Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = jb4Var instanceof ph7;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(xd8Var.getContext());
                    n9c.X(textView, l8c.y8, fx5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(cn.o());
                    textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(xo6.M0(2131747234, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b4 = b2;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b4) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, mgf.o(-2, 44));
                }
                final byte b4 = 3;
                if (jb4Var instanceof d6c) {
                    TextView textView2 = new TextView(xd8Var.getContext());
                    n9c.X(textView2, l8c.y8, fx5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(cn.o());
                    textView2.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!jd8Var.c() || jd8Var.d) && xd8Var.d2 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(xo6.M0(2131747232, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: dd8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                jb4 jb4Var2;
                                byte b42 = b5;
                                jb4 jb4Var3 = jb4Var;
                                xd8 xd8Var2 = xd8Var;
                                switch (b42) {
                                    case 0:
                                        if (jb4Var3 instanceof r7a) {
                                            jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                            if (jvbVar != null) {
                                                jvbVar.B();
                                            }
                                        } else {
                                            xd8Var2.v0(jb4Var3);
                                        }
                                        o8 o8Var = xd8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                        o8 o8Var2 = xd8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        xd8Var2.x0(jb4Var3, true);
                                        xd8Var2.i0();
                                        o8 o8Var3 = xd8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        xd8Var2.x0(null, true);
                                        xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                        o8 o8Var4 = xd8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        xd8Var2.x0(null, true);
                                        xd8Var2.E0((yj6) jb4Var3);
                                        o8 o8Var5 = xd8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (jb4Var3 instanceof mnb) {
                                            ((mnb) jb4Var3).r(true);
                                        } else if (jb4Var3 instanceof nl9) {
                                            ((nl9) jb4Var3).r(true);
                                        } else if (jb4Var3 instanceof r7a) {
                                            r7a r7aVar = (r7a) jb4Var3;
                                            r7aVar.w0 = !r7aVar.w0;
                                            r7aVar.invalidate();
                                        } else {
                                            ((sq8) jb4Var3).r(true);
                                        }
                                        o8 o8Var6 = xd8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        jb4Var3.bringToFront();
                                        o8 o8Var7 = xd8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        td8 td8Var2 = xd8Var2.v0;
                                        if (jb4Var3 != null) {
                                            PointF K0 = xd8Var2.K0(jb4Var3);
                                            if (jb4Var3 instanceof mnb) {
                                                jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                                mnbVar.setDelegate(xd8Var2);
                                                td8Var2.addView(mnbVar);
                                                xd8Var2.W();
                                                jb4Var2 = mnbVar;
                                            } else if (jb4Var3 instanceof d6c) {
                                                d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                                d6cVar.setDelegate(xd8Var2);
                                                d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                                td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                                xd8Var2.W();
                                                jb4Var2 = d6cVar;
                                            }
                                            xd8Var2.u0(jb4Var2);
                                            xd8Var2.x0(null, true);
                                            xd8Var2.U(jb4Var2);
                                        }
                                        o8 o8Var8 = xd8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(xo6.M0(2131746997, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: dd8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                jb4 jb4Var2;
                                byte b42 = b3;
                                jb4 jb4Var3 = jb4Var;
                                xd8 xd8Var2 = xd8Var;
                                switch (b42) {
                                    case 0:
                                        if (jb4Var3 instanceof r7a) {
                                            jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                            if (jvbVar != null) {
                                                jvbVar.B();
                                            }
                                        } else {
                                            xd8Var2.v0(jb4Var3);
                                        }
                                        o8 o8Var = xd8Var2.n1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                        o8 o8Var2 = xd8Var2.n1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        xd8Var2.x0(jb4Var3, true);
                                        xd8Var2.i0();
                                        o8 o8Var3 = xd8Var2.n1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        xd8Var2.x0(null, true);
                                        xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                        o8 o8Var4 = xd8Var2.n1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        xd8Var2.x0(null, true);
                                        xd8Var2.E0((yj6) jb4Var3);
                                        o8 o8Var5 = xd8Var2.n1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (jb4Var3 instanceof mnb) {
                                            ((mnb) jb4Var3).r(true);
                                        } else if (jb4Var3 instanceof nl9) {
                                            ((nl9) jb4Var3).r(true);
                                        } else if (jb4Var3 instanceof r7a) {
                                            r7a r7aVar = (r7a) jb4Var3;
                                            r7aVar.w0 = !r7aVar.w0;
                                            r7aVar.invalidate();
                                        } else {
                                            ((sq8) jb4Var3).r(true);
                                        }
                                        o8 o8Var6 = xd8Var2.n1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        jb4Var3.bringToFront();
                                        o8 o8Var7 = xd8Var2.n1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        td8 td8Var2 = xd8Var2.v0;
                                        if (jb4Var3 != null) {
                                            PointF K0 = xd8Var2.K0(jb4Var3);
                                            if (jb4Var3 instanceof mnb) {
                                                jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                                mnbVar.setDelegate(xd8Var2);
                                                td8Var2.addView(mnbVar);
                                                xd8Var2.W();
                                                jb4Var2 = mnbVar;
                                            } else if (jb4Var3 instanceof d6c) {
                                                d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                                d6cVar.setDelegate(xd8Var2);
                                                d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                                td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                                xd8Var2.W();
                                                jb4Var2 = d6cVar;
                                            }
                                            xd8Var2.u0(jb4Var2);
                                            xd8Var2.x0(null, true);
                                            xd8Var2.U(jb4Var2);
                                        }
                                        o8 o8Var8 = xd8Var2.n1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            xd8Var2.n1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, mgf.o(-2, 44));
                } else if (jb4Var instanceof dr6) {
                    TextView X = xd8Var.X(1, xo6.M0(2131747232, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b42 = b4;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b42) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, mgf.o(-2, 44));
                } else if (jb4Var instanceof yj6) {
                    TextView X2 = xd8Var.X(1, xo6.M0(2131747232, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b42 = b6;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b42) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, mgf.o(-2, 44));
                }
                if ((jb4Var instanceof mnb) || (jb4Var instanceof r7a) || (jb4Var instanceof sq8) || (jb4Var instanceof nl9)) {
                    TextView X3 = xd8Var.X(4, xo6.M0(2131750608, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b42 = b7;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b42) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, mgf.o(-2, 44));
                }
                boolean z2 = jb4Var instanceof sq8;
                if (td8Var.indexOfChild(jb4Var) != td8Var.getChildCount() - 1 && !(jb4Var instanceof nl9)) {
                    TextView textView3 = new TextView(xd8Var.getContext());
                    n9c.X(textView3, l8c.y8, fx5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(cn.o());
                    textView3.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(xo6.M0(2131747237, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b42 = b8;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b42) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, mgf.o(-2, 44));
                } else if (!(jb4Var instanceof pf1) && !z2 && !z && !(jb4Var instanceof r7a) && !(jb4Var instanceof dr6) && !(jb4Var instanceof wkd) && !(jb4Var instanceof yj6) && !(jb4Var instanceof nl9)) {
                    TextView textView4 = new TextView(xd8Var.getContext());
                    n9c.X(textView4, l8c.y8, fx5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(cn.o());
                    textView4.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(xo6.M0(2131747233, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: dd8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            jb4 jb4Var2;
                            byte b42 = b9;
                            jb4 jb4Var3 = jb4Var;
                            xd8 xd8Var2 = xd8Var;
                            switch (b42) {
                                case 0:
                                    if (jb4Var3 instanceof r7a) {
                                        jvb jvbVar = ((xub) xd8Var2).k2.g1;
                                        if (jvbVar != null) {
                                            jvbVar.B();
                                        }
                                    } else {
                                        xd8Var2.v0(jb4Var3);
                                    }
                                    o8 o8Var = xd8Var2.n1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((d6c) jb4Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    o8 o8Var2 = xd8Var2.n1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    xd8Var2.x0(jb4Var3, true);
                                    xd8Var2.i0();
                                    o8 o8Var3 = xd8Var2.n1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.F0((dr6) jb4Var3, new nn7(xd8Var2, jb4Var3, (byte) 7));
                                    o8 o8Var4 = xd8Var2.n1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    xd8Var2.x0(null, true);
                                    xd8Var2.E0((yj6) jb4Var3);
                                    o8 o8Var5 = xd8Var2.n1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (jb4Var3 instanceof mnb) {
                                        ((mnb) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof nl9) {
                                        ((nl9) jb4Var3).r(true);
                                    } else if (jb4Var3 instanceof r7a) {
                                        r7a r7aVar = (r7a) jb4Var3;
                                        r7aVar.w0 = !r7aVar.w0;
                                        r7aVar.invalidate();
                                    } else {
                                        ((sq8) jb4Var3).r(true);
                                    }
                                    o8 o8Var6 = xd8Var2.n1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    jb4Var3.bringToFront();
                                    o8 o8Var7 = xd8Var2.n1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    td8 td8Var2 = xd8Var2.v0;
                                    if (jb4Var3 != null) {
                                        PointF K0 = xd8Var2.K0(jb4Var3);
                                        if (jb4Var3 instanceof mnb) {
                                            jb4 mnbVar = new mnb(xd8Var2.getContext(), (mnb) jb4Var3, K0);
                                            mnbVar.setDelegate(xd8Var2);
                                            td8Var2.addView(mnbVar);
                                            xd8Var2.W();
                                            jb4Var2 = mnbVar;
                                        } else if (jb4Var3 instanceof d6c) {
                                            d6c d6cVar = new d6c(xd8Var2.getContext(), (d6c) jb4Var3, K0);
                                            d6cVar.setDelegate(xd8Var2);
                                            d6cVar.setMaxWidth(xd8Var2.x1 - cn.M(32.0f));
                                            td8Var2.addView(d6cVar, mgf.c(-2.0f, -2));
                                            xd8Var2.W();
                                            jb4Var2 = d6cVar;
                                        }
                                        xd8Var2.u0(jb4Var2);
                                        xd8Var2.x0(null, true);
                                        xd8Var2.U(jb4Var2);
                                    }
                                    o8 o8Var8 = xd8Var2.n1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        xd8Var2.n1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, mgf.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = l8c.c6;
                    int u0 = l8c.u0(i2, fx5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    n9c.R(childAt, l8c.Y(u0, i4, i5, i6, i3), null, n9c.M(i2), fx5Var);
                    i++;
                }
                xd8Var.o1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
