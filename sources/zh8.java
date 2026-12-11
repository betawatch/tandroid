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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ zh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0212, code lost:
    
        if (r5.startsWith("https://" + li7.s1(r0.U).P2) == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        uk8 uk8Var;
        float f;
        int i;
        TLRPC.Message message;
        qnc qncVar;
        byte b = this.a;
        byte b2 = 24;
        float f2 = 0.0f;
        byte b3 = 2;
        final byte b4 = 0;
        final PhotoViewer photoViewer = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                float f3 = -photoViewer.D1.b.getStateOrientation();
                if (Math.abs(f3) > 180.0f) {
                    f3 = f3 < 0.0f ? f3 + 360.0f : -(360.0f - f3);
                }
                photoViewer.L(f3, photoViewer.D1.b.getStateMirror(), new kh8(photoViewer, (byte) 27));
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (!photoViewer.f2 && !photoViewer.K0()) {
                    photoViewer.V1();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                if (!photoViewer.K0() && (uk8Var = photoViewer.d) != null && uk8Var.d() != null && !photoViewer.d.d().isEmpty()) {
                    photoViewer.A2(!photoViewer.L, true);
                    break;
                }
                break;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.Y0(true);
                photoViewer.v(0, true);
                break;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ca7 ca7Var = photoViewer.S4;
                if (ca7Var == null || !ca7Var.r4()) {
                    if (photoViewer.G.v0.a()) {
                        photoViewer.p0.U(null, null);
                        break;
                    }
                } else {
                    ca7 ca7Var2 = photoViewer.S4;
                    if (ca7Var2 != null && ca7Var2.r4() && photoViewer.p0.getAlpha() > 0.5f) {
                        final int i3 = photoViewer.S4.K1;
                        final e83 e83Var = new e83();
                        uz5 J = uz5.J(photoViewer.f0, e83Var, photoViewer.p0, true);
                        J.d0(0.0f, -am.M(46.0f));
                        J.Y(5);
                        ca7 ca7Var3 = photoViewer.S4;
                        if (ca7Var3.W0 == null && ca7Var3.X0 == null) {
                            String str = ca7Var3.T0;
                            if (str != null) {
                                break;
                            }
                            if (!djc.h(i3).p() && !li7.s1(photoViewer.U).N3() && !photoViewer.S4.b1) {
                                J.b(R.drawable.msg_block2, jh6.M0(2131749053, null), new Runnable() { // from class: ph8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        e83 e83Var2 = e83Var;
                                        int i4 = i3;
                                        PhotoViewer photoViewer2 = photoViewer;
                                        switch (b5) {
                                            case 0:
                                                Drawable[] drawableArr6 = PhotoViewer.f9;
                                                if (!djc.h(i4).p()) {
                                                    new os8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                    li7.s1(i4).n0(true);
                                                    e eVar = photoViewer2.l4;
                                                    if (eVar instanceof hw1) {
                                                        hw1 hw1Var = (hw1) eVar;
                                                        hw1Var.bb(photoViewer2.S4);
                                                        hw1Var.db(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                Drawable[] drawableArr7 = PhotoViewer.f9;
                                                if (!djc.h(i4).p()) {
                                                    new os8(photoViewer2.l4, 3, true).show();
                                                    break;
                                                } else {
                                                    new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                    li7.s1(i4).n0(true);
                                                    e eVar2 = photoViewer2.l4;
                                                    if (eVar2 instanceof hw1) {
                                                        hw1 hw1Var2 = (hw1) eVar2;
                                                        hw1Var2.bb(photoViewer2.S4);
                                                        hw1Var2.db(photoViewer2.S4);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (photoViewer.S4.b1) {
                                J.b(R.drawable.msg_info, jh6.M0(2131754939, null), new m38(photoViewer, e83Var, (byte) 21), false);
                                if ((photoViewer.l4 instanceof hw1) && !li7.s1(i3).N3()) {
                                    J.k();
                                    final byte b5 = 1;
                                    J.b(R.drawable.msg_cancel, jh6.M0(2131745978, null), new Runnable() { // from class: ph8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b52 = b5;
                                            e83 e83Var2 = e83Var;
                                            int i4 = i3;
                                            PhotoViewer photoViewer2 = photoViewer;
                                            switch (b52) {
                                                case 0:
                                                    Drawable[] drawableArr6 = PhotoViewer.f9;
                                                    if (!djc.h(i4).p()) {
                                                        new os8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                        li7.s1(i4).n0(true);
                                                        e eVar = photoViewer2.l4;
                                                        if (eVar instanceof hw1) {
                                                            hw1 hw1Var = (hw1) eVar;
                                                            hw1Var.bb(photoViewer2.S4);
                                                            hw1Var.db(photoViewer2.S4);
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    Drawable[] drawableArr7 = PhotoViewer.f9;
                                                    if (!djc.h(i4).p()) {
                                                        new os8(photoViewer2.l4, 3, true).show();
                                                        break;
                                                    } else {
                                                        new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                        li7.s1(i4).n0(true);
                                                        e eVar2 = photoViewer2.l4;
                                                        if (eVar2 instanceof hw1) {
                                                            hw1 hw1Var2 = (hw1) eVar2;
                                                            hw1Var2.bb(photoViewer2.S4);
                                                            hw1Var2.db(photoViewer2.S4);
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
                        uz5 M = J.M();
                        c8 c8Var = new c8(0, e83Var, photoViewer.F, true, false);
                        c8Var.setItemHeight(44);
                        c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.getTextView().setPadding(jh6.a0 ? 0 : am.M(40.0f), 0, jh6.a0 ? am.M(40.0f) : 0, 0);
                        c8Var.setOnClickListener(new ro1(J, b3));
                        M.r(c8Var, b1f.o(-1, -2));
                        M.r(new l8(photoViewer.F, e83Var), b1f.o(-1, 8));
                        ArrayList arrayList = new ArrayList();
                        String str2 = photoViewer.S4.T0;
                        if (str2 != null) {
                            f = 300.0f;
                            if (!TextUtils.equals(am.K0(str2, false), li7.s1(photoViewer.U).P2)) {
                                TextView textView = new TextView(photoViewer.F);
                                hxb.X(textView, jwb.Xc, e83Var);
                                textView.setTextSize(1, 14.0f);
                                textView.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
                                textView.setMaxWidth(am.M(300.0f));
                                Uri parse = Uri.parse(photoViewer.S4.T0);
                                textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
                                int i4 = jwb.I5;
                                pg0 Y = jwb.Y(photoViewer.y0(i4), 0, photoViewer.S4.X0 == null ? 6 : 0);
                                dxb M2 = hxb.M(i4);
                                textView.setBackground(Y);
                                hxb.j(textView, Y, null, M2, e83Var);
                                textView.setOnClickListener(new gx5(photoViewer, J, b2));
                                textView.setOnLongClickListener(new v0(photoViewer, e83Var, (byte) 7));
                                arrayList.add(textView);
                            }
                        } else {
                            f = 300.0f;
                        }
                        if (photoViewer.S4.W0 != null) {
                            TextView textView2 = new TextView(photoViewer.F);
                            hxb.X(textView2, jwb.E8, e83Var);
                            textView2.setTextSize(1, 14.0f);
                            textView2.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
                            textView2.setMaxWidth(am.M(f));
                            textView2.setText(photoViewer.S4.W0);
                            int i5 = jwb.I5;
                            pg0 Y2 = jwb.Y(photoViewer.y0(i5), 0, photoViewer.S4.X0 == null ? 6 : 0);
                            dxb M3 = hxb.M(i5);
                            textView2.setBackground(Y2);
                            hxb.j(textView2, Y2, null, M3, e83Var);
                            textView2.setOnClickListener(new View.OnClickListener() { // from class: oh8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b6 = b4;
                                    e83 e83Var2 = e83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b6) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (am.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), e83Var2).i(jh6.M0(2131743766, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (am.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), e83Var2).i(jh6.M0(2131743766, null)).j();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            arrayList.add(textView2);
                        }
                        if (photoViewer.S4.X0 != null) {
                            TextView textView3 = new TextView(photoViewer.F);
                            hxb.X(textView3, jwb.E8, e83Var);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
                            textView3.setMaxWidth(am.M(f));
                            textView3.setText(photoViewer.S4.X0);
                            int i6 = jwb.I5;
                            pg0 Y3 = jwb.Y(photoViewer.y0(i6), 0, 6);
                            dxb M4 = hxb.M(i6);
                            textView3.setBackground(Y3);
                            hxb.j(textView3, Y3, null, M4, e83Var);
                            final byte b6 = 1;
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: oh8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b62 = b6;
                                    e83 e83Var2 = e83Var;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b62) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (am.g(photoViewer2.S4.W0)) {
                                                new m41(x21.a(photoViewer2.F), e83Var2).i(jh6.M0(2131743766, null)).j();
                                                break;
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (am.g(photoViewer2.S4.X0)) {
                                                new m41(x21.a(photoViewer2.F), e83Var2).i(jh6.M0(2131743766, null)).j();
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
                                FrameLayout frameLayout = new FrameLayout(photoViewer.F);
                                hxb.h(jwb.d7, e83Var, frameLayout);
                                i = -1;
                                LinearLayout.LayoutParams o = b1f.o(-1, 1);
                                o.height = 1;
                                M.r(frameLayout, o);
                            } else {
                                i = -1;
                            }
                            M.r(view2, b1f.o(i, -2));
                        }
                        J.b(R.drawable.msg_channel, jh6.M0(2131744824, null), new j20(J, M, (byte) 8), false);
                        if (!djc.h(i3).p()) {
                            J.b(R.drawable.msg_block2, jh6.M0(2131749053, null), new Runnable() { // from class: ph8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b4;
                                    e83 e83Var2 = e83Var;
                                    int i42 = i3;
                                    PhotoViewer photoViewer2 = photoViewer;
                                    switch (b52) {
                                        case 0:
                                            Drawable[] drawableArr6 = PhotoViewer.f9;
                                            if (!djc.h(i42).p()) {
                                                new os8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                li7.s1(i42).n0(true);
                                                e eVar = photoViewer2.l4;
                                                if (eVar instanceof hw1) {
                                                    hw1 hw1Var = (hw1) eVar;
                                                    hw1Var.bb(photoViewer2.S4);
                                                    hw1Var.db(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            Drawable[] drawableArr7 = PhotoViewer.f9;
                                            if (!djc.h(i42).p()) {
                                                new os8(photoViewer2.l4, 3, true).show();
                                                break;
                                            } else {
                                                new m41(photoViewer2.f0, e83Var2).c(jh6.M0(2131754481, null)).j();
                                                li7.s1(i42).n0(true);
                                                e eVar2 = photoViewer2.l4;
                                                if (eVar2 instanceof hw1) {
                                                    hw1 hw1Var2 = (hw1) eVar2;
                                                    hw1Var2.bb(photoViewer2.S4);
                                                    hw1Var2.db(photoViewer2.S4);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, false);
                        }
                        if (photoViewer.S4.b1) {
                        }
                        if (J.A() <= 0) {
                        }
                    }
                }
                break;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                ca7 ca7Var4 = photoViewer.S4;
                if (ca7Var4 != null && ca7Var4.E2(true)) {
                    bj2 bj2Var = photoViewer.K0;
                    ca7 ca7Var5 = photoViewer.S4;
                    LinearLayout linearLayout = bj2Var.b;
                    if (ca7Var5 != null && (message = ca7Var5.k) != null && message.media != null && ca7Var5.E2(true)) {
                        int i8 = ca7Var5.K1;
                        TLRPC.MessageMedia messageMedia = ca7Var5.k.media;
                        ArrayList X = tnc.X(i8, messageMedia.document, messageMedia.alt_documents, 0, true);
                        linearLayout.removeAllViews();
                        int i9 = 0;
                        while (i9 < X.size()) {
                            qnc qncVar2 = (qnc) X.get(i9);
                            snc a = qncVar2.a();
                            Object[] objArr = new Object[i2];
                            objArr[0] = Integer.valueOf(qncVar2.b());
                            String concat = jh6.a0(null, null, 2131746109, objArr).concat(qncVar2.a ? " (" + jh6.M0(2131746108, null) + ")" : "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (a.b()) {
                                qncVar = qncVar2;
                                spannableStringBuilder.append(am.j0(a.g.size, false, false));
                                spannableStringBuilder.append(jh6.M0(2131746112, null));
                            } else {
                                qncVar = qncVar2;
                                SpannableString spannableString = new SpannableString("s ");
                                wo2 wo2Var = new wo2(R.drawable.msg_mini_arrow_mediabold, 0);
                                wo2Var.w = 90.0f;
                                float M5 = am.M(1.0f);
                                wo2Var.r = f2;
                                wo2Var.s = M5;
                                wo2Var.H = 0.85f;
                                spannableString.setSpan(wo2Var, 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) spannableString);
                                spannableStringBuilder.append(am.j0(a.g.size, false, false));
                            }
                            c8 c = t7.c(false, false, linearLayout, 0, concat, false, null);
                            c.setSubtext(spannableStringBuilder);
                            c.d(-328966, -328966);
                            c.b.setPadding(0, 0, 0, 0);
                            c.setOnClickListener(new c0(bj2Var, ca7Var5, qncVar, b2));
                            c.setSelectorColor(268435455);
                            i9++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        photoViewer.u0.b();
                        break;
                    }
                }
                e30 e30Var = photoViewer.G;
                if (e30Var != null && e30Var.getActionBarMenuOnItemClick() != null) {
                    photoViewer.G.getActionBarMenuOnItemClick().b(2);
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.f9;
                Activity activity = photoViewer.E;
                if (activity != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 2;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity.getRequestedOrientation();
                    }
                    photoViewer.E.setRequestedOrientation(1);
                    break;
                }
                break;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer.p0.p();
                photoViewer.A(false, false);
                Activity activity2 = photoViewer.E;
                if (activity2 instanceof LaunchActivity) {
                    ((LaunchActivity) activity2).u0(new zwa(), false, true);
                    break;
                }
                break;
            default:
                Drawable[] drawableArr9 = PhotoViewer.f9;
                Activity activity3 = photoViewer.E;
                if (activity3 != null) {
                    photoViewer.Z3 = false;
                    photoViewer.Y3 = (byte) 1;
                    if (photoViewer.X3 == -10) {
                        photoViewer.X3 = activity3.getRequestedOrientation();
                    }
                    int rotation = ((WindowManager) photoViewer.E.getSystemService("window")).getDefaultDisplay().getRotation();
                    Activity activity4 = photoViewer.E;
                    if (rotation == 3) {
                        activity4.setRequestedOrientation(8);
                    } else {
                        activity4.setRequestedOrientation(0);
                    }
                    photoViewer.t2(false, false);
                    break;
                }
                break;
        }
    }
}
