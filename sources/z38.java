// default package

import android.R;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y48 b;
    public final /* synthetic */ r64 c;

    public /* synthetic */ z38(y48 y48Var, r64 r64Var, byte b) {
        this.a = b;
        this.b = y48Var;
        this.c = r64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final r64 r64Var = this.c;
        final y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.v0(r64Var);
                break;
            default:
                s48 s48Var = y48Var.r0;
                i48 i48Var = y48Var.o1;
                hq5 hq5Var = y48Var.g1;
                LinearLayout linearLayout = new LinearLayout(y48Var.getContext());
                final byte b2 = 0;
                linearLayout.setOrientation(0);
                boolean z = r64Var instanceof z97;
                final byte b3 = 1;
                if (!z) {
                    TextView textView = new TextView(y48Var.getContext());
                    lxb.X(textView, nwb.E8, hq5Var);
                    textView.setGravity(16);
                    textView.setLines(1);
                    textView.setSingleLine();
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTypeface(bm.o());
                    textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView.setTextSize(1, 14.0f);
                    textView.setTag(0);
                    textView.setText(kh6.M0(2131747338, "PaintDelete"));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b4 = b2;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b4) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView, k1f.o(-2, 44));
                }
                final byte b4 = 3;
                if (r64Var instanceof gub) {
                    TextView textView2 = new TextView(y48Var.getContext());
                    lxb.X(textView2, nwb.E8, hq5Var);
                    textView2.setGravity(16);
                    textView2.setLines(1);
                    textView2.setSingleLine();
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTypeface(bm.o());
                    textView2.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    if ((!i48Var.c() || i48Var.d) && y48Var.X1 <= 0) {
                        textView2.setTag(1);
                        textView2.setText(kh6.M0(2131747336, null));
                        final byte b5 = 2;
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: d48
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                r64 r64Var2;
                                byte b42 = b5;
                                r64 r64Var3 = r64Var;
                                y48 y48Var2 = y48Var;
                                switch (b42) {
                                    case 0:
                                        if (r64Var3 instanceof nx9) {
                                            wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                            if (wjbVar != null) {
                                                wjbVar.B();
                                            }
                                        } else {
                                            y48Var2.v0(r64Var3);
                                        }
                                        o8 o8Var = y48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        o8 o8Var2 = y48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        y48Var2.x0(r64Var3, true);
                                        y48Var2.i0();
                                        o8 o8Var3 = y48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        y48Var2.x0(null, true);
                                        y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                        o8 o8Var4 = y48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        y48Var2.x0(null, true);
                                        y48Var2.E0((lc6) r64Var3);
                                        o8 o8Var5 = y48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (r64Var3 instanceof hcb) {
                                            ((hcb) r64Var3).r(true);
                                        } else if (r64Var3 instanceof zb9) {
                                            ((zb9) r64Var3).r(true);
                                        } else if (r64Var3 instanceof nx9) {
                                            nx9 nx9Var = (nx9) r64Var3;
                                            nx9Var.t0 = !nx9Var.t0;
                                            nx9Var.invalidate();
                                        } else {
                                            ((qh8) r64Var3).r(true);
                                        }
                                        o8 o8Var6 = y48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        r64Var3.bringToFront();
                                        o8 o8Var7 = y48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        s48 s48Var2 = y48Var2.r0;
                                        if (r64Var3 != null) {
                                            PointF K0 = y48Var2.K0(r64Var3);
                                            if (r64Var3 instanceof hcb) {
                                                r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                                hcbVar.setDelegate(y48Var2);
                                                s48Var2.addView(hcbVar);
                                                y48Var2.W();
                                                r64Var2 = hcbVar;
                                            } else if (r64Var3 instanceof gub) {
                                                gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                                gubVar.setDelegate(y48Var2);
                                                gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                                s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                                y48Var2.W();
                                                r64Var2 = gubVar;
                                            }
                                            y48Var2.u0(r64Var2);
                                            y48Var2.x0(null, true);
                                            y48Var2.U(r64Var2);
                                        }
                                        o8 o8Var8 = y48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    } else {
                        textView2.setTag(3);
                        textView2.setText(kh6.M0(2131747101, null));
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: d48
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                r64 r64Var2;
                                byte b42 = b3;
                                r64 r64Var3 = r64Var;
                                y48 y48Var2 = y48Var;
                                switch (b42) {
                                    case 0:
                                        if (r64Var3 instanceof nx9) {
                                            wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                            if (wjbVar != null) {
                                                wjbVar.B();
                                            }
                                        } else {
                                            y48Var2.v0(r64Var3);
                                        }
                                        o8 o8Var = y48Var2.h1;
                                        if (o8Var != null && o8Var.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        try {
                                            ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        o8 o8Var2 = y48Var2.h1;
                                        if (o8Var2 != null && o8Var2.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        y48Var2.x0(r64Var3, true);
                                        y48Var2.i0();
                                        o8 o8Var3 = y48Var2.h1;
                                        if (o8Var3 != null && o8Var3.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 3:
                                        y48Var2.x0(null, true);
                                        y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                        o8 o8Var4 = y48Var2.h1;
                                        if (o8Var4 != null && o8Var4.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 4:
                                        y48Var2.x0(null, true);
                                        y48Var2.E0((lc6) r64Var3);
                                        o8 o8Var5 = y48Var2.h1;
                                        if (o8Var5 != null && o8Var5.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 5:
                                        if (r64Var3 instanceof hcb) {
                                            ((hcb) r64Var3).r(true);
                                        } else if (r64Var3 instanceof zb9) {
                                            ((zb9) r64Var3).r(true);
                                        } else if (r64Var3 instanceof nx9) {
                                            nx9 nx9Var = (nx9) r64Var3;
                                            nx9Var.t0 = !nx9Var.t0;
                                            nx9Var.invalidate();
                                        } else {
                                            ((qh8) r64Var3).r(true);
                                        }
                                        o8 o8Var6 = y48Var2.h1;
                                        if (o8Var6 != null && o8Var6.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    case 6:
                                        r64Var3.bringToFront();
                                        o8 o8Var7 = y48Var2.h1;
                                        if (o8Var7 != null && o8Var7.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                    default:
                                        s48 s48Var2 = y48Var2.r0;
                                        if (r64Var3 != null) {
                                            PointF K0 = y48Var2.K0(r64Var3);
                                            if (r64Var3 instanceof hcb) {
                                                r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                                hcbVar.setDelegate(y48Var2);
                                                s48Var2.addView(hcbVar);
                                                y48Var2.W();
                                                r64Var2 = hcbVar;
                                            } else if (r64Var3 instanceof gub) {
                                                gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                                gubVar.setDelegate(y48Var2);
                                                gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                                s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                                y48Var2.W();
                                                r64Var2 = gubVar;
                                            }
                                            y48Var2.u0(r64Var2);
                                            y48Var2.x0(null, true);
                                            y48Var2.U(r64Var2);
                                        }
                                        o8 o8Var8 = y48Var2.h1;
                                        if (o8Var8 != null && o8Var8.isShowing()) {
                                            y48Var2.h1.d(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    linearLayout.addView(textView2, k1f.o(-2, 44));
                } else if (r64Var instanceof pj6) {
                    TextView X = y48Var.X(1, kh6.M0(2131747336, null));
                    X.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b42 = b4;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b42) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X, k1f.o(-2, 44));
                } else if (r64Var instanceof lc6) {
                    TextView X2 = y48Var.X(1, kh6.M0(2131747336, null));
                    final byte b6 = 4;
                    X2.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b42 = b6;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b42) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X2, k1f.o(-2, 44));
                }
                if ((r64Var instanceof hcb) || (r64Var instanceof nx9) || (r64Var instanceof qh8) || (r64Var instanceof zb9)) {
                    TextView X3 = y48Var.X(4, kh6.M0(2131750643, null));
                    final byte b7 = 5;
                    X3.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b42 = b7;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b42) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(X3, k1f.o(-2, 44));
                }
                boolean z2 = r64Var instanceof qh8;
                if (s48Var.indexOfChild(r64Var) != s48Var.getChildCount() - 1 && !(r64Var instanceof zb9)) {
                    TextView textView3 = new TextView(y48Var.getContext());
                    lxb.X(textView3, nwb.E8, hq5Var);
                    textView3.setLines(1);
                    textView3.setSingleLine();
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity(16);
                    textView3.setTypeface(bm.o());
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(kh6.M0(2131747341, null));
                    final byte b8 = 6;
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b42 = b8;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b42) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, k1f.o(-2, 44));
                } else if (!(r64Var instanceof vd1) && !z2 && !z && !(r64Var instanceof nx9) && !(r64Var instanceof pj6) && !(r64Var instanceof d6d) && !(r64Var instanceof lc6) && !(r64Var instanceof zb9)) {
                    TextView textView4 = new TextView(y48Var.getContext());
                    lxb.X(textView4, nwb.E8, hq5Var);
                    textView4.setLines(1);
                    textView4.setSingleLine();
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity(16);
                    textView4.setTypeface(bm.o());
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(kh6.M0(2131747337, "PaintDuplicate"));
                    final byte b9 = 7;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: d48
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            r64 r64Var2;
                            byte b42 = b9;
                            r64 r64Var3 = r64Var;
                            y48 y48Var2 = y48Var;
                            switch (b42) {
                                case 0:
                                    if (r64Var3 instanceof nx9) {
                                        wjb wjbVar = ((kjb) y48Var2).e2.d1;
                                        if (wjbVar != null) {
                                            wjbVar.B();
                                        }
                                    } else {
                                        y48Var2.v0(r64Var3);
                                    }
                                    o8 o8Var = y48Var2.h1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 1:
                                    try {
                                        ((gub) r64Var3).getEditText().onTextContextMenuItem(R.id.pasteAsPlainText);
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    o8 o8Var2 = y48Var2.h1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 2:
                                    y48Var2.x0(r64Var3, true);
                                    y48Var2.i0();
                                    o8 o8Var3 = y48Var2.h1;
                                    if (o8Var3 != null && o8Var3.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    y48Var2.x0(null, true);
                                    y48Var2.F0((pj6) r64Var3, new lg7(y48Var2, r64Var3, (byte) 5));
                                    o8 o8Var4 = y48Var2.h1;
                                    if (o8Var4 != null && o8Var4.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 4:
                                    y48Var2.x0(null, true);
                                    y48Var2.E0((lc6) r64Var3);
                                    o8 o8Var5 = y48Var2.h1;
                                    if (o8Var5 != null && o8Var5.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (r64Var3 instanceof hcb) {
                                        ((hcb) r64Var3).r(true);
                                    } else if (r64Var3 instanceof zb9) {
                                        ((zb9) r64Var3).r(true);
                                    } else if (r64Var3 instanceof nx9) {
                                        nx9 nx9Var = (nx9) r64Var3;
                                        nx9Var.t0 = !nx9Var.t0;
                                        nx9Var.invalidate();
                                    } else {
                                        ((qh8) r64Var3).r(true);
                                    }
                                    o8 o8Var6 = y48Var2.h1;
                                    if (o8Var6 != null && o8Var6.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                case 6:
                                    r64Var3.bringToFront();
                                    o8 o8Var7 = y48Var2.h1;
                                    if (o8Var7 != null && o8Var7.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    s48 s48Var2 = y48Var2.r0;
                                    if (r64Var3 != null) {
                                        PointF K0 = y48Var2.K0(r64Var3);
                                        if (r64Var3 instanceof hcb) {
                                            r64 hcbVar = new hcb(y48Var2.getContext(), (hcb) r64Var3, K0);
                                            hcbVar.setDelegate(y48Var2);
                                            s48Var2.addView(hcbVar);
                                            y48Var2.W();
                                            r64Var2 = hcbVar;
                                        } else if (r64Var3 instanceof gub) {
                                            gub gubVar = new gub(y48Var2.getContext(), (gub) r64Var3, K0);
                                            gubVar.setDelegate(y48Var2);
                                            gubVar.setMaxWidth(y48Var2.r1 - bm.M(32.0f));
                                            s48Var2.addView(gubVar, k1f.c(-2.0f, -2));
                                            y48Var2.W();
                                            r64Var2 = gubVar;
                                        }
                                        y48Var2.u0(r64Var2);
                                        y48Var2.x0(null, true);
                                        y48Var2.U(r64Var2);
                                    }
                                    o8 o8Var8 = y48Var2.h1;
                                    if (o8Var8 != null && o8Var8.isShowing()) {
                                        y48Var2.h1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView4, k1f.o(-2, 44));
                }
                int i = 0;
                while (i < linearLayout.getChildCount()) {
                    View childAt = linearLayout.getChildAt(i);
                    int i2 = nwb.i6;
                    int w0 = nwb.w0(i2, hq5Var);
                    int i3 = 8;
                    int i4 = i == 0 ? 8 : 0;
                    int i5 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    int i6 = i == linearLayout.getChildCount() - 1 ? 8 : 0;
                    if (i != 0) {
                        i3 = 0;
                    }
                    lxb.R(childAt, nwb.a0(w0, i4, i5, i6, i3), null, lxb.M(i2), hq5Var);
                    i++;
                }
                y48Var.i1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
