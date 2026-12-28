// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ wi8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + gj7.w1(r0.X).S2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        nl8 nl8Var;
        float f;
        int i;
        TLRPC.Message message;
        zbf zbfVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                float f3 = -photoViewer.G1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.K(f3, photoViewer.G1.b.getStateMirror(), new hi8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (!photoViewer.i2 && !photoViewer.L0()) {
                    photoViewer.W1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!photoViewer.L0() && (nl8Var = photoViewer.d) != null && nl8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.B2(!photoViewer.O, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.i9;
                photoViewer.Z0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.i9;
                xa7 xa7Var = photoViewer.V4;
                if (xa7Var == null || !xa7Var.D4()) {
                    if (photoViewer.J.y0.a()) {
                        photoViewer.s0.U(null, null);
                        break;
                    }
                } else {
                    xa7 xa7Var2 = photoViewer.V4;
                    if (xa7Var2 != null && xa7Var2.D4() && photoViewer.s0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.V4.K1;
                        final x73 x73Var = new x73();
                        g16 J = g16.J(photoViewer.i0, x73Var, photoViewer.s0, true);
                        J.d0(0.0f, -nm.M(46.0f));
                        J.Y(5);
                        xa7 xa7Var3 = photoViewer.V4;
                        if (xa7Var3.W0 == null && xa7Var3.X0 == null) {
                            String str = xa7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!b6f.h(i3).p() && !gj7.w1(photoViewer.X).T3() && !photoViewer.V4.b1) {
                                J.b(R.drawable.msg_block2, ki6.M0(2131748965, null), new Runnable() { // from class: mi8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        x73 x73Var2 = x73Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.i9;
                                                if (!b6f.h(i4).p()) {
                                                    new lt8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                    gj7.w1(i4).o0(true);
                                                    e eVar = photoViewer2.o4;
                                                    if (eVar instanceof yv1) {
                                                        yv1 yv1Var = (yv1) eVar;
                                                        yv1Var.lb(photoViewer2.V4);
                                                        yv1Var.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.i9;
                                                if (!b6f.h(i4).p()) {
                                                    new lt8(photoViewer2.o4, 3, true).show();
                                                    break;
                                                } else {
                                                    new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                    gj7.w1(i4).o0(true);
                                                    e eVar2 = photoViewer2.o4;
                                                    if (eVar2 instanceof yv1) {
                                                        yv1 yv1Var2 = (yv1) eVar2;
                                                        yv1Var2.lb(photoViewer2.V4);
                                                        yv1Var2.nb(photoViewer2.V4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.V4.b1) {
                                J.b(R.drawable.msg_info, ki6.M0(2131754939, null), new nd8(photoViewer, x73Var, (byte) 4), false);
                                if ((photoViewer.o4 instanceof yv1) && !gj7.w1(i3).T3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, ki6.M0(2131745884, null), new Runnable() { // from class: mi8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            x73 x73Var2 = x73Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.i9;
                                                    if (!b6f.h(i4).p()) {
                                                        new lt8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                        gj7.w1(i4).o0(true);
                                                        e eVar = photoViewer2.o4;
                                                        if (eVar instanceof yv1) {
                                                            yv1 yv1Var = (yv1) eVar;
                                                            yv1Var.lb(photoViewer2.V4);
                                                            yv1Var.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.i9;
                                                    if (!b6f.h(i4).p()) {
                                                        new lt8(photoViewer2.o4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                        gj7.w1(i4).o0(true);
                                                        e eVar2 = photoViewer2.o4;
                                                        if (eVar2 instanceof yv1) {
                                                            yv1 yv1Var2 = (yv1) eVar2;
                                                            yv1Var2.lb(photoViewer2.V4);
                                                            yv1Var2.nb(photoViewer2.V4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            if (J.A() <= 0) {
                                J.c0();
                                break;
                            }
                        }
                        g16 M = J.M();
                        a8 a8Var = new a8(0, x73Var, photoViewer.I, true, false);
                        a8Var.setItemHeight(44);
                        a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        a8Var.getTextView().setPadding(ki6.a0 ? 0 : nm.M(40.0f), 0, ki6.a0 ? nm.M(40.0f) : 0, 0);
                        a8Var.setOnClickListener(new so1(J, b3));
                        M.r(a8Var, nqh.o(-1, -2));
                        M.r(new j8(photoViewer.I, x73Var), nqh.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.V4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(nm.L0(str2, false), gj7.w1(photoViewer.X).S2)) {
                                TextView textView = new TextView(photoViewer.I);
                                cke.X(textView, aje.Rc, x73Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                                textView.setMaxWidth(nm.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.V4.T0);
                                textView.setText(e21.x(parse, null, null, e21.a(parse.getHost()), null));
                                int i4 = aje.C5;
                                wu9 W = aje.W(photoViewer.z0(i4), 0, photoViewer.V4.X0 == null ? 6 : 0);
                                yje M2 = cke.M(i4);
                                textView.setBackground(W);
                                cke.j(textView, W, null, M2, x73Var);
                                textView.setOnClickListener(new vy5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new u0(photoViewer, x73Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.V4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.I);
                            cke.X(textView2, aje.y8, x73Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                            textView2.setMaxWidth(nm.M(f));
                            textView2.setText(photoViewer.V4.W0);
                            int i5 = aje.C5;
                            wu9 W2 = aje.W(photoViewer.z0(i5), 0, photoViewer.V4.X0 == null ? 6 : 0);
                            yje M3 = cke.M(i5);
                            textView2.setBackground(W2);
                            cke.j(textView2, W2, null, M3, x73Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: li8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    x73 x73Var2 = x73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (nm.g(photoViewer2.V4.W0)) {
                                                new u41(h31.a(photoViewer2.I), x73Var2).i(ki6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (nm.g(photoViewer2.V4.X0)) {
                                                new u41(h31.a(photoViewer2.I), x73Var2).i(ki6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView2);
                        }
                        if (photoViewer.V4.X0 != null) {
                            TextView textView3 = new TextView(photoViewer.I);
                            cke.X(textView3, aje.y8, x73Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
                            textView3.setMaxWidth(nm.M(f));
                            textView3.setText(photoViewer.V4.X0);
                            int i6 = aje.C5;
                            wu9 W3 = aje.W(photoViewer.z0(i6), 0, 6);
                            yje M4 = cke.M(i6);
                            textView3.setBackground(W3);
                            cke.j(textView3, W3, null, M4, x73Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: li8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    x73 x73Var2 = x73Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (nm.g(photoViewer2.V4.W0)) {
                                                new u41(h31.a(photoViewer2.I), x73Var2).i(ki6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (nm.g(photoViewer2.V4.X0)) {
                                                new u41(h31.a(photoViewer2.I), x73Var2).i(ki6.M0(2131743643, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView3);
                        }
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            View view2 = (View) arrayList.get(i7);
                            if (i7 > 0) {
                                FrameLayout frameLayout = new FrameLayout(photoViewer.I);
                                cke.h(aje.X6, x73Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = nqh.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, nqh.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, ki6.M0(2131744701, null), new d30(J, M, (byte) 8), false);
                        if (!b6f.h(i3).p()) {
                            J.b(R.drawable.msg_block2, ki6.M0(2131748965, null), new Runnable() { // from class: mi8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    x73 x73Var2 = x73Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.i9;
                                            if (!b6f.h(i42).p()) {
                                                new lt8(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                gj7.w1(i42).o0(true);
                                                e eVar = photoViewer2.o4;
                                                if (eVar instanceof yv1) {
                                                    yv1 yv1Var = (yv1) eVar;
                                                    yv1Var.lb(photoViewer2.V4);
                                                    yv1Var.nb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.i9;
                                            if (!b6f.h(i42).p()) {
                                                new lt8(photoViewer2.o4, 3, true).show();
                                                break;
                                            } else {
                                                new u41(photoViewer2.i0, x73Var2).c(ki6.M0(2131754481, null)).j();
                                                gj7.w1(i42).o0(true);
                                                e eVar2 = photoViewer2.o4;
                                                if (eVar2 instanceof yv1) {
                                                    yv1 yv1Var2 = (yv1) eVar2;
                                                    yv1Var2.lb(photoViewer2.V4);
                                                    yv1Var2.nb(photoViewer2.V4);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, false);
                        }
                        if (photoViewer.V4.b1) {
                        }
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.i9;
                xa7 xa7Var4 = photoViewer.V4;
                if (xa7Var4 != null && xa7Var4.O2(true)) {
                    xi2 xi2Var = photoViewer.N0;
                    xa7 xa7Var5 = photoViewer.V4;
                    LinearLayout linearLayout = xi2Var.b;
                    if (xa7Var5 != null && (message = xa7Var5.k) != null && message.media != null && xa7Var5.O2(true)) {
                        int i8 = xa7Var5.K1;
                        TLRPC.MessageMedia messageMedia = xa7Var5.k.media;
                        ArrayList X = ccf.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            zbf zbfVar2 = (zbf) X.get(i9);
                            bcf a = zbfVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(zbfVar2.b());
                            String concat = ki6.a0(null, null, 2131746015, objArr).concat(zbfVar2.a ? " (" + ki6.M0(2131746014, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                zbfVar = zbfVar2;
                                spannableStringBuilder.append(nm.j0(a.g.size, false, false));
                                spannableStringBuilder.append(ki6.M0(2131746018, null));
                            } else {
                                zbfVar = zbfVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                so2 so2Var = new so2(R.drawable.msg_mini_arrow_mediabold, 0);
                                so2Var.w = 90.0f;
                                float M5 = nm.M(1.0f);
                                so2Var.r = f2;
                                so2Var.s = M5;
                                so2Var.K = 0.85f;
                                spannableString.setSpan(so2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(nm.j0(a.g.size, false, false));
                            }
                            a8 c = r7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new b0(xi2Var, xa7Var5, zbfVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.x0.b();
                        break;
                    }
                }
                y30 y30Var = photoViewer.J;
                if (y30Var != null && y30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.J.getActionBarMenuOnItemClick().b(2);
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.i9;
                Activity activity = photoViewer.H;
                if (activity != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 2;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity.getRequestedOrientation();
                    }
                    photoViewer.H.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer.s0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.H;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).v0(new xwa(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.i9;
                Activity activity3 = photoViewer.H;
                if (activity3 != null) {
                    photoViewer.c4 = false;
                    photoViewer.b4 = (byte) 1;
                    if (photoViewer.a4 == -10) {
                        photoViewer.a4 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.H.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.H;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.u2(false, false);
                    break;
                }
                break;
        }
    }
}
